package com.tencent.mm.ui;

import java.lang.reflect.Field;

/* loaded from: classes11.dex */
public class nj {

    /* renamed from: a, reason: collision with root package name */
    public final Object f196260a;

    /* renamed from: b, reason: collision with root package name */
    public final String f196261b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f196262c;

    /* renamed from: d, reason: collision with root package name */
    public Field f196263d;

    public nj(Object obj, String str, String str2) {
        if (obj == null) {
            throw new IllegalArgumentException("obj cannot be null");
        }
        this.f196260a = obj;
        this.f196261b = str;
    }

    public Object a() throws NoSuchFieldException {
        b();
        Field field = this.f196263d;
        if (field == null) {
            throw new NoSuchFieldException();
        }
        try {
            return field.get(this.f196260a);
        } catch (ClassCastException unused) {
            throw new IllegalArgumentException("unable to cast object");
        }
    }

    public final void b() {
        if (this.f196262c) {
            return;
        }
        this.f196262c = true;
        Class<?> superclass = this.f196260a.getClass();
        while (superclass != null) {
            try {
                Field declaredField = superclass.getDeclaredField(this.f196261b);
                declaredField.setAccessible(true);
                this.f196263d = declaredField;
                return;
            } catch (Exception unused) {
            } finally {
                superclass.getSuperclass();
            }
        }
    }
}
