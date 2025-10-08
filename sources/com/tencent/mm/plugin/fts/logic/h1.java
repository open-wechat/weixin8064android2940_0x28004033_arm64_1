package com.tencent.mm.plugin.fts.logic;

import java.util.HashSet;

/* loaded from: classes9.dex */
public final class h1 extends fs2.c {

    /* renamed from: n, reason: collision with root package name */
    public int f129322n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ m1 f129323o;

    public h1(m1 m1Var) {
        this.f129323o = m1Var;
    }

    @Override // fs2.c
    public String getName() {
        return "UpdateKefuContactTask";
    }

    @Override // fs2.c
    public boolean i() {
        es2.v vVarMa;
        m1 m1Var = this.f129323o;
        for (String str : new HashSet(m1Var.f129357h)) {
            kotlin.jvm.internal.o.d(str);
            m1Var.getClass();
            es2.z zVar = (es2.z) bv4.n0.c(es2.z.class);
            long jB = (zVar == null || (vVarMa = ((com.tencent.mm.plugin.fts.d0) zVar).Ma()) == null) ? 0L : ((com.tencent.mm.plugin.fts.p) vVarMa).b(str);
            ls2.e eVar = m1Var.f129355f;
            if (eVar != null) {
                eVar.I(str, jB);
            }
            m1Var.f129357h.remove(str);
            this.f129322n++;
        }
        return true;
    }

    @Override // fs2.c
    public String j() {
        return "update kefu contact count: " + this.f129322n;
    }
}
