package com.tencent.mm.plugin.aa.ui;

import android.animation.Animator;

/* loaded from: classes13.dex */
public class f implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ AAImagPreviewUI f68441d;

    public f(AAImagPreviewUI aAImagPreviewUI) {
        this.f68441d = aAImagPreviewUI;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f68441d.f68257o = false;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f68441d.f68259q.setVisibility(0);
    }
}
