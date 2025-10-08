package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.animation.ValueAnimator;

/* loaded from: classes6.dex */
public class t3 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ float f168357d;

    /* renamed from: e */
    public final /* synthetic */ float f168358e;

    /* renamed from: f */
    public final /* synthetic */ WalletLqtPlanAddUI f168359f;

    public t3(WalletLqtPlanAddUI walletLqtPlanAddUI, float f16, float f17) {
        this.f168359f = walletLqtPlanAddUI;
        this.f168357d = f16;
        this.f168358e = f17;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fAbs = (int) Math.abs(((Float) valueAnimator.getAnimatedValue()).floatValue());
        float f16 = this.f168357d;
        WalletLqtPlanAddUI walletLqtPlanAddUI = this.f168359f;
        if (fAbs >= f16) {
            float f17 = this.f168358e;
            if (fAbs <= f17) {
                walletLqtPlanAddUI.E = true;
                walletLqtPlanAddUI.setTitleAlpha((fAbs - f16) / (f17 - f16));
                return;
            }
        }
        if (walletLqtPlanAddUI.E) {
            walletLqtPlanAddUI.setTitleAlpha(0.0f);
            walletLqtPlanAddUI.setMMTitle("");
        }
        walletLqtPlanAddUI.E = false;
    }
}
