package com.tencent.mm.plugin.wallet.balance.model.lqt;

import wq4.se4;
import wq4.te4;

/* loaded from: classes8.dex */
public class i extends com.tencent.mm.wallet_core.model.h1 {
    public i(int i16, String str, String str2, String str3, long j16, int i17, String str4) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new se4();
        lVar.f66575b = new te4();
        lVar.f66577d = 2614;
        lVar.f66576c = "/cgi-bin/mmpay-bin/modifyplan";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        se4 se4Var = (se4) oVarA.f66620a.f66594a;
        se4Var.f409835d = i16;
        se4Var.f409836e = str;
        se4Var.f409837f = str2;
        se4Var.f409838g = str3;
        se4Var.f409839h = j16;
        se4Var.f409840i = i17;
        se4Var.f409841m = str4;
        k(oVarA);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CgiLqtModifyPlan", "plan_id: %s, card_tail: %s, amount: %s, day: %s", Integer.valueOf(i16), str2, Long.valueOf(j16), Integer.valueOf(i17));
    }
}
