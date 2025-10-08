package com.tencent.mm.plugin.luckymoney.ui;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public final class n7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewDetailUI f138596d;

    public n7(LuckyMoneyNewDetailUI luckyMoneyNewDetailUI) {
        this.f138596d = luckyMoneyNewDetailUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LuckyMoneyNewDetailUI luckyMoneyNewDetailUI = this.f138596d;
        if (luckyMoneyNewDetailUI.isFinishing() || luckyMoneyNewDetailUI.isDestroyed()) {
            return;
        }
        View view = luckyMoneyNewDetailUI.f137537x;
        TextView textView = view != null ? (TextView) view.findViewById(R.id.izt) : null;
        ViewGroup viewGroup = luckyMoneyNewDetailUI.H;
        if (viewGroup != null && viewGroup.getVisibility() == 8) {
            TextView textView2 = luckyMoneyNewDetailUI.G;
            if (textView2 != null && textView2.getVisibility() == 8) {
                TextView textView3 = luckyMoneyNewDetailUI.F;
                if (textView3 != null && textView3.getVisibility() == 8) {
                    if (textView != null && textView.getVisibility() == 8) {
                        return;
                    }
                }
            }
        }
        View viewFindViewById = luckyMoneyNewDetailUI.findViewById(R.id.iza);
        View view2 = luckyMoneyNewDetailUI.f137537x;
        if (view2 == null || viewFindViewById == null) {
            return;
        }
        if (!luckyMoneyNewDetailUI.I2) {
            luckyMoneyNewDetailUI.I2 = true;
            luckyMoneyNewDetailUI.M2 = view2 != null ? view2.getHeight() : 0;
        }
        int height = viewFindViewById.getHeight();
        Rect rect = new Rect();
        View view3 = luckyMoneyNewDetailUI.f137537x;
        if (view3 != null) {
            view3.getGlobalVisibleRect(rect);
        }
        View view4 = luckyMoneyNewDetailUI.f137537x;
        int top = height - (view4 != null ? view4.getTop() : 0);
        int i16 = luckyMoneyNewDetailUI.M2;
        if (top > i16) {
            View view5 = luckyMoneyNewDetailUI.f137537x;
            if (view5 == null) {
                return;
            }
            view5.setMinimumHeight(top);
            return;
        }
        View view6 = luckyMoneyNewDetailUI.f137537x;
        if (view6 == null) {
            return;
        }
        view6.setMinimumHeight(i16);
    }
}
