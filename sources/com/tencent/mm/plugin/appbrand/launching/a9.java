package com.tencent.mm.plugin.appbrand.launching;

/* loaded from: classes8.dex */
public final class a9 extends c9 {

    /* renamed from: a, reason: collision with root package name */
    public final long f79620a;

    public a9(long j16) {
        super(null);
        this.f79620a = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a9) && this.f79620a == ((a9) obj).f79620a;
    }

    public int hashCode() {
        return Long.hashCode(this.f79620a);
    }

    public String toString() {
        return "FallbackIfTimeout[" + this.f79620a + "ms]";
    }
}
