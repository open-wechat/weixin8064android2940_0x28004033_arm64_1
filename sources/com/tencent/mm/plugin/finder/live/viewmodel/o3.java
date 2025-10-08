package com.tencent.mm.plugin.finder.live.viewmodel;

/* loaded from: classes.dex */
public final class o3 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f110838a;

    /* renamed from: b, reason: collision with root package name */
    public final int f110839b;

    public o3(boolean z16, int i16) {
        this.f110838a = z16;
        this.f110839b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o3)) {
            return false;
        }
        o3 o3Var = (o3) obj;
        return this.f110838a == o3Var.f110838a && this.f110839b == o3Var.f110839b;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.f110838a) * 31) + Integer.hashCode(this.f110839b);
    }

    public String toString() {
        return "KeyboardChangedInfo(show=" + this.f110838a + ", height=" + this.f110839b + ')';
    }
}
