package com.tencent.mm.plugin.fts.logic;

import gl.n8;

/* loaded from: classes9.dex */
public final class c1 extends fs2.c {

    /* renamed from: n */
    public final String f129270n;

    /* renamed from: o */
    public final int f129271o;

    /* renamed from: p */
    public final /* synthetic */ m1 f129272p;

    public c1(m1 m1Var, String userName, int i16) {
        kotlin.jvm.internal.o.g(userName, "userName");
        this.f129272p = m1Var;
        this.f129270n = userName;
        this.f129271o = i16;
    }

    @Override // fs2.c
    public String getName() {
        return "InsertKefuContactTask";
    }

    @Override // fs2.c
    public boolean i() {
        String str = this.f129270n;
        boolean zG4 = com.tencent.mm.storage.d3.g4(str);
        m1 m1Var = this.f129272p;
        if (zG4) {
            n8 n8VarGa = ((ox0.t1) ((mx0.y) bv4.n0.c(mx0.y.class))).ga(str);
            kotlin.jvm.internal.o.d(n8VarGa);
            m1.k(m1Var, n8VarGa, this.f129271o);
        } else {
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
            kotlin.jvm.internal.o.d(d3VarN);
            m1.j(m1Var, d3VarN);
        }
        return true;
    }

    @Override // fs2.c
    public String j() {
        return "insert kefu contact " + this.f129270n;
    }
}
