package com.tencent.mm.plugin.fts.logic;

/* loaded from: classes9.dex */
public final class j1 implements ht4.x0 {

    /* renamed from: d */
    public final /* synthetic */ m1 f129333d;

    public j1(m1 m1Var) {
        this.f129333d = m1Var;
    }

    @Override // ht4.x0
    public final void g(int i16, ht4.y0 y0Var, Object obj) {
        es2.y yVar;
        m1 m1Var = this.f129333d;
        if (m1Var.f223646d && (obj instanceof String)) {
            String str = (String) obj;
            if (com.tencent.mm.storage.d3.g4(str) || com.tencent.mm.storage.d3.z3(str)) {
                if (i16 == 2) {
                    es2.y yVar2 = m1Var.f129354e;
                    if (yVar2 != null) {
                        ((com.tencent.mm.plugin.fts.t) yVar2).b(m1Var.f129356g + 1, new c1(m1Var, str, m1Var.f129359m));
                        return;
                    }
                    return;
                }
                if (i16 != 3) {
                    if (i16 == 5 && (yVar = m1Var.f129354e) != null) {
                        ((com.tencent.mm.plugin.fts.t) yVar).b(m1Var.f129356g + 1, new b1(m1Var, str));
                        return;
                    }
                    return;
                }
                es2.y yVar3 = m1Var.f129354e;
                if (yVar3 != null) {
                    ((com.tencent.mm.plugin.fts.t) yVar3).b(m1Var.f129356g + 1, new g1(m1Var, str));
                }
            }
        }
    }
}
