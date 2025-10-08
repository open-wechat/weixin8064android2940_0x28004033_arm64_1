package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.animation.ValueAnimator;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public class r3 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ float f168332d;

    /* renamed from: e */
    public final /* synthetic */ float f168333e;

    /* renamed from: f */
    public final /* synthetic */ WalletLqtPlanAddUI f168334f;

    public r3(WalletLqtPlanAddUI walletLqtPlanAddUI, float f16, float f17) {
        this.f168334f = walletLqtPlanAddUI;
        this.f168332d = f16;
        this.f168333e = f17;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fAbs = (int) Math.abs(((Float) valueAnimator.getAnimatedValue()).floatValue());
        float f16 = this.f168332d;
        WalletLqtPlanAddUI walletLqtPlanAddUI = this.f168334f;
        if (fAbs >= f16) {
            float f17 = this.f168333e;
            if (fAbs <= f17) {
                if (!walletLqtPlanAddUI.E) {
                    walletLqtPlanAddUI.setTitleAlpha(0.0f);
                    walletLqtPlanAddUI.setMMTitle(x8.K0(walletLqtPlanAddUI.F) ? walletLqtPlanAddUI.getString(R.string.kqr) : walletLqtPlanAddUI.F);
                }
                walletLqtPlanAddUI.E = true;
                walletLqtPlanAddUI.setTitleAlpha((fAbs - f16) / (f17 - f16));
                return;
            }
        }
        if (walletLqtPlanAddUI.E) {
            walletLqtPlanAddUI.setActionbarColor(walletLqtPlanAddUI.getResources().getColor(R.color.aaw));
        }
        walletLqtPlanAddUI.E = false;
    }
}
