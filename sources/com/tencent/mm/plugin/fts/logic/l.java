package com.tencent.mm.plugin.fts.logic;

/* loaded from: classes9.dex */
public class l implements ht4.x0 {

    /* renamed from: d */
    public final /* synthetic */ v0 f129348d;

    public l(v0 v0Var) {
        this.f129348d = v0Var;
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        v0 v0Var = this.f129348d;
        if (v0Var.f223646d) {
            String str = (String) obj;
            if (!v0Var.m(str)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchContactLogic", "onConversationChangeListener filterByUsername %s", str);
                return;
            }
            com.tencent.mm.storage.d3 d3VarL = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().L(str);
            if (d3VarL != null && (!v0Var.o(d3VarL) || d3VarL.o2())) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchContactLogic", "onContactChangedListener hit cache and filter contact %s", str);
                return;
            }
            if (i16 != 2) {
                if (i16 == 3) {
                    if (v0Var.f129464i.contains(str) || v0Var.f129465m.containsKey(str)) {
                        return;
                    }
                    ((com.tencent.mm.plugin.fts.t) v0Var.f129460e).b(65556, new c0(v0Var, str));
                    return;
                }
                if (i16 != 5) {
                    return;
                }
            }
            if (v0Var.f129465m.containsKey(str)) {
                return;
            }
            ((com.tencent.mm.plugin.fts.t) v0Var.f129460e).b(65556, new b0(v0Var, str));
        }
    }
}
