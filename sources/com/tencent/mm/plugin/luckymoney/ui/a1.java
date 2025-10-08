package com.tencent.mm.plugin.luckymoney.ui;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class a1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyCanShareListUI f138033d;

    public a1(LuckyMoneyCanShareListUI luckyMoneyCanShareListUI) {
        this.f138033d = luckyMoneyCanShareListUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f138033d.finish();
        return true;
    }
}
