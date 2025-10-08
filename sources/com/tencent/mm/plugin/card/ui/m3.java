package com.tencent.mm.plugin.card.ui;

import android.view.MenuItem;

/* loaded from: classes13.dex */
public class m3 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardNewMsgUI f89700d;

    public m3(CardNewMsgUI cardNewMsgUI) {
        this.f89700d = cardNewMsgUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11582, "CardMsgClearMenu", 2, 0, "", "", "");
        int i16 = CardNewMsgUI.f89516o;
        CardNewMsgUI cardNewMsgUI = this.f89700d;
        cardNewMsgUI.getClass();
        um1.r.a(cardNewMsgUI, new o3(cardNewMsgUI));
        return true;
    }
}
