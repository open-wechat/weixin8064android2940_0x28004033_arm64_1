package com.tencent.mm.plugin.appbrand.jsapi.media;

/* loaded from: classes5.dex */
public final class q7 {

    /* renamed from: a, reason: collision with root package name */
    public final long f77167a;

    /* renamed from: b, reason: collision with root package name */
    public final long f77168b;

    /* renamed from: c, reason: collision with root package name */
    public final int f77169c;

    /* renamed from: d, reason: collision with root package name */
    public final int f77170d;

    public q7(long j16, long j17, int i16, int i17) {
        this.f77167a = j16;
        this.f77168b = j17;
        this.f77169c = i16;
        this.f77170d = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q7)) {
            return false;
        }
        q7 q7Var = (q7) obj;
        return this.f77167a == q7Var.f77167a && this.f77168b == q7Var.f77168b && this.f77169c == q7Var.f77169c && this.f77170d == q7Var.f77170d;
    }

    public int hashCode() {
        return (((((Long.hashCode(this.f77167a) * 31) + Long.hashCode(this.f77168b)) * 31) + Integer.hashCode(this.f77169c)) * 31) + Integer.hashCode(this.f77170d);
    }

    public String toString() {
        return "VideoMetaData(duration=" + this.f77167a + ", size=" + this.f77168b + ", width=" + this.f77169c + ", height=" + this.f77170d + ')';
    }
}
