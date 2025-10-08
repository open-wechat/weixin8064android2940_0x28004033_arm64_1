package com.tencent.mm.plugin.game.model;

import wq4.dk5;
import wq4.ek5;

/* loaded from: classes2.dex */
public class i3 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f131903d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f131904e;

    public i3(int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSearchGameList", "offset: %d, limit: %d", Integer.valueOf(i16), Integer.valueOf(i17));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new dk5();
        lVar.f66575b = new ek5();
        lVar.f66576c = "/cgi-bin/mmgame-bin/searchgamelist";
        lVar.f66577d = 1215;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f131904e = oVarA;
        dk5 dk5Var = (dk5) oVarA.f66620a.f66594a;
        dk5Var.f397405d = i16;
        dk5Var.f397406e = i17;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f131903d = u0Var;
        return dispatch(sVar, this.f131904e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1215;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSearchGameList", "errType = " + i17 + ", errCode = " + i18, null);
        this.f131903d.onSceneEnd(i17, i18, str, this);
    }
}
