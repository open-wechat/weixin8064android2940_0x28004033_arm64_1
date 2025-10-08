package com.tencent.mm.plugin.webview.model;

import wq4.rc3;
import wq4.sc3;

/* loaded from: classes4.dex */
public class b1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f172749d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f172750e;

    /* renamed from: f, reason: collision with root package name */
    public Object f172751f;

    public b1(String str, String str2, int i16, int i17) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new rc3();
        lVar.f66575b = new sc3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getreadingmodeinfo";
        lVar.f66577d = 673;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f172749d = oVarA;
        rc3 rc3Var = (rc3) oVarA.f66620a.f66594a;
        rc3Var.f408951d = str;
        rc3Var.f408952e = str2;
        rc3Var.f408953f = i16;
        rc3Var.f408954g = i17;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetReadingModeInfoProxy", "doScene", null);
        this.f172750e = u0Var;
        return dispatch(sVar, this.f172749d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 673;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetReadingModeInfoProxy", "errType = " + i17 + ", errCode = " + i18, null);
        this.f172750e.onSceneEnd(i17, i18, str, this);
        if (i17 == 0 && i18 == 0) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneGetReadingModeInfoProxy", "errType = " + i17 + ", errCode = " + i18, null);
    }
}
