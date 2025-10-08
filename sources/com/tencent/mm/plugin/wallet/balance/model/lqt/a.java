package com.tencent.mm.plugin.wallet.balance.model.lqt;

import wq4.n4;
import wq4.o4;

/* loaded from: classes8.dex */
public class a extends com.tencent.mm.wallet_core.model.h1 {
    public a(String str, String str2, String str3, String str4, long j16, int i16, int i17) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new n4();
        lVar.f66575b = new o4();
        lVar.f66577d = 2780;
        lVar.f66576c = "/cgi-bin/mmpay-bin/addplan";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        n4 n4Var = (n4) oVarA.f66620a.f66594a;
        n4Var.f405366i = str;
        n4Var.f405362e = str2;
        n4Var.f405363f = str3;
        n4Var.f405364g = str4;
        n4Var.f405361d = j16;
        n4Var.f405365h = i16;
        n4Var.f405367m = i17;
        k(oVarA);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CgiLqtAddPlan", "card_tail: %s, amount: %s, day: %s, planId: %s", str3, Long.valueOf(j16), Integer.valueOf(i16), Integer.valueOf(i17));
    }
}
