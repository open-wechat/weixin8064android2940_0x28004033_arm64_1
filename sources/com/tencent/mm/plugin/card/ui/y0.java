package com.tencent.mm.plugin.card.ui;

import android.view.ViewTreeObserver;

/* loaded from: classes3.dex */
public class y0 implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d */
    public final /* synthetic */ CardGiftImageUI f90076d;

    public y0(CardGiftImageUI cardGiftImageUI) {
        this.f90076d = cardGiftImageUI;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        CardGiftImageUI cardGiftImageUI = this.f90076d;
        cardGiftImageUI.f89433h.getViewTreeObserver().removeOnPreDrawListener(this);
        cardGiftImageUI.f89440r.c(cardGiftImageUI.f89433h, cardGiftImageUI.f89432g, null);
        return true;
    }
}
