package com.tencent.mm.plugin.card.ui;

import android.view.MenuItem;

/* loaded from: classes13.dex */
public class q2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ CardInvalidCardUI f89755d;

    public q2(CardInvalidCardUI cardInvalidCardUI) {
        this.f89755d = cardInvalidCardUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = CardInvalidCardUI.f89495x;
        CardInvalidCardUI cardInvalidCardUI = this.f89755d;
        cardInvalidCardUI.getClass();
        um1.r.a(cardInvalidCardUI, new r2(cardInvalidCardUI));
        return true;
    }
}
