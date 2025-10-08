package com.tencent.mm.plugin.appbrand.widget.recent;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewPropertyAnimator;

/* loaded from: classes7.dex */
public class s0 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f86771d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppBrandTaskContainer f86772e;

    public s0(AppBrandTaskContainer appBrandTaskContainer, ViewPropertyAnimator viewPropertyAnimator) {
        this.f86772e = appBrandTaskContainer;
        this.f86771d = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        AppBrandTaskContainer appBrandTaskContainer = this.f86772e;
        appBrandTaskContainer.setScaleX(1.0f);
        appBrandTaskContainer.setScaleY(1.0f);
        appBrandTaskContainer.setAlpha(1.0f);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f86771d.setListener(null);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
