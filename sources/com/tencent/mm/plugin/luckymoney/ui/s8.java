package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;

/* loaded from: classes7.dex */
public final class s8 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewDetailUI f138795d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.luckymoney.model.z0 f138796e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s8(LuckyMoneyNewDetailUI luckyMoneyNewDetailUI, com.tencent.mm.plugin.luckymoney.model.z0 z0Var) {
        super(false);
        this.f138795d = luckyMoneyNewDetailUI;
        this.f138796e = z0Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        int i16 = this.f138796e.f137020J;
        int i17 = LuckyMoneyNewDetailUI.f137478l3;
        LuckyMoneyNewDetailUI luckyMoneyNewDetailUI = this.f138795d;
        luckyMoneyNewDetailUI.getClass();
        g0Var.c(11701, Integer.valueOf(i16 == 2 ? 13 : 7), 0, 0, 0, 3);
        com.tencent.mm.plugin.luckymoney.model.z4.p(luckyMoneyNewDetailUI, 1, false);
    }
}
