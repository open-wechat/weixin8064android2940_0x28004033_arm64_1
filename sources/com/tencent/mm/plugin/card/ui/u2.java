package com.tencent.mm.plugin.card.ui;

import android.view.MenuItem;

/* loaded from: classes4.dex */
public class u2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ CardListSelectedUI f89800d;

    public u2(CardListSelectedUI cardListSelectedUI) {
        this.f89800d = cardListSelectedUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        CardListSelectedUI cardListSelectedUI = this.f89800d;
        cardListSelectedUI.setResult(0);
        int i16 = CardListSelectedUI.L;
        cardListSelectedUI.M6(0, "");
        cardListSelectedUI.finish();
        return true;
    }
}
