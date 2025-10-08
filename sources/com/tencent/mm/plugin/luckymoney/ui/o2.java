package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;

/* loaded from: classes7.dex */
public class o2 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.luckymoney.model.z0 f138618d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyDetailUI f138619e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2(LuckyMoneyDetailUI luckyMoneyDetailUI, com.tencent.mm.plugin.luckymoney.model.z0 z0Var) {
        super(false);
        this.f138619e = luckyMoneyDetailUI;
        this.f138618d = z0Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        int i16 = this.f138618d.f137020J;
        int i17 = LuckyMoneyDetailUI.f137356j3;
        LuckyMoneyDetailUI luckyMoneyDetailUI = this.f138619e;
        luckyMoneyDetailUI.getClass();
        g0Var.c(11701, Integer.valueOf(i16 == 2 ? 13 : 7), 0, 0, 0, 3);
        com.tencent.mm.plugin.luckymoney.model.z4.p(luckyMoneyDetailUI, 1, false);
    }
}
