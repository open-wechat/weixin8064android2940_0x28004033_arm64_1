package com.tencent.mm.plugin.luckymoney.ui;

/* loaded from: classes10.dex */
public final class pc implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ oc f138680d;

    public pc(oc ocVar) {
        this.f138680d = ocVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        oc ocVar = this.f138680d;
        if (ocVar != null) {
            na naVar = (na) ocVar;
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            String str = LuckyMoneyNewPrepareUI.f137548r2;
            LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = naVar.f138600a;
            g0Var.c(18890, 7, Integer.valueOf(luckyMoneyNewPrepareUI.e7()), luckyMoneyNewPrepareUI.N1, luckyMoneyNewPrepareUI.g7(), luckyMoneyNewPrepareUI.d7(), luckyMoneyNewPrepareUI.f7());
            luckyMoneyNewPrepareUI.b7(naVar.f138601b);
        }
    }
}
