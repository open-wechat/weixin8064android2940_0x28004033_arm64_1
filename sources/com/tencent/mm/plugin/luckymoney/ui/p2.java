package com.tencent.mm.plugin.luckymoney.ui;

import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class p2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyDetailUI f138656d;

    public p2(LuckyMoneyDetailUI luckyMoneyDetailUI) {
        this.f138656d = luckyMoneyDetailUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        LuckyMoneyDetailUI luckyMoneyDetailUI = this.f138656d;
        if (luckyMoneyDetailUI.isFinishing() || luckyMoneyDetailUI.isDestroyed()) {
            return;
        }
        TextView textView = (TextView) luckyMoneyDetailUI.f137413x.findViewById(R.id.izt);
        if (luckyMoneyDetailUI.H.getVisibility() == 8 && luckyMoneyDetailUI.G.getVisibility() == 8 && luckyMoneyDetailUI.F.getVisibility() == 8 && textView.getVisibility() == 8) {
            return;
        }
        View viewFindViewById = luckyMoneyDetailUI.findViewById(R.id.iza);
        View view = luckyMoneyDetailUI.f137413x;
        if (view == null || viewFindViewById == null) {
            return;
        }
        if (!luckyMoneyDetailUI.I2) {
            luckyMoneyDetailUI.I2 = true;
            luckyMoneyDetailUI.M2 = view.getHeight();
        }
        int height = viewFindViewById.getHeight();
        luckyMoneyDetailUI.f137413x.getGlobalVisibleRect(new Rect());
        int top = height - luckyMoneyDetailUI.f137413x.getTop();
        int i16 = luckyMoneyDetailUI.M2;
        if (top > i16) {
            luckyMoneyDetailUI.f137413x.setMinimumHeight(top);
        } else {
            luckyMoneyDetailUI.f137413x.setMinimumHeight(i16);
        }
    }
}
