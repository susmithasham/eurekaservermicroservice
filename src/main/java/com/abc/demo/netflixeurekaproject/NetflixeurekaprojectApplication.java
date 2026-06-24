package com.abc.demo.netflixeurekaproject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;
@EnableEurekaServer
@SpringBootApplication
public class NetflixeurekaprojectApplication {

	public static void main(String[] args) {
		SpringApplication.run(NetflixeurekaprojectApplication.class, args);
	}

}
