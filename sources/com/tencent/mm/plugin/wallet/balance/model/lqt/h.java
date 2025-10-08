package com.tencent.mm.plugin.wallet.balance.model.lqt;

import wq4.p74;
import wq4.q74;

/* loaded from: classes4.dex */
public class h extends com.tencent.mm.wallet_core.model.h1 {
    public h(int i16, int i17, String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new p74();
        lVar.f66575b = new q74();
        lVar.f66577d = 2507;
        lVar.f66576c = "/cgi-bin/mmpay-bin/manageplan";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        p74 p74Var = (p74) oVarA.f66620a.f66594a;
        p74Var.f407163d = i16;
        p74Var.f407164e = i17;
        p74Var.f407165f = str;
        k(oVarA);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CgiLqtManagePlan", "type: %s, planId: %s", Integer.valueOf(i16), Integer.valueOf(i17));
    }
}
