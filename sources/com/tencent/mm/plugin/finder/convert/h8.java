package com.tencent.mm.plugin.finder.convert;

import android.animation.Animator;

/* loaded from: classes2.dex */
public final class h8 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f97931d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f97932e;

    public h8(di5.a aVar, di5.a aVar2) {
        this.f97931d = aVar;
        this.f97932e = aVar2;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.f97932e.invoke();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f97931d.invoke();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
