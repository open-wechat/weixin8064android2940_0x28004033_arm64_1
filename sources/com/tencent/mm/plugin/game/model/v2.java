package com.tencent.mm.plugin.game.model;

/* loaded from: classes6.dex */
public class v2 implements com.tencent.mm.modelbase.u0 {
    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        rg0.j1.d().s(2641, this);
        if (i16 != 0 || i17 != 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGameIndex4TabNav", "update gameIndexTabNav data fail", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGameIndex4TabNav", "update gameIndexTabNav data success", null);
            com.tencent.mm.sdk.platformtools.x3.h(new u2(this, (vv2.c2) ((z2) n1Var).f132137e.f66621b.f66604a));
        }
    }
}
