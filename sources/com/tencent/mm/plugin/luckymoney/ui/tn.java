package com.tencent.mm.plugin.luckymoney.ui;

import com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI;

/* loaded from: classes10.dex */
public final class tn implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sn f138854d;

    public tn(sn snVar) {
        this.f138854d = snVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        sn snVar = this.f138854d;
        if (snVar != null) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            LuckyMoneyPrepareUI.AnonymousClass19 anonymousClass19 = LuckyMoneyPrepareUI.AnonymousClass19.this;
            LuckyMoneyPrepareUI luckyMoneyPrepareUI = LuckyMoneyPrepareUI.this;
            String str = LuckyMoneyPrepareUI.f137883x2;
            Integer numValueOf = Integer.valueOf(luckyMoneyPrepareUI.f7());
            LuckyMoneyPrepareUI luckyMoneyPrepareUI2 = LuckyMoneyPrepareUI.this;
            g0Var.c(18890, 7, numValueOf, luckyMoneyPrepareUI2.S1, luckyMoneyPrepareUI2.h7(), luckyMoneyPrepareUI2.e7(), luckyMoneyPrepareUI2.g7());
            LuckyMoneyPrepareUI.M6(luckyMoneyPrepareUI2, anonymousClass19.f137956e);
        }
    }
}
