package com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.entity.User;
// import com.example.entity.UserRole;
import com.example.service.AuthService;
import com.example.util.JwtUtil;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import com.example.dto.*;;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public Object login(@RequestBody LoginRequest loginRequest) {
        System.out.println("username: " + loginRequest.username);
        User user = authService.login(loginRequest.username, loginRequest.password);

        List<String> roles = user.getUserRoles()
                .stream()
                .map(ur -> ur.getRole().getRole_name())
                .collect(Collectors.toList());

        String token = JwtUtil.generateToken(user.getUsername(), roles);

        return Map.of(
                "token", token,
                "roles", roles,
                "full_name", user.getFull_name(),
                "email", user.getEmail(),
                "phone", user.getPhone());
    }
}