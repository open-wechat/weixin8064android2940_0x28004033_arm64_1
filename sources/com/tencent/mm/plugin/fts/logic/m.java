package com.tencent.mm.plugin.fts.logic;

/* loaded from: classes9.dex */
public class m implements ht4.x0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f129352d;

    public m(v0 v0Var) {
        this.f129352d = v0Var;
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        v0 v0Var = this.f129352d;
        if (v0Var.f223646d) {
            String str = (String) obj;
            if (!v0Var.m(str)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchContactLogic", "onContactChangedListener filterByUsername %s", str);
                return;
            }
            com.tencent.mm.storage.d3 d3VarL = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().L(str);
            if (d3VarL != null && !v0Var.o(d3VarL)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchContactLogic", "onContactChangedListener hit cache and filter contact %s", str);
                return;
            }
            if (i16 == 2) {
                ((com.tencent.mm.plugin.fts.t) v0Var.f129460e).b(65556, new y(v0Var, str));
            } else {
                if (i16 == 3 || i16 == 4) {
                    if (v0Var.f129465m.containsKey(str)) {
                        return;
                    }
                    ((com.tencent.mm.plugin.fts.t) v0Var.f129460e).b(65556, new b0(v0Var, str));
                    return;
                }
                if (i16 != 5) {
                    return;
                }
                ((com.tencent.mm.plugin.fts.t) v0Var.f129460e).b(65556, new x(v0Var, str));
            }
        }
    }
}
