package com.tencent.mm.plugin.luckymoney.ui;

import wq4.kt3;

/* loaded from: classes10.dex */
public class cf implements com.tencent.mm.plugin.wallet_core.utils.j0 {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.luckymoney.model.s5 f138144a;

    /* renamed from: b */
    public final /* synthetic */ LuckyMoneyNewYearReceiveUIV2 f138145b;

    public cf(LuckyMoneyNewYearReceiveUIV2 luckyMoneyNewYearReceiveUIV2, com.tencent.mm.plugin.luckymoney.model.s5 s5Var) {
        this.f138145b = luckyMoneyNewYearReceiveUIV2;
        this.f138144a = s5Var;
    }

    @Override // com.tencent.mm.plugin.wallet_core.utils.j0
    public void a(kt3 kt3Var) {
        int i16 = kt3Var.f403434e;
        LuckyMoneyNewYearReceiveUIV2 luckyMoneyNewYearReceiveUIV2 = this.f138145b;
        if (i16 != 2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUIV2", "click right button", null);
            luckyMoneyNewYearReceiveUIV2.finish();
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUIV2", "click left button", null);
        com.tencent.mm.plugin.luckymoney.model.y5 y5Var = luckyMoneyNewYearReceiveUIV2.L1;
        int i17 = y5Var.f137004h;
        int i18 = y5Var.f137005i;
        String str = y5Var.f137006m;
        String str2 = y5Var.f137007n;
        String str3 = y5Var.P;
        String str4 = this.f138144a.f136895w;
        luckyMoneyNewYearReceiveUIV2.J1 = true;
        luckyMoneyNewYearReceiveUIV2.doSceneProgress(new com.tencent.mm.plugin.luckymoney.model.s5(i17, i18, str, str2, com.tencent.mm.plugin.luckymoney.model.z4.l(), nt0.w1.m(), luckyMoneyNewYearReceiveUIV2.getIntent().getStringExtra("key_username"), "v1.0", str3, str4), true);
    }
}
