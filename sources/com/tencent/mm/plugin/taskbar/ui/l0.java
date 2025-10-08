package com.tencent.mm.plugin.taskbar.ui;

import android.animation.Animator;

/* loaded from: classes3.dex */
public class l0 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f162737d;

    public l0(z zVar) {
        this.f162737d = zVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        z zVar = this.f162737d;
        zVar.B1.animate().setListener(null);
        zVar.B1.setTranslationY(0.0f);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        z zVar = this.f162737d;
        zVar.B1.animate().setListener(null);
        zVar.B1.setTranslationY(0.0f);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
