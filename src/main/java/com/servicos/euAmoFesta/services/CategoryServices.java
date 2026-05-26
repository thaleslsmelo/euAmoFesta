package com.servicos.euAmoFesta.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.servicos.euAmoFesta.entities.Category;
import com.servicos.euAmoFesta.repositories.CategoryRepository;

@Service
public class CategoryServices {

	@Autowired
	private CategoryRepository repository;
	public List<Category> findAll(){
		return repository.findAll();
		
	}

}
