package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes2.dex */
public final class s1 {

    /* renamed from: a, reason: collision with root package name */
    public final long f127717a;

    /* renamed from: b, reason: collision with root package name */
    public final int f127718b;

    public s1(long j16, int i16) {
        this.f127717a = j16;
        this.f127718b = i16;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof s1)) {
            return false;
        }
        s1 s1Var = (s1) obj;
        return s1Var.f127717a == this.f127717a && s1Var.f127718b == this.f127718b;
    }

    public int hashCode() {
        return (((int) this.f127717a) * 31) + this.f127718b;
    }
}
