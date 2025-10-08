package com.tencent.mm.plugin.finder.assist;

/* loaded from: classes3.dex */
public final class k9 {

    /* renamed from: a, reason: collision with root package name */
    public final long f96846a;

    /* renamed from: b, reason: collision with root package name */
    public int f96847b;

    /* renamed from: c, reason: collision with root package name */
    public int f96848c;

    public k9(long j16, int i16, int i17) {
        this.f96846a = j16;
        this.f96847b = i16;
        this.f96848c = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k9)) {
            return false;
        }
        k9 k9Var = (k9) obj;
        return this.f96846a == k9Var.f96846a && this.f96847b == k9Var.f96847b && this.f96848c == k9Var.f96848c;
    }

    public int hashCode() {
        return (((Long.hashCode(this.f96846a) * 31) + Integer.hashCode(this.f96847b)) * 31) + Integer.hashCode(this.f96848c);
    }

    public String toString() {
        return "PlayTimeCostRecord(clickTime=" + this.f96846a + ", clickToPlayTimeCost=" + this.f96847b + ", selectToPlayTimeCost=" + this.f96848c + ')';
    }
}
