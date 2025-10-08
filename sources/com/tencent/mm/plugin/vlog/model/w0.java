package com.tencent.mm.plugin.vlog.model;

/* loaded from: classes3.dex */
public final class w0 {

    /* renamed from: a, reason: collision with root package name */
    public long f165706a;

    /* renamed from: b, reason: collision with root package name */
    public long f165707b;

    public w0(long j16, long j17) {
        this.f165706a = j16;
        this.f165707b = j17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w0)) {
            return false;
        }
        w0 w0Var = (w0) obj;
        return this.f165706a == w0Var.f165706a && this.f165707b == w0Var.f165707b;
    }

    public int hashCode() {
        return (Long.hashCode(this.f165706a) * 31) + Long.hashCode(this.f165707b);
    }

    public String toString() {
        return "PlayRange(start=" + this.f165706a + ", end=" + this.f165707b + ')';
    }
}
