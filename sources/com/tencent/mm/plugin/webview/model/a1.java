package com.tencent.mm.plugin.webview.model;

import wq4.pc3;
import wq4.qc3;

/* loaded from: classes2.dex */
public class a1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f172724d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f172725e;

    public a1(String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new pc3();
        lVar.f66575b = new qc3();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/oauth_getrandomavatar";
        lVar.f66577d = 2785;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f172724d = oVarA;
        ((pc3) oVarA.f66620a.f66594a).f407281d = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f172725e = u0Var;
        return dispatch(sVar, this.f172724d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2785;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        this.f172725e.onSceneEnd(i17, i18, str, this);
    }
}
