package com.google.gson.internal;

import java.io.Serializable;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;

/* loaded from: classes11.dex */
public final class c implements ParameterizedType, Serializable {

    /* renamed from: d */
    public final Type f26426d;

    /* renamed from: e */
    public final Type f26427e;

    /* renamed from: f */
    public final Type[] f26428f;

    public c(Type type, Type type2, Type... typeArr) {
        if (type2 instanceof Class) {
            Class cls = (Class) type2;
            boolean z16 = true;
            boolean z17 = Modifier.isStatic(cls.getModifiers()) || cls.getEnclosingClass() == null;
            if (type == null && !z17) {
                z16 = false;
            }
            a.a(z16);
        }
        this.f26426d = type == null ? null : e.a(type);
        this.f26427e = e.a(type2);
        Type[] typeArr2 = (Type[]) typeArr.clone();
        this.f26428f = typeArr2;
        int length = typeArr2.length;
        for (int i16 = 0; i16 < length; i16++) {
            this.f26428f[i16].getClass();
            e.b(this.f26428f[i16]);
            Type[] typeArr3 = this.f26428f;
            typeArr3[i16] = e.a(typeArr3[i16]);
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof ParameterizedType) && e.c(this, (ParameterizedType) obj);
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type[] getActualTypeArguments() {
        return (Type[]) this.f26428f.clone();
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getOwnerType() {
        return this.f26426d;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getRawType() {
        return this.f26427e;
    }

    public int hashCode() {
        int iHashCode = Arrays.hashCode(this.f26428f) ^ this.f26427e.hashCode();
        Type type = this.f26426d;
        return iHashCode ^ (type != null ? type.hashCode() : 0);
    }

    public String toString() {
        Type[] typeArr = this.f26428f;
        int length = typeArr.length;
        Type type = this.f26427e;
        if (length == 0) {
            return e.h(type);
        }
        StringBuilder sb6 = new StringBuilder((length + 1) * 30);
        sb6.append(e.h(type));
        sb6.append("<");
        sb6.append(e.h(typeArr[0]));
        for (int i16 = 1; i16 < length; i16++) {
            sb6.append(", ");
            sb6.append(e.h(typeArr[i16]));
        }
        sb6.append(">");
        return sb6.toString();
    }
}
