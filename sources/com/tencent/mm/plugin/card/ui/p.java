package com.tencent.mm.plugin.card.ui;

import android.view.MenuItem;

/* loaded from: classes13.dex */
public class p implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardDetailUI f89724d;

    public p(CardDetailUI cardDetailUI) {
        this.f89724d = cardDetailUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = CardDetailUI.T;
        this.f89724d.x();
        return true;
    }
}
