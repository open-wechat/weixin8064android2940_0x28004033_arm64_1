package com.tencent.mm.plugin.luckymoney.ui;

/* loaded from: classes10.dex */
public final class qc implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ oc f138720d;

    public qc(oc ocVar) {
        this.f138720d = ocVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        oc ocVar = this.f138720d;
        if (ocVar != null) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            String str = LuckyMoneyNewPrepareUI.f137548r2;
            LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = ((na) ocVar).f138600a;
            g0Var.c(18890, 6, Integer.valueOf(luckyMoneyNewPrepareUI.e7()), luckyMoneyNewPrepareUI.N1, luckyMoneyNewPrepareUI.g7(), luckyMoneyNewPrepareUI.d7(), luckyMoneyNewPrepareUI.f7());
        }
    }
}
