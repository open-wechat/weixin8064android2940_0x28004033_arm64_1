package com.tencent.mm.plugin.luckymoney.ui;

import android.view.ViewGroup;

/* loaded from: classes3.dex */
public class r2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyDetailUI f138738d;

    public r2(LuckyMoneyDetailUI luckyMoneyDetailUI) {
        this.f138738d = luckyMoneyDetailUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        LuckyMoneyDetailUI luckyMoneyDetailUI = this.f138738d;
        int iH = com.tencent.mm.ui.nk.h(luckyMoneyDetailUI.getContext());
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) luckyMoneyDetailUI.f137394q2.getLayoutParams();
        marginLayoutParams.topMargin = iH;
        luckyMoneyDetailUI.f137394q2.setLayoutParams(marginLayoutParams);
    }
}
