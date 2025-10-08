package com.tencent.mm.plugin.card.ui;

import android.view.MenuItem;

/* loaded from: classes13.dex */
public class h3 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardNewMsgUI f89646d;

    public h3(CardNewMsgUI cardNewMsgUI) {
        this.f89646d = cardNewMsgUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f89646d.finish();
        return true;
    }
}
