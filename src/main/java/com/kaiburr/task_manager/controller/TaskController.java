package com.kaiburr.task_manager.controller;

import com.kaiburr.task_manager.model.Task;
import com.kaiburr.task_manager.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
@RestController
@RequestMapping("/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @GetMapping
    public Object getAllTasks() {
        try {
            return taskService.getAllTasks();
        } catch (Exception e) {
            e.printStackTrace();
            return "Error: " + e.getMessage();
        }
    }
    // GET task by ID
    @GetMapping("/{id}")
    public Optional<Task> getTaskById(@PathVariable String id) {
        return taskService.getTaskById(id);
    }

    // POST create new task
    @PostMapping
    public Task createTask(@RequestBody Task task) {
        return taskService.createTask(task);
    }

    // PUT update task
    @PutMapping("/{id}")
    public Task updateTask(@PathVariable String id, @RequestBody Task task) {
        task.setId(id); // ensure the task has correct ID
        return taskService.updateTask(task);
    }

    // DELETE task
    @DeleteMapping("/{id}")
    public String deleteTask(@PathVariable String id) {
        taskService.deleteTask(id);
        return "Task with ID " + id + " deleted successfully";
    }
    @GetMapping("/ping")
    public String ping() {
        return taskService != null ? "Service is injected ✅" : "Service is null ❌";
    }


}
