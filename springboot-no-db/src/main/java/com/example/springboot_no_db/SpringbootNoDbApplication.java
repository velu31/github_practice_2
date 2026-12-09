package com.example.springboot_no_db;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringbootNoDbApplication {

	public static void main(String[] args) {
		String name = args.length > 0 ? args[0] : "Velu";

        // Intentionally unsafe SQL example
        String query =
            "SELECT * FROM users WHERE name = '" + name + "'";

        System.out.println("Generated SQL Query:");
        System.out.println(query);
	}

}
