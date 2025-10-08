package com.tencent.mm.plugin.appbrand;

/* loaded from: classes5.dex */
public final class l1 {

    /* renamed from: a, reason: collision with root package name */
    public final long f79345a;

    /* renamed from: b, reason: collision with root package name */
    public final long f79346b;

    /* renamed from: c, reason: collision with root package name */
    public final int f79347c;

    public l1(long j16, long j17, int i16) {
        this.f79345a = j16;
        this.f79346b = j17;
        this.f79347c = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l1)) {
            return false;
        }
        l1 l1Var = (l1) obj;
        return this.f79345a == l1Var.f79345a && this.f79346b == l1Var.f79346b && this.f79347c == l1Var.f79347c;
    }

    public int hashCode() {
        return (((Long.hashCode(this.f79345a) * 31) + Long.hashCode(this.f79346b)) * 31) + Integer.hashCode(this.f79347c);
    }

    public String toString() {
        return "Result(responseTick=" + this.f79345a + ", cacheMilliseconds=" + this.f79346b + ", code=" + this.f79347c + ')';
    }
}
