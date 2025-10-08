package com.tencent.mm.plugin.finder.extension.reddot;

import wq4.pk2;

/* loaded from: classes9.dex */
public final class p3 {

    /* renamed from: a, reason: collision with root package name */
    public final pk2 f99978a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f99979b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f99980c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f99981d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f99982e;

    public p3(pk2 pk2Var, boolean z16, boolean z17, boolean z18, boolean z19) {
        this.f99978a = pk2Var;
        this.f99979b = z16;
        this.f99980c = z17;
        this.f99981d = z18;
        this.f99982e = z19;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p3)) {
            return false;
        }
        p3 p3Var = (p3) obj;
        return kotlin.jvm.internal.o.b(this.f99978a, p3Var.f99978a) && this.f99979b == p3Var.f99979b && this.f99980c == p3Var.f99980c && this.f99981d == p3Var.f99981d && this.f99982e == p3Var.f99982e;
    }

    public int hashCode() {
        pk2 pk2Var = this.f99978a;
        return ((((((((pk2Var == null ? 0 : pk2Var.hashCode()) * 31) + Boolean.hashCode(this.f99979b)) * 31) + Boolean.hashCode(this.f99980c)) * 31) + Boolean.hashCode(this.f99981d)) * 31) + Boolean.hashCode(this.f99982e);
    }

    public String toString() {
        return "ServerSyncConfigInfo(serverFreqConfig=" + this.f99978a + ", needUpdateFreqConfig=" + this.f99979b + ", needCleanXStrategy=" + this.f99980c + ", needUpdateXStrategy=" + this.f99981d + ", needUpdateBizXStrategy=" + this.f99982e + ')';
    }
}
