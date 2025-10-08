package com.tencent.mm.plugin.finder.convert;

import android.animation.Animator;

/* loaded from: classes2.dex */
public final class cd implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f97513d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f97514e;

    public cd(di5.a aVar, di5.a aVar2) {
        this.f97513d = aVar;
        this.f97514e = aVar2;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.f97514e.invoke();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f97513d.invoke();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
