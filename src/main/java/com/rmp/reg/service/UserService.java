package com.rmp.reg.service;

import com.rmp.reg.dto.LoginRequest;
import com.rmp.reg.dto.RegisterRequest;
import com.rmp.reg.entity.AppUser;

public interface UserService {
	 AppUser register(RegisterRequest request);
	    AppUser login(LoginRequest request);
	    AppUser getById(Long id);
	    AppUser getByUsername(String username);
}
