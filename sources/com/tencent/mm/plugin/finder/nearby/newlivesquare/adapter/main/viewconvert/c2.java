package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

/* loaded from: classes2.dex */
public final class c2 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f114681a;

    /* renamed from: b, reason: collision with root package name */
    public final int f114682b;

    /* renamed from: c, reason: collision with root package name */
    public final int f114683c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f114684d;

    public c2(boolean z16, int i16, int i17, boolean z17) {
        this.f114681a = z16;
        this.f114682b = i16;
        this.f114683c = i17;
        this.f114684d = z17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c2)) {
            return false;
        }
        c2 c2Var = (c2) obj;
        return this.f114681a == c2Var.f114681a && this.f114682b == c2Var.f114682b && this.f114683c == c2Var.f114683c && this.f114684d == c2Var.f114684d;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.f114681a) * 31) + Integer.hashCode(this.f114682b)) * 31) + Integer.hashCode(this.f114683c)) * 31) + Boolean.hashCode(this.f114684d);
    }

    public String toString() {
        return "RequestAndRefreshLiveInfo(isSuccess=" + this.f114681a + ", interval=" + this.f114682b + ", participantCount=" + this.f114683c + ", isLiving=" + this.f114684d + ')';
    }
}
