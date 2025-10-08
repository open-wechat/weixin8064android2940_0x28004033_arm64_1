package com.tencent.mm.plugin.luckymoney.ui;

import android.view.animation.AlphaAnimation;

/* loaded from: classes10.dex */
public class nf implements l {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.luckymoney.model.s5 f138606a;

    /* renamed from: b */
    public final /* synthetic */ LuckyMoneyNewYearReceiveUIV2 f138607b;

    public nf(LuckyMoneyNewYearReceiveUIV2 luckyMoneyNewYearReceiveUIV2, com.tencent.mm.plugin.luckymoney.model.s5 s5Var) {
        this.f138607b = luckyMoneyNewYearReceiveUIV2;
        this.f138606a = s5Var;
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.l
    public void a() {
        LuckyMoneyNewYearReceiveUIV2 luckyMoneyNewYearReceiveUIV2 = this.f138607b;
        com.tencent.mm.plugin.luckymoney.model.z4.E(luckyMoneyNewYearReceiveUIV2.getContext(), luckyMoneyNewYearReceiveUIV2.f137665p, this.f138606a.f136883h.f137025h);
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(500L);
        alphaAnimation.setAnimationListener(new mf(this));
        if (luckyMoneyNewYearReceiveUIV2.f137665p.getVisibility() == 0) {
            luckyMoneyNewYearReceiveUIV2.f137665p.startAnimation(alphaAnimation);
        }
        luckyMoneyNewYearReceiveUIV2.X6(true);
    }
}
