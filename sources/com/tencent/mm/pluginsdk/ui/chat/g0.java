package com.tencent.mm.pluginsdk.ui.chat;

import android.animation.Animator;

/* loaded from: classes7.dex */
public class g0 implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ h0 f180014d;

    public g0(h0 h0Var) {
        this.f180014d = h0Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.f180014d.f180027d.V3.setVisibility(4);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f180014d.f180027d.V3.setVisibility(4);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
