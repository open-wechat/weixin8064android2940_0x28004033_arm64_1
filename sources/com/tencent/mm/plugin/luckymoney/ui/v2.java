package com.tencent.mm.plugin.luckymoney.ui;

import android.view.ViewGroup;
import android.widget.LinearLayout;

/* loaded from: classes3.dex */
public class v2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyDetailUI f138903d;

    public v2(LuckyMoneyDetailUI luckyMoneyDetailUI) {
        this.f138903d = luckyMoneyDetailUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        LuckyMoneyDetailUI luckyMoneyDetailUI = this.f138903d;
        int iH = com.tencent.mm.ui.nk.h(luckyMoneyDetailUI.getContext()) + ((com.tencent.mm.ui.nk.a(luckyMoneyDetailUI.getContext()) - luckyMoneyDetailUI.Y.getHeight()) / 2);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) luckyMoneyDetailUI.Y.getLayoutParams();
        marginLayoutParams.topMargin = iH;
        luckyMoneyDetailUI.Y.setLayoutParams(marginLayoutParams);
        if (luckyMoneyDetailUI.Y.getHeight() != 0) {
            LinearLayout linearLayout = luckyMoneyDetailUI.Y;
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
        LinearLayout linearLayout2 = luckyMoneyDetailUI.Y;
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
