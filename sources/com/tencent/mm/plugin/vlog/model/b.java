package com.tencent.mm.plugin.vlog.model;

/* loaded from: classes5.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f165473a;

    /* renamed from: b, reason: collision with root package name */
    public final long f165474b;

    /* renamed from: c, reason: collision with root package name */
    public final long f165475c;

    public b(String path, long j16, long j17) {
        kotlin.jvm.internal.o.g(path, "path");
        this.f165473a = path;
        this.f165474b = j16;
        this.f165475c = j17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return kotlin.jvm.internal.o.b(this.f165473a, bVar.f165473a) && this.f165474b == bVar.f165474b && this.f165475c == bVar.f165475c;
    }

    public int hashCode() {
        return (((this.f165473a.hashCode() * 31) + Long.hashCode(this.f165474b)) * 31) + Long.hashCode(this.f165475c);
    }

    public String toString() {
        return "ABAVideoInfo(path=" + this.f165473a + ", videoStart=" + this.f165474b + ", videoEnd=" + this.f165475c + ')';
    }
}
