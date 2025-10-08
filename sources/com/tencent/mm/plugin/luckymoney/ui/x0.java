package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;

/* loaded from: classes10.dex */
public class x0 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyBusiReceiveUIV2 f139000d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(LuckyMoneyBusiReceiveUIV2 luckyMoneyBusiReceiveUIV2) {
        super(false);
        this.f139000d = luckyMoneyBusiReceiveUIV2;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBusiReceiveUIV2", "open btn click", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11701, 10, 0, 0, 0, 2);
        LuckyMoneyBusiReceiveUIV2 luckyMoneyBusiReceiveUIV2 = this.f139000d;
        luckyMoneyBusiReceiveUIV2.f137342t.setClickable(false);
        luckyMoneyBusiReceiveUIV2.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBusiReceiveUIV2", "do open hb", null);
        com.tencent.mm.plugin.luckymoney.model.f5 f5Var = luckyMoneyBusiReceiveUIV2.D;
        luckyMoneyBusiReceiveUIV2.doSceneProgress(new com.tencent.mm.plugin.luckymoney.model.e5(f5Var.f136631i, f5Var.f136630h, f5Var.f136632m, luckyMoneyBusiReceiveUIV2.getIntent().getStringExtra("packageExt"), luckyMoneyBusiReceiveUIV2.f137346x), false);
        luckyMoneyBusiReceiveUIV2.f137342t.setVisibility(8);
        com.tencent.mm.plugin.luckymoney.model.z4.G(luckyMoneyBusiReceiveUIV2.f137344v, 0);
    }
}
