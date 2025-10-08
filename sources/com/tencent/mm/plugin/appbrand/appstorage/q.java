package com.tencent.mm.plugin.appbrand.appstorage;

/* loaded from: classes5.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final long f71898a;

    /* renamed from: b, reason: collision with root package name */
    public final long f71899b;

    /* renamed from: c, reason: collision with root package name */
    public final int f71900c;

    public q(long j16, long j17, int i16) {
        this.f71898a = j16;
        this.f71899b = j17;
        this.f71900c = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f71898a == qVar.f71898a && this.f71899b == qVar.f71899b && this.f71900c == qVar.f71900c;
    }

    public int hashCode() {
        return (((Long.hashCode(this.f71898a) * 31) + Long.hashCode(this.f71899b)) * 31) + Integer.hashCode(this.f71900c);
    }

    public String toString() {
        return "Result(readTime=" + this.f71898a + ", writeTime=" + this.f71899b + ", size=" + this.f71900c + ')';
    }
}
