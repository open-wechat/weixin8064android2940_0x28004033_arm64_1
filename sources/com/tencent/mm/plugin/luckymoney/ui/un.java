package com.tencent.mm.plugin.luckymoney.ui;

import com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI;

/* loaded from: classes10.dex */
public final class un implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sn f138899d;

    public un(sn snVar) {
        this.f138899d = snVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        sn snVar = this.f138899d;
        if (snVar != null) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            LuckyMoneyPrepareUI.AnonymousClass19 anonymousClass19 = LuckyMoneyPrepareUI.AnonymousClass19.this;
            LuckyMoneyPrepareUI luckyMoneyPrepareUI = LuckyMoneyPrepareUI.this;
            String str = LuckyMoneyPrepareUI.f137883x2;
            Integer numValueOf = Integer.valueOf(luckyMoneyPrepareUI.f7());
            LuckyMoneyPrepareUI luckyMoneyPrepareUI2 = LuckyMoneyPrepareUI.this;
            g0Var.c(18890, 6, numValueOf, luckyMoneyPrepareUI2.S1, luckyMoneyPrepareUI2.h7(), luckyMoneyPrepareUI2.e7(), luckyMoneyPrepareUI2.g7());
        }
    }
}
