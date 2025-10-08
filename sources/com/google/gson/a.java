package com.google.gson;

import java.lang.reflect.Field;

/* loaded from: classes15.dex */
public enum a extends g {
    public a(String str, int i16) {
        super(str, i16, null);
    }

    @Override // com.google.gson.h
    public String a(Field field) {
        return field.getName();
    }
}
