package com.tencent.mm.plugin.game.model;

import vv2.j5;
import vv2.k5;

/* loaded from: classes4.dex */
public class j3 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f131911d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f131912e;

    public j3(String str, String str2, String str3, boolean z16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new j5();
        lVar.f66575b = new k5();
        lVar.f66576c = "/cgi-bin/mmgame-bin/newsubscribenewgame";
        lVar.f66577d = 1219;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f131912e = oVarA;
        j5 j5Var = (j5) oVarA.f66620a.f66594a;
        j5Var.f386539e = str;
        j5Var.f386538d = str2;
        j5Var.f386540f = str3;
        j5Var.f386542h = z16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f131911d = u0Var;
        return dispatch(sVar, this.f131912e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1219;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGameSubscription", "errType = " + i17 + ", errCode = " + i18, null);
        this.f131911d.onSceneEnd(i17, i18, str, this);
    }
}
