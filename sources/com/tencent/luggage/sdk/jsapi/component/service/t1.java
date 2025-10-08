package com.tencent.luggage.sdk.jsapi.component.service;

/* loaded from: classes3.dex */
public final class t1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f29040a;

    /* renamed from: b, reason: collision with root package name */
    public final int f29041b;

    public t1(String libName, int i16) {
        kotlin.jvm.internal.o.g(libName, "libName");
        this.f29040a = libName;
        this.f29041b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t1)) {
            return false;
        }
        t1 t1Var = (t1) obj;
        return kotlin.jvm.internal.o.b(this.f29040a, t1Var.f29040a) && this.f29041b == t1Var.f29041b;
    }

    public int hashCode() {
        return (this.f29040a.hashCode() * 31) + Integer.hashCode(this.f29041b);
    }

    public String toString() {
        return "NativeLibMeta(libName=" + this.f29040a + ", minimumVersion=" + this.f29041b + ')';
    }
}
