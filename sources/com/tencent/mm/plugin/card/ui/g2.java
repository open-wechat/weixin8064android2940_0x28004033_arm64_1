package com.tencent.mm.plugin.card.ui;

import android.view.MenuItem;

/* loaded from: classes13.dex */
public class g2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardHomePageUI f89632d;

    public g2(CardHomePageUI cardHomePageUI) {
        this.f89632d = cardHomePageUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        um1.d.b(this.f89632d, true);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11582, "CardListMsgMenu", 2, 0, "", "");
        return true;
    }
}
