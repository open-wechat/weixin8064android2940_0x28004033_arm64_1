package com.tencent.mm.plugin.luckymoney.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public class u5 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyIndexUI f138871d;

    public u5(LuckyMoneyIndexUI luckyMoneyIndexUI) {
        this.f138871d = luckyMoneyIndexUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f138871d.finish();
        return true;
    }
}
