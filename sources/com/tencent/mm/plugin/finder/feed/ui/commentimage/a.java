package com.tencent.mm.plugin.finder.feed.ui.commentimage;

import android.animation.Animator;
import android.animation.ValueAnimator;

/* loaded from: classes2.dex */
public final class a implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ValueAnimator f104044d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ValueAnimator f104045e;

    public a(ValueAnimator valueAnimator, ValueAnimator valueAnimator2) {
        this.f104044d = valueAnimator;
        this.f104045e = valueAnimator2;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.f104045e.removeAllUpdateListeners();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f104044d.removeAllUpdateListeners();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
