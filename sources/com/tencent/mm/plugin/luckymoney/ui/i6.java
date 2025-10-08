package com.tencent.mm.plugin.luckymoney.ui;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class i6 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ j6 f138397d;

    public i6(j6 j6Var) {
        this.f138397d = j6Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        j6 j6Var = this.f138397d;
        if (itemId == 1) {
            LuckyMoneyMyRecordUI luckyMoneyMyRecordUI = j6Var.f138426d;
            if (luckyMoneyMyRecordUI.f137462h != 2) {
                luckyMoneyMyRecordUI.f137462h = 2;
                LuckyMoneyMyRecordUI.M6(luckyMoneyMyRecordUI);
                j6Var.f138426d.O6();
                j6Var.f138426d.N6();
                return;
            }
            return;
        }
        if (itemId != 2) {
            return;
        }
        LuckyMoneyMyRecordUI luckyMoneyMyRecordUI2 = j6Var.f138426d;
        if (luckyMoneyMyRecordUI2.f137462h != 1) {
            luckyMoneyMyRecordUI2.f137462h = 1;
            LuckyMoneyMyRecordUI.M6(luckyMoneyMyRecordUI2);
            j6Var.f138426d.O6();
            j6Var.f138426d.N6();
        }
    }
}
