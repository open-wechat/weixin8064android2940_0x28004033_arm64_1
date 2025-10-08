package com.tencent.mm.plugin.game.model;

import com.tencent.mm.sdk.platformtools.x8;
import wq4.il3;
import wq4.jl3;

/* loaded from: classes4.dex */
public class h3 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f131894d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f131895e;

    public h3(String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new il3();
        lVar.f66575b = new jl3();
        lVar.f66576c = "/cgi-bin/mmgame-bin/gethvgamemenu";
        lVar.f66577d = 1369;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f131895e = oVarA;
        il3 il3Var = (il3) oVarA.f66620a.f66594a;
        il3Var.f401708e = com.tencent.mm.sdk.platformtools.k2.d();
        String strC0 = x8.c0(com.tencent.mm.sdk.platformtools.a3.f181960a);
        il3Var.f401709f = strC0;
        il3Var.f401707d = str;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneHVGameGetMenu", "lang=%s, country=%s, appid=%s", il3Var.f401708e, strC0, str);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f131894d = u0Var;
        return dispatch(sVar, this.f131895e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1369;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneHVGameGetMenu", "errType = " + i17 + ", errCode = " + i18 + ", errMsg = " + str, null);
        if (i17 != 0 || i18 != 0) {
            this.f131894d.onSceneEnd(i17, i18, str, this);
        } else if (((jl3) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a) == null) {
            this.f131894d.onSceneEnd(i17, i18, str, this);
        } else {
            this.f131894d.onSceneEnd(i17, i18, str, this);
        }
    }
}
