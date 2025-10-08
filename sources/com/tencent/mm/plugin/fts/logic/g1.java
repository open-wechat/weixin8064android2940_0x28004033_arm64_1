package com.tencent.mm.plugin.fts.logic;

import com.tencent.mm.sdk.platformtools.e4;

/* loaded from: classes9.dex */
public final class g1 extends fs2.c {

    /* renamed from: n, reason: collision with root package name */
    public final String f129315n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ m1 f129316o;

    public g1(m1 m1Var, String userName) {
        kotlin.jvm.internal.o.g(userName, "userName");
        this.f129316o = m1Var;
        this.f129315n = userName;
    }

    @Override // fs2.c
    public String getName() {
        return "SetKefuContactDirtyTask";
    }

    @Override // fs2.c
    public boolean i() {
        m1 m1Var = this.f129316o;
        if (!m1Var.f129357h.add(this.f129315n)) {
            return true;
        }
        e4 e4Var = m1Var.f129364r;
        long j16 = m1Var.f129358i;
        e4Var.c(j16, j16);
        return true;
    }
}
