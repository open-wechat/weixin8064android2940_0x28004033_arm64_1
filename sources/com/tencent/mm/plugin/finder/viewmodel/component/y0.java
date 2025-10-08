package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes2.dex */
public final class y0 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f128343a;

    /* renamed from: b, reason: collision with root package name */
    public final int f128344b;

    public y0(boolean z16, int i16) {
        this.f128343a = z16;
        this.f128344b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y0)) {
            return false;
        }
        y0 y0Var = (y0) obj;
        return this.f128343a == y0Var.f128343a && this.f128344b == y0Var.f128344b;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.f128343a) * 31) + Integer.hashCode(this.f128344b);
    }

    public String toString() {
        return "LimiterResult(canTrigger=" + this.f128343a + ", dailyCount=" + this.f128344b + ')';
    }
}
