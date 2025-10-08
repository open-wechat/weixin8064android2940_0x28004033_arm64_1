package com.tencent.mm.ui;

import android.animation.Animator;
import android.view.View;

/* loaded from: classes3.dex */
public final class n7 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public View f196236d;

    /* renamed from: e, reason: collision with root package name */
    public di5.a f196237e;

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator p06) {
        oh5.f0 f0Var;
        kotlin.jvm.internal.o.g(p06, "p0");
        View view = this.f196236d;
        if (view != null) {
            view.setTranslationX(0.0f);
        }
        di5.a aVar = this.f196237e;
        if (aVar != null) {
            aVar.invoke();
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            kk.c("WeUISlideAnimHelper", "HorizontalAnimationListener onAnimationEnd onAnimationEnd\uff1a" + this.f196237e, new Object[0]);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
    }
}
