package com.google.gson.internal;

import java.io.Serializable;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;

/* loaded from: classes11.dex */
public final class b implements GenericArrayType, Serializable {

    /* renamed from: d */
    public final Type f26330d;

    public b(Type type) {
        this.f26330d = e.a(type);
    }

    public boolean equals(Object obj) {
        return (obj instanceof GenericArrayType) && e.c(this, (GenericArrayType) obj);
    }

    @Override // java.lang.reflect.GenericArrayType
    public Type getGenericComponentType() {
        return this.f26330d;
    }

    public int hashCode() {
        return this.f26330d.hashCode();
    }

    public String toString() {
        return e.h(this.f26330d) + "[]";
    }
}
