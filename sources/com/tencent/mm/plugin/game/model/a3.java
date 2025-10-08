package com.tencent.mm.plugin.game.model;

import java.util.LinkedList;
import wq4.gx2;
import wq4.hx2;

/* loaded from: classes4.dex */
public class a3 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f131770d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f131771e;

    public a3(String str, LinkedList linkedList, LinkedList linkedList2, int i16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new gx2();
        lVar.f66575b = new hx2();
        lVar.f66576c = "/cgi-bin/mmgame-bin/gamecentersearch";
        lVar.f66577d = v61.e.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f131771e = oVarA;
        gx2 gx2Var = (gx2) oVarA.f66620a.f66594a;
        gx2Var.f400353f = str;
        gx2Var.f400351d = linkedList;
        gx2Var.f400352e = linkedList2;
        gx2Var.f400355h = i16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f131770d = u0Var;
        return dispatch(sVar, this.f131771e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return v61.e.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGameCenterSearch", "errType = " + i17 + ", errCode = " + i18, null);
        this.f131770d.onSceneEnd(i17, i18, str, this);
    }
}
