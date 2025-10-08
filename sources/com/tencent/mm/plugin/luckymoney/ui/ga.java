package com.tencent.mm.plugin.luckymoney.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public final class ga implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewPrepareUI f138310d;

    public ga(LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI) {
        this.f138310d = luckyMoneyNewPrepareUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        kotlin.jvm.internal.o.g(menuItem, "menuItem");
        String str = LuckyMoneyNewPrepareUI.f137548r2;
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = this.f138310d;
        luckyMoneyNewPrepareUI.getClass();
        y45.j0 j0Var = new y45.j0(luckyMoneyNewPrepareUI, 1, false);
        j0Var.f198461i = new jc(luckyMoneyNewPrepareUI);
        j0Var.f198469q = new kc(luckyMoneyNewPrepareUI);
        j0Var.u();
        return true;
    }
}
