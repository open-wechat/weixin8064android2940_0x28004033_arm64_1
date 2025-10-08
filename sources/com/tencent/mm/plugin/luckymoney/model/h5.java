package com.tencent.mm.plugin.luckymoney.model;

import wq4.se6;
import wq4.te6;

/* loaded from: classes2.dex */
public class h5 extends com.tencent.mm.wallet_core.model.y0 {

    /* renamed from: r, reason: collision with root package name */
    public te6 f136687r;

    public h5(String str, String str2, String str3) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new se6();
        lVar.f66575b = new te6();
        lVar.f66577d = 5160;
        lVar.f66576c = "/cgi-bin/mmpay-bin/unionhb/businesscallbackunionhb";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f200676n = oVarA;
        se6 se6Var = (se6) oVarA.f66620a.f66594a;
        se6Var.f409842d = str;
        se6Var.f409843e = str2;
        se6Var.f409844f = str3;
        se6Var.f409845g = 0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneLuckyMoneyBusinessCallbackUnion", "NetSceneLuckyMoneyBusinessCallbackUnion request sendId: %s, %s", str, str3);
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void K(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        te6 te6Var = (te6) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f136687r = te6Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneLuckyMoneyBusinessCallbackUnion", "retcode: %s, retmsg: %s", Integer.valueOf(te6Var.f410723d), this.f136687r.f410724e);
        com.tencent.mm.modelbase.u0 u0Var = this.f200677o;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void L(com.tencent.mm.network.v0 v0Var) {
        te6 te6Var = (te6) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f200671f = te6Var.f410723d;
        this.f200673h = te6Var.f410724e;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 5160;
    }
}
