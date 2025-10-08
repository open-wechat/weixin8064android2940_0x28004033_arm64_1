package com.tencent.mm.plugin.fts.logic;

/* loaded from: classes9.dex */
public final class k1 implements ht4.o0 {

    /* renamed from: d */
    public final /* synthetic */ m1 f129346d;

    public k1(m1 m1Var) {
        this.f129346d = m1Var;
    }

    @Override // ht4.o0
    public final void onNotifyChange(String str, ht4.u0 u0Var) {
        m1 m1Var = this.f129346d;
        if (m1Var.f223646d && u0Var != null && (u0Var.f264845d instanceof String)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchKefuContactLogic", "onKefuContactChangeListener, " + u0Var.f264845d + ", " + u0Var.f264843b, null);
            int i16 = u0Var.f264843b;
            if (i16 == 3 || i16 == 4) {
                Object obj = u0Var.f264845d;
                kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.String");
                String str2 = (String) obj;
                es2.y yVar = m1Var.f129354e;
                if (yVar != null) {
                    ((com.tencent.mm.plugin.fts.t) yVar).b(m1Var.f129356g + 1, new c1(m1Var, str2, m1Var.f129359m));
                }
            }
        }
    }
}
