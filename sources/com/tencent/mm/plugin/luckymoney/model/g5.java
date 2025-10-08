package com.tencent.mm.plugin.luckymoney.model;

import wq4.al3;
import wq4.zk3;

/* loaded from: classes2.dex */
public class g5 extends com.tencent.mm.wallet_core.model.y0 {

    /* renamed from: r, reason: collision with root package name */
    public al3 f136672r;

    public g5(String str, String str2, String str3) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new zk3();
        lVar.f66575b = new al3();
        lVar.f66577d = 2929;
        lVar.f66576c = "/cgi-bin/mmpay-bin/ftfhb/businesscallbackwxhb";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f200676n = oVarA;
        zk3 zk3Var = (zk3) oVarA.f66620a.f66594a;
        zk3Var.f416125d = str;
        zk3Var.f416126e = str2;
        zk3Var.f416127f = str3;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneLuckyMoneyBusinessCallback", "sendId: %s, %s", str, str3);
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void K(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        al3 al3Var = (al3) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f136672r = al3Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneLuckyMoneyBusinessCallback", "retcode: %s, retmsg: %s", Integer.valueOf(al3Var.f394880d), this.f136672r.f394881e);
        com.tencent.mm.modelbase.u0 u0Var = this.f200677o;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void L(com.tencent.mm.network.v0 v0Var) {
        al3 al3Var = (al3) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f200671f = al3Var.f394880d;
        this.f200673h = al3Var.f394881e;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2929;
    }
}
