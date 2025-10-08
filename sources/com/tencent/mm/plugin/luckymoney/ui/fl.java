package com.tencent.mm.plugin.luckymoney.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class fl implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyPickEnvelopeUI f138281d;

    public fl(LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI) {
        this.f138281d = luckyMoneyPickEnvelopeUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        LuckyMoneyPickEnvelopeUI.K6(this.f138281d);
        return false;
    }
}
