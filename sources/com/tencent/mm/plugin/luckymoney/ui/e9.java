package com.tencent.mm.plugin.luckymoney.ui;

import android.content.res.Resources;
import android.view.ViewGroup;
import android.widget.LinearLayout;

/* loaded from: classes3.dex */
public final class e9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewDetailUI f138210d;

    public e9(LuckyMoneyNewDetailUI luckyMoneyNewDetailUI) {
        this.f138210d = luckyMoneyNewDetailUI;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        LuckyMoneyNewDetailUI luckyMoneyNewDetailUI = this.f138210d;
        int iH = com.tencent.mm.ui.nk.h(luckyMoneyNewDetailUI.getContext());
        int iA = com.tencent.mm.ui.nk.a(luckyMoneyNewDetailUI.getContext());
        LinearLayout linearLayout = luckyMoneyNewDetailUI.f137538x0;
        int height = iH + ((iA - (linearLayout != null ? linearLayout.getHeight() : 0)) / 2);
        LinearLayout linearLayout2 = luckyMoneyNewDetailUI.f137538x0;
        ViewGroup.LayoutParams layoutParams = linearLayout2 != null ? linearLayout2.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = height;
        }
        LinearLayout linearLayout3 = luckyMoneyNewDetailUI.f137538x0;
        if (linearLayout3 != null) {
            linearLayout3.setLayoutParams(marginLayoutParams);
        }
        LinearLayout linearLayout4 = luckyMoneyNewDetailUI.f137538x0;
        if (linearLayout4 != null && linearLayout4.getHeight() == 0) {
            LinearLayout linearLayout5 = luckyMoneyNewDetailUI.f137538x0;
            float fB = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 14);
            if (linearLayout5 != null) {
                linearLayout5.setOutlineProvider(new t55.a(true, true, fB));
            }
            if (linearLayout5 == null) {
                return;
            }
            linearLayout5.setClipToOutline(true);
            return;
        }
        LinearLayout linearLayout6 = luckyMoneyNewDetailUI.f137538x0;
        float height2 = (linearLayout6 != null ? linearLayout6.getHeight() : 0) / 2;
        if (linearLayout6 != null) {
            linearLayout6.setOutlineProvider(new t55.a(true, true, height2));
        }
        if (linearLayout6 == null) {
            return;
        }
        linearLayout6.setClipToOutline(true);
    }
}
