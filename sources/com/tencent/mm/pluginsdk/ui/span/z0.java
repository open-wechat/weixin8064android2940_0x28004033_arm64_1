package com.tencent.mm.pluginsdk.ui.span;

/* loaded from: classes2.dex */
public final class z0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f180872a;

    /* renamed from: b, reason: collision with root package name */
    public final int f180873b;

    /* renamed from: c, reason: collision with root package name */
    public final int f180874c;

    public z0(int i16, int i17, int i18) {
        this.f180872a = i16;
        this.f180873b = i17;
        this.f180874c = i18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z0)) {
            return false;
        }
        z0 z0Var = (z0) obj;
        return this.f180872a == z0Var.f180872a && this.f180873b == z0Var.f180873b && this.f180874c == z0Var.f180874c;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f180872a) * 31) + Integer.hashCode(this.f180873b)) * 31) + Integer.hashCode(this.f180874c);
    }

    public String toString() {
        return "SeparatorSpanObj(start=" + this.f180872a + ", end=" + this.f180873b + ", color=" + this.f180874c + ')';
    }
}
