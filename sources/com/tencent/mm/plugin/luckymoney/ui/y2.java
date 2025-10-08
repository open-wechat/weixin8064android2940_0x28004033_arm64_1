package com.tencent.mm.plugin.luckymoney.ui;

import android.view.ViewGroup;
import android.widget.LinearLayout;

/* loaded from: classes3.dex */
public class y2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyDetailUI f139047d;

    public y2(LuckyMoneyDetailUI luckyMoneyDetailUI) {
        this.f139047d = luckyMoneyDetailUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        LuckyMoneyDetailUI luckyMoneyDetailUI = this.f139047d;
        int iH = com.tencent.mm.ui.nk.h(luckyMoneyDetailUI.getContext()) + ((com.tencent.mm.ui.nk.a(luckyMoneyDetailUI.getContext()) - luckyMoneyDetailUI.f137414x0.getHeight()) / 2);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) luckyMoneyDetailUI.f137414x0.getLayoutParams();
        marginLayoutParams.topMargin = iH;
        luckyMoneyDetailUI.f137414x0.setLayoutParams(marginLayoutParams);
        if (luckyMoneyDetailUI.f137414x0.getHeight() != 0) {
            LinearLayout linearLayout = luckyMoneyDetailUI.f137414x0;
            float height = linearLayout.getHeight() / 2;
            if (linearLayout != null) {
                linearLayout.setOutlineProvider(new t55.a(true, true, height));
            }
            if (linearLayout == null) {
                return;
            }
            linearLayout.setClipToOutline(true);
            return;
        }
        LinearLayout linearLayout2 = luckyMoneyDetailUI.f137414x0;
        float fB = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 14);
        if (linearLayout2 != null) {
            linearLayout2.setOutlineProvider(new t55.a(true, true, fB));
        }
        if (linearLayout2 == null) {
            return;
        }
        linearLayout2.setClipToOutline(true);
    }
}
