package com.tencent.mm.plugin.luckymoney.ui;

import android.view.ViewGroup;
import android.widget.ImageView;

/* loaded from: classes3.dex */
public final class c8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewDetailUI f138131d;

    public c8(LuckyMoneyNewDetailUI luckyMoneyNewDetailUI) {
        this.f138131d = luckyMoneyNewDetailUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LuckyMoneyNewDetailUI luckyMoneyNewDetailUI = this.f138131d;
        int iH = com.tencent.mm.ui.nk.h(luckyMoneyNewDetailUI.getContext());
        ImageView imageView = luckyMoneyNewDetailUI.f137515p2;
        ViewGroup.LayoutParams layoutParams = imageView != null ? imageView.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = iH;
        }
        ImageView imageView2 = luckyMoneyNewDetailUI.f137515p2;
        if (imageView2 == null) {
            return;
        }
        imageView2.setLayoutParams(marginLayoutParams);
    }
}
