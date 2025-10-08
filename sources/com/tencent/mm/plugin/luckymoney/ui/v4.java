package com.tencent.mm.plugin.luckymoney.ui;

import android.view.MenuItem;

/* loaded from: classes4.dex */
public class v4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyHistoryEnvelopeUI f138910d;

    public v4(LuckyMoneyHistoryEnvelopeUI luckyMoneyHistoryEnvelopeUI) {
        this.f138910d = luckyMoneyHistoryEnvelopeUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f138910d.finish();
        return false;
    }
}
