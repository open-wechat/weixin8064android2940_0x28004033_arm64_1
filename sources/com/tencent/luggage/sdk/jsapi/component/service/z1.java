package com.tencent.luggage.sdk.jsapi.component.service;

/* loaded from: classes3.dex */
public final class z1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f29083a;

    /* renamed from: b, reason: collision with root package name */
    public final int f29084b;

    public z1(String libName, int i16) {
        kotlin.jvm.internal.o.g(libName, "libName");
        this.f29083a = libName;
        this.f29084b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z1)) {
            return false;
        }
        z1 z1Var = (z1) obj;
        return kotlin.jvm.internal.o.b(this.f29083a, z1Var.f29083a) && this.f29084b == z1Var.f29084b;
    }

    public int hashCode() {
        return (this.f29083a.hashCode() * 31) + Integer.hashCode(this.f29084b);
    }

    public String toString() {
        return "WAUDRLibInfoMeta(libName=" + this.f29083a + ", minimumVersion=" + this.f29084b + ')';
    }
}
