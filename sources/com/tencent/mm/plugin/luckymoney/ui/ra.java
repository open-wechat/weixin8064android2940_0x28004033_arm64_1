package com.tencent.mm.plugin.luckymoney.ui;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public final class ra implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewPrepareUI f138752d;

    public ra(LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI) {
        this.f138752d = luckyMoneyNewPrepareUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        kotlin.jvm.internal.o.g(menuItem, "menuItem");
        int itemId = menuItem.getItemId();
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = this.f138752d;
        int i17 = luckyMoneyNewPrepareUI.U;
        i13.k kVar = i13.k.f266230a;
        if (itemId == 1) {
            luckyMoneyNewPrepareUI.U = 1;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11701, 4, 0, 0, Integer.valueOf(luckyMoneyNewPrepareUI.a7()), 2);
            luckyMoneyNewPrepareUI.X1 = 3;
            i13.k.f266234e = 2;
            kVar.a(12);
        } else if (itemId == 2) {
            luckyMoneyNewPrepareUI.U = 0;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11701, 4, 0, 0, Integer.valueOf(luckyMoneyNewPrepareUI.a7()), 3);
            luckyMoneyNewPrepareUI.X1 = 2;
            i13.k.f266234e = 1;
            kVar.a(13);
        } else if (itemId == 3) {
            luckyMoneyNewPrepareUI.U = 3;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11701, 4, 0, 0, Integer.valueOf(luckyMoneyNewPrepareUI.a7()), 13);
            luckyMoneyNewPrepareUI.X1 = 4;
            i13.k.f266234e = 3;
            kVar.a(14);
        }
        if (luckyMoneyNewPrepareUI.Q1 && i17 != luckyMoneyNewPrepareUI.U) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22237, 2);
            luckyMoneyNewPrepareUI.R1 = true;
        }
        luckyMoneyNewPrepareUI.o7(i17);
    }
}
