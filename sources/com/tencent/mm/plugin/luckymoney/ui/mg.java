package com.tencent.mm.plugin.luckymoney.ui;

import android.view.animation.AlphaAnimation;

/* loaded from: classes10.dex */
public class mg implements l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewYearSendUI f138576a;

    public mg(LuckyMoneyNewYearSendUI luckyMoneyNewYearSendUI) {
        this.f138576a = luckyMoneyNewYearSendUI;
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.l
    public void a() {
        LuckyMoneyNewYearSendUI luckyMoneyNewYearSendUI = this.f138576a;
        if (luckyMoneyNewYearSendUI.K) {
            luckyMoneyNewYearSendUI.B.setVisibility(4);
            com.tencent.mm.plugin.luckymoney.model.z4.E(luckyMoneyNewYearSendUI.getContext(), luckyMoneyNewYearSendUI.B, luckyMoneyNewYearSendUI.I);
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(500L);
            alphaAnimation.setAnimationListener(new lg(this));
            luckyMoneyNewYearSendUI.B.startAnimation(alphaAnimation);
            luckyMoneyNewYearSendUI.K = false;
        } else {
            com.tencent.mm.plugin.luckymoney.model.z4.E(luckyMoneyNewYearSendUI.getContext(), luckyMoneyNewYearSendUI.B, luckyMoneyNewYearSendUI.I);
            luckyMoneyNewYearSendUI.B.invalidate();
        }
        luckyMoneyNewYearSendUI.T6(true);
        luckyMoneyNewYearSendUI.A.setFocusable(true);
        luckyMoneyNewYearSendUI.A.setContentDescription("" + (luckyMoneyNewYearSendUI.f137693J / 100.0d));
    }
}
