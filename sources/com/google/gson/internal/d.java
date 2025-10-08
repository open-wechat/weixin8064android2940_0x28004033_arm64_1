package com.google.gson.internal;

import java.io.Serializable;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;

/* loaded from: classes11.dex */
public final class d implements WildcardType, Serializable {

    /* renamed from: d */
    public final Type f26437d;

    /* renamed from: e */
    public final Type f26438e;

    public d(Type[] typeArr, Type[] typeArr2) {
        a.a(typeArr2.length <= 1);
        a.a(typeArr.length == 1);
        if (typeArr2.length != 1) {
            typeArr[0].getClass();
            e.b(typeArr[0]);
            this.f26438e = null;
            this.f26437d = e.a(typeArr[0]);
            return;
        }
        typeArr2[0].getClass();
        e.b(typeArr2[0]);
        a.a(typeArr[0] == Object.class);
        this.f26438e = e.a(typeArr2[0]);
        this.f26437d = Object.class;
    }

    public boolean equals(Object obj) {
        return (obj instanceof WildcardType) && e.c(this, (WildcardType) obj);
    }

    @Override // java.lang.reflect.WildcardType
    public Type[] getLowerBounds() {
        Type type = this.f26438e;
        return type != null ? new Type[]{type} : e.f26439a;
    }

    @Override // java.lang.reflect.WildcardType
    public Type[] getUpperBounds() {
        return new Type[]{this.f26437d};
    }

    public int hashCode() {
        Type type = this.f26438e;
        return (type != null ? type.hashCode() + 31 : 1) ^ (this.f26437d.hashCode() + 31);
    }

    public String toString() {
        Type type = this.f26438e;
        if (type != null) {
            return "? super " + e.h(type);
        }
        Type type2 = this.f26437d;
        if (type2 == Object.class) {
            return "?";
        }
        return "? extends " + e.h(type2);
    }
}
