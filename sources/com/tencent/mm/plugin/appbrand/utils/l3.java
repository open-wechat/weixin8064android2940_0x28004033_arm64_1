package com.tencent.mm.plugin.appbrand.utils;

/* loaded from: classes5.dex */
public final class l3 {

    /* renamed from: a, reason: collision with root package name */
    public final int f85254a;

    /* renamed from: b, reason: collision with root package name */
    public final int f85255b;

    public l3(int i16, int i17) {
        this.f85254a = i16;
        this.f85255b = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l3)) {
            return false;
        }
        l3 l3Var = (l3) obj;
        return this.f85254a == l3Var.f85254a && this.f85255b == l3Var.f85255b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f85254a) * 31) + Integer.hashCode(this.f85255b);
    }

    public String toString() {
        return "Size(width=" + this.f85254a + ", height=" + this.f85255b + ')';
    }
}
