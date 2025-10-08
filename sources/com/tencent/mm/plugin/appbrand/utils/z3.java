package com.tencent.mm.plugin.appbrand.utils;

/* loaded from: classes5.dex */
public final class z3 {

    /* renamed from: a, reason: collision with root package name */
    public final String f85382a;

    /* renamed from: b, reason: collision with root package name */
    public final String f85383b;

    /* renamed from: c, reason: collision with root package name */
    public final int f85384c;

    public z3(String path, String fileName, int i16) {
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(fileName, "fileName");
        this.f85382a = path;
        this.f85383b = fileName;
        this.f85384c = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z3)) {
            return false;
        }
        z3 z3Var = (z3) obj;
        return kotlin.jvm.internal.o.b(this.f85382a, z3Var.f85382a) && kotlin.jvm.internal.o.b(this.f85383b, z3Var.f85383b) && this.f85384c == z3Var.f85384c;
    }

    public int hashCode() {
        return (((this.f85382a.hashCode() * 31) + this.f85383b.hashCode()) * 31) + Integer.hashCode(this.f85384c);
    }

    public String toString() {
        return "PathConversionResult(path=" + this.f85382a + ", fileName=" + this.f85383b + ", fileSize=" + this.f85384c + ')';
    }
}
