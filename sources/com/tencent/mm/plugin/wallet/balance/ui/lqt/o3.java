package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.animation.Animator;

/* loaded from: classes10.dex */
public class o3 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Boolean f168285d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletLqtPlanAddUI f168286e;

    public o3(WalletLqtPlanAddUI walletLqtPlanAddUI, Boolean bool) {
        this.f168286e = walletLqtPlanAddUI;
        this.f168285d = bool;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        if (this.f168285d.booleanValue()) {
            return;
        }
        this.f168286e.U.setVisibility(8);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
