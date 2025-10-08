package com.tencent.mm.plugin.luckymoney.ui;

import android.view.animation.AlphaAnimation;

/* loaded from: classes10.dex */
public class ue implements l {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.luckymoney.model.s5 f138884a;

    /* renamed from: b */
    public final /* synthetic */ LuckyMoneyNewYearReceiveUI f138885b;

    public ue(LuckyMoneyNewYearReceiveUI luckyMoneyNewYearReceiveUI, com.tencent.mm.plugin.luckymoney.model.s5 s5Var) {
        this.f138885b = luckyMoneyNewYearReceiveUI;
        this.f138884a = s5Var;
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.l
    public void a() {
        LuckyMoneyNewYearReceiveUI luckyMoneyNewYearReceiveUI = this.f138885b;
        luckyMoneyNewYearReceiveUI.f137646o.setVisibility(4);
        com.tencent.mm.plugin.luckymoney.model.z4.E(luckyMoneyNewYearReceiveUI.getContext(), luckyMoneyNewYearReceiveUI.f137646o, this.f138884a.f136883h.f137025h);
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(500L);
        alphaAnimation.setAnimationListener(new te(this));
        luckyMoneyNewYearReceiveUI.f137646o.startAnimation(alphaAnimation);
    }
}
