package com.tencent.mm.plugin.luckymoney.ui;

import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes7.dex */
public final class ha implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewPrepareUI f138350d;

    public ha(LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI) {
        this.f138350d = luckyMoneyNewPrepareUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem item) {
        kotlin.jvm.internal.o.g(item, "item");
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = this.f138350d;
        com.tencent.mm.plugin.luckymoney.model.x0 x0Var = luckyMoneyNewPrepareUI.f137580p0;
        if (x0Var != null) {
            if (!com.tencent.mm.sdk.platformtools.x8.K0(x0Var != null ? x0Var.f136967r : null)) {
                AppCompatActivity context = luckyMoneyNewPrepareUI.getContext();
                com.tencent.mm.plugin.luckymoney.model.x0 x0Var2 = luckyMoneyNewPrepareUI.f137580p0;
                com.tencent.mm.wallet_core.ui.r1.Y(context, x0Var2 != null ? x0Var2.f136967r : null, false);
                return true;
            }
        }
        com.tencent.mm.wallet_core.ui.r1.Y(luckyMoneyNewPrepareUI.getContext(), LuckyMoneyNewPrepareUI.f137549s2, false);
        return true;
    }
}
