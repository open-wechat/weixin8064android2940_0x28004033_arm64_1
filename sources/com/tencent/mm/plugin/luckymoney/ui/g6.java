package com.tencent.mm.plugin.luckymoney.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class g6 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyMyRecordUI f138303d;

    public g6(LuckyMoneyMyRecordUI luckyMoneyMyRecordUI) {
        this.f138303d = luckyMoneyMyRecordUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f138303d.finish();
        return true;
    }
}
