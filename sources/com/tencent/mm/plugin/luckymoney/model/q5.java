package com.tencent.mm.plugin.luckymoney.model;

import wq4.pd5;
import wq4.qd5;

/* loaded from: classes4.dex */
public class q5 extends com.tencent.mm.wallet_core.model.d1 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f136848d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f136849e;

    public q5(String str, String str2, int i16, String str3, String str4) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneLuckyMoneyReport", "NetSceneLuckyMoneyReport() sendId:%s unique_id:%s reportType:%s sendUsername:%s recvUserName:%s", str, str2, Integer.valueOf(i16), str3, str4);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        pd5 pd5Var = new pd5();
        pd5Var.f407297d = str;
        pd5Var.f407298e = str2;
        pd5Var.f407299f = i16;
        pd5Var.f407300g = str3;
        pd5Var.f407301h = str4;
        lVar.f66574a = pd5Var;
        lVar.f66575b = new qd5();
        lVar.f66576c = "/cgi-bin/mmpay-bin/ftfhb/wxhbreport";
        lVar.f66577d = 2715;
        this.f136848d = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f136849e = u0Var;
        return dispatch(sVar, this.f136848d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2715;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr, long j16) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneLuckyMoneyReport", "errType = %s errCode = %s errMsg = %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
        }
        this.f136849e.onSceneEnd(i17, i18, str, this);
    }
}
