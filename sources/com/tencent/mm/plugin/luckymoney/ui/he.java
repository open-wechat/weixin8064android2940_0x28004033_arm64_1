package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;

/* loaded from: classes3.dex */
public final class he implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyNewReceiveUI f138352d;

    public he(LuckyMoneyNewReceiveUI luckyMoneyNewReceiveUI) {
        this.f138352d = luckyMoneyNewReceiveUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LuckyMoneyNewReceiveUI luckyMoneyNewReceiveUI = this.f138352d;
        ImageView imageView = luckyMoneyNewReceiveUI.A;
        ViewGroup.LayoutParams layoutParams = imageView != null ? imageView.getLayoutParams() : null;
        RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
        float width = (luckyMoneyNewReceiveUI.f137631w != null ? r3.getWidth() : 0) * 1.0993f;
        if (layoutParams2 != null) {
            layoutParams2.width = Math.round(width);
        }
        if (layoutParams2 != null) {
            layoutParams2.height = Math.round(width * 1.72f);
        }
        ImageView imageView2 = luckyMoneyNewReceiveUI.A;
        if (imageView2 != null) {
            imageView2.setLayoutParams(layoutParams2);
        }
        View view = luckyMoneyNewReceiveUI.f137631w;
        ViewGroup.LayoutParams layoutParams3 = view != null ? view.getLayoutParams() : null;
        if (layoutParams3 != null) {
            float f16 = 1;
            layoutParams3.width += (int) (is4.a.q(com.tencent.mm.sdk.platformtools.a3.f181960a) * f16);
            layoutParams3.height -= (int) (f16 * is4.a.q(com.tencent.mm.sdk.platformtools.a3.f181960a));
            View view2 = luckyMoneyNewReceiveUI.f137631w;
            if (view2 != null) {
                view2.setLayoutParams(layoutParams3);
            }
        }
        View view3 = luckyMoneyNewReceiveUI.E;
        ViewGroup.LayoutParams layoutParams4 = view3 != null ? view3.getLayoutParams() : null;
        float fRound = Math.round(width * 0.98d);
        if (layoutParams4 != null) {
            layoutParams4.width = Math.round(fRound);
        }
        if (layoutParams4 != null) {
            layoutParams4.height = Math.round(fRound * 1.72f);
        }
        View view4 = luckyMoneyNewReceiveUI.E;
        if (view4 == null) {
            return;
        }
        view4.setLayoutParams(layoutParams4);
    }
}
