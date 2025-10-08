package com.tencent.mm.plugin.finder.activity.uic;

/* loaded from: classes.dex */
public final class y1 {

    /* renamed from: a, reason: collision with root package name */
    public int f96486a;

    /* renamed from: b, reason: collision with root package name */
    public int f96487b;

    public y1(int i16, int i17, int i18, kotlin.jvm.internal.i iVar) {
        i16 = (i18 & 1) != 0 ? 2 : i16;
        i17 = (i18 & 2) != 0 ? 0 : i17;
        this.f96486a = i16;
        this.f96487b = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y1)) {
            return false;
        }
        y1 y1Var = (y1) obj;
        return this.f96486a == y1Var.f96486a && this.f96487b == y1Var.f96487b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f96486a) * 31) + Integer.hashCode(this.f96487b);
    }

    public String toString() {
        return "JoinResult(joinActivityResult=" + this.f96486a + ", interceptType=" + this.f96487b + ')';
    }
}
