package com.google.gson.internal;

import java.util.Map;

/* loaded from: classes11.dex */
public final class b0 implements Map.Entry {

    /* renamed from: d, reason: collision with root package name */
    public b0 f26331d;

    /* renamed from: e, reason: collision with root package name */
    public b0 f26332e;

    /* renamed from: f, reason: collision with root package name */
    public b0 f26333f;

    /* renamed from: g, reason: collision with root package name */
    public b0 f26334g;

    /* renamed from: h, reason: collision with root package name */
    public b0 f26335h;

    /* renamed from: i, reason: collision with root package name */
    public final Object f26336i;

    /* renamed from: m, reason: collision with root package name */
    public Object f26337m;

    /* renamed from: n, reason: collision with root package name */
    public int f26338n;

    public b0() {
        this.f26336i = null;
        this.f26335h = this;
        this.f26334g = this;
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object obj2 = this.f26336i;
        if (obj2 == null) {
            if (entry.getKey() != null) {
                return false;
            }
        } else if (!obj2.equals(entry.getKey())) {
            return false;
        }
        Object obj3 = this.f26337m;
        if (obj3 == null) {
            if (entry.getValue() != null) {
                return false;
            }
        } else if (!obj3.equals(entry.getValue())) {
            return false;
        }
        return true;
    }

    @Override // java.util.Map.Entry
    public Object getKey() {
        return this.f26336i;
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        return this.f26337m;
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        Object obj = this.f26336i;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f26337m;
        return (obj2 != null ? obj2.hashCode() : 0) ^ iHashCode;
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        Object obj2 = this.f26337m;
        this.f26337m = obj;
        return obj2;
    }

    public String toString() {
        return this.f26336i + "=" + this.f26337m;
    }

    public b0(b0 b0Var, Object obj, b0 b0Var2, b0 b0Var3) {
        this.f26331d = b0Var;
        this.f26336i = obj;
        this.f26338n = 1;
        this.f26334g = b0Var2;
        this.f26335h = b0Var3;
        b0Var3.f26334g = this;
        b0Var2.f26335h = this;
    }
}
