package com.tencent.mm.plugin.mmsight.segment;

/* loaded from: classes5.dex */
public final class e0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f140205a;

    /* renamed from: b, reason: collision with root package name */
    public final long f140206b;

    /* renamed from: c, reason: collision with root package name */
    public final int f140207c;

    public e0(int i16, long j16, int i17) {
        this.f140205a = i16;
        this.f140206b = j16;
        this.f140207c = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return this.f140205a == e0Var.f140205a && this.f140206b == e0Var.f140206b && this.f140207c == e0Var.f140207c;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f140205a) * 31) + Long.hashCode(this.f140206b)) * 31) + Integer.hashCode(this.f140207c);
    }

    public String toString() {
        return "Item(time=" + this.f140205a + ", durationMs=" + this.f140206b + ", type=" + this.f140207c + ')';
    }
}
