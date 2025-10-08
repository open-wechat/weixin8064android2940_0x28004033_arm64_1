package com.tencent.mm.plugin.finder.assist;

/* loaded from: classes2.dex */
public final class w4 {

    /* renamed from: a, reason: collision with root package name */
    public final long f97159a;

    /* renamed from: b, reason: collision with root package name */
    public final long f97160b;

    public w4(long j16, long j17) {
        this.f97159a = j16;
        this.f97160b = j17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w4)) {
            return false;
        }
        w4 w4Var = (w4) obj;
        return this.f97159a == w4Var.f97159a && this.f97160b == w4Var.f97160b;
    }

    public int hashCode() {
        return (Long.hashCode(this.f97159a) * 31) + Long.hashCode(this.f97160b);
    }

    public String toString() {
        return "ObjectStatusReqState(lastReqTime=" + this.f97159a + ", waitTime=" + this.f97160b + ')';
    }
}
