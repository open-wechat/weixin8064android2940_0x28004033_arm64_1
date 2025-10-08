package com.tencent.mm.plugin.finder.view;

import android.animation.Animator;

/* loaded from: classes3.dex */
public final class z6 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f125416d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f125417e;

    public z6(di5.a aVar, di5.a aVar2) {
        this.f125416d = aVar;
        this.f125417e = aVar2;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.f125417e.invoke();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f125416d.invoke();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
