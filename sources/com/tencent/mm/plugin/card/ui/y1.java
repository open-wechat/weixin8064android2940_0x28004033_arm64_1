package com.tencent.mm.plugin.card.ui;

import android.view.ViewTreeObserver;

/* loaded from: classes3.dex */
public class y1 implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d */
    public final /* synthetic */ CardGiftVideoUI f90077d;

    public y1(CardGiftVideoUI cardGiftVideoUI) {
        this.f90077d = cardGiftVideoUI;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        CardGiftVideoUI cardGiftVideoUI = this.f90077d;
        cardGiftVideoUI.f89472h.getViewTreeObserver().removeOnPreDrawListener(this);
        cardGiftVideoUI.f89483v.c(cardGiftVideoUI.f89472h, cardGiftVideoUI.f89473i, null);
        return true;
    }
}
