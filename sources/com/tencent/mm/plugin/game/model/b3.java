package com.tencent.mm.plugin.game.model;

import java.util.LinkedList;
import wq4.dx2;
import wq4.ex2;

/* loaded from: classes4.dex */
public class b3 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f131803d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f131804e;

    /* renamed from: f */
    public final String f131805f;

    public b3(String str, String str2, LinkedList linkedList) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new dx2();
        lVar.f66575b = new ex2();
        lVar.f66576c = "/cgi-bin/mmgame-bin/gamecentersearchrecommend";
        lVar.f66577d = 1329;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        if (str2 == null) {
            this.f131805f = "";
        } else {
            this.f131805f = str2.trim();
        }
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f131804e = oVarA;
        dx2 dx2Var = (dx2) oVarA.f66620a.f66594a;
        dx2Var.f397720f = str;
        dx2Var.f397718d = str2;
        dx2Var.f397719e = linkedList;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f131803d = u0Var;
        return dispatch(sVar, this.f131804e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1329;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGameSearchRecmd", "errType = " + i17 + ", errCode = " + i18, null);
        this.f131803d.onSceneEnd(i17, i18, str, this);
    }
}
