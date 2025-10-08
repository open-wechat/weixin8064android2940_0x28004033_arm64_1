package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;

/* loaded from: classes7.dex */
public class u extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.luckymoney.model.z0 f138857d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyBusiDetailUI f138858e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(LuckyMoneyBusiDetailUI luckyMoneyBusiDetailUI, com.tencent.mm.plugin.luckymoney.model.z0 z0Var) {
        super(false);
        this.f138858e = luckyMoneyBusiDetailUI;
        this.f138857d = z0Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        int i16 = this.f138857d.f137020J;
        int i17 = LuckyMoneyBusiDetailUI.Q;
        LuckyMoneyBusiDetailUI luckyMoneyBusiDetailUI = this.f138858e;
        luckyMoneyBusiDetailUI.getClass();
        g0Var.c(11701, Integer.valueOf(i16 == 2 ? 13 : 7), 0, 0, 0, 3);
        com.tencent.mm.plugin.luckymoney.model.z4.p(luckyMoneyBusiDetailUI, 1, false);
    }
}
