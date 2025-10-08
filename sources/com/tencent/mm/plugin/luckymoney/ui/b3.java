package com.tencent.mm.plugin.luckymoney.ui;

import android.view.ViewGroup;

/* loaded from: classes3.dex */
public class b3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyDetailUI f138097d;

    public b3(LuckyMoneyDetailUI luckyMoneyDetailUI) {
        this.f138097d = luckyMoneyDetailUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        LuckyMoneyDetailUI luckyMoneyDetailUI = this.f138097d;
        int iH = com.tencent.mm.ui.nk.h(luckyMoneyDetailUI.getContext());
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) luckyMoneyDetailUI.f137391p2.getLayoutParams();
        marginLayoutParams.topMargin = iH;
        luckyMoneyDetailUI.f137391p2.setLayoutParams(marginLayoutParams);
    }
}
