package com.tencent.mm.plugin.finder.convert;

/* loaded from: classes2.dex */
public final class xn {

    /* renamed from: a, reason: collision with root package name */
    public final int f99265a;

    /* renamed from: b, reason: collision with root package name */
    public final int f99266b;

    public xn(int i16, int i17) {
        this.f99265a = i16;
        this.f99266b = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xn)) {
            return false;
        }
        xn xnVar = (xn) obj;
        return this.f99265a == xnVar.f99265a && this.f99266b == xnVar.f99266b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f99265a) * 31) + Integer.hashCode(this.f99266b);
    }

    public String toString() {
        return "MsgSceneData(scene=" + this.f99265a + ", requestScene=" + this.f99266b + ')';
    }
}
