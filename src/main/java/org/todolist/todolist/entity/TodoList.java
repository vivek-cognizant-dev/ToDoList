package org.todolist.todolist.entity;

import jakarta.persistence.*;

import java.sql.Timestamp;

@Entity
public class TodoList {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "title", nullable = false, length = 255)
    private String title;

    @Column(name = "desc", nullable = false, length = 255)
    private String description;

    @Column(name = "isCompleted")
    private Boolean isCompleted;

    @Column(name = "dueDate")
    private Timestamp dueDate;

    @Column(name = "createdDate")
    private Timestamp createdDate;

    @Column(name = "updateDate")
    private Timestamp updateDate;

    public TodoList(Long id, String title, String description, Boolean isCompleted, Timestamp dueDate, Timestamp createdDate, Timestamp updateDate) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.isCompleted = isCompleted;
        this.dueDate = dueDate;
        this.createdDate = createdDate;
        this.updateDate = updateDate;
    }

    public TodoList() {
        super();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Boolean getCompleted() {
        return isCompleted;
    }

    public void setCompleted(Boolean completed) {
        isCompleted = completed;
    }

    public Timestamp getDueDate() {
        return dueDate;
    }

    public void setDueDate(Timestamp dueDate) {
        this.dueDate = dueDate;
    }

    public Timestamp getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Timestamp createdDate) {
        this.createdDate = createdDate;
    }


    public Timestamp getUpdateDate() {
        return updateDate;
    }

    public void setUpdateDate(Timestamp updateDate) {
        this.updateDate = updateDate;
    }
}
