package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;

/* loaded from: classes7.dex */
public final class gb extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewPrepareUI f138311d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb(LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI) {
        super(false);
        this.f138311d = luckyMoneyNewPrepareUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View v16) throws ClassNotFoundException {
        kotlin.jvm.internal.o.g(v16, "v");
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = this.f138311d;
        g0Var.c(11701, 4, 0, 0, Integer.valueOf(luckyMoneyNewPrepareUI.a7()), 6);
        com.tencent.mm.plugin.luckymoney.model.z4.o(luckyMoneyNewPrepareUI, LuckyMoneyNewPrepareUI.f137551u2, luckyMoneyNewPrepareUI.U, luckyMoneyNewPrepareUI.X, true);
        View view = luckyMoneyNewPrepareUI.f137594v;
        if (view != null) {
            view.postDelayed(new fb(luckyMoneyNewPrepareUI), 100L);
        }
    }
}
