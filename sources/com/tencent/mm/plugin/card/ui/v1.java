package com.tencent.mm.plugin.card.ui;

import android.view.MenuItem;
import tw4.t4;

/* loaded from: classes3.dex */
public class v1 implements t4 {

    /* renamed from: d */
    public final /* synthetic */ CardGiftVideoUI f89803d;

    public v1(CardGiftVideoUI cardGiftVideoUI) {
        this.f89803d = cardGiftVideoUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() != 0) {
            return;
        }
        n70.b0 b0Var = (n70.b0) bv4.n0.c(n70.b0.class);
        CardGiftVideoUI cardGiftVideoUI = this.f89803d;
        ((m70.g) b0Var).ga(cardGiftVideoUI.getContext(), cardGiftVideoUI.f89471g, new u1(this));
    }
}
