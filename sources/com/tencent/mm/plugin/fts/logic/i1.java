package com.tencent.mm.plugin.fts.logic;

/* loaded from: classes9.dex */
public final class i1 implements ht4.x0 {

    /* renamed from: d */
    public final /* synthetic */ m1 f129328d;

    public i1(m1 m1Var) {
        this.f129328d = m1Var;
    }

    @Override // ht4.x0
    public final void g(int i16, ht4.y0 y0Var, Object obj) {
        es2.y yVar;
        m1 m1Var = this.f129328d;
        if (m1Var.f223646d && (obj instanceof String)) {
            String str = (String) obj;
            if (com.tencent.mm.storage.d3.z3(str)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchKefuContactLogic", "onContactChangeListener " + obj + ", " + i16, null);
                if ((i16 == 3 || i16 == 4) && (yVar = m1Var.f129354e) != null) {
                    ((com.tencent.mm.plugin.fts.t) yVar).b(m1Var.f129356g + 1, new c1(m1Var, str, m1Var.f129359m));
                }
            }
        }
    }
}
