package com.tencent.mm.plugin.finder.view;

import android.animation.Animator;
import android.view.View;

/* loaded from: classes3.dex */
public final class li implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public View f124580d;

    /* renamed from: e, reason: collision with root package name */
    public di5.a f124581e;

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator p06) {
        oh5.f0 f0Var;
        kotlin.jvm.internal.o.g(p06, "p0");
        View view = this.f124580d;
        if (view != null) {
            view.setTranslationX(0.0f);
        }
        di5.a aVar = this.f124581e;
        if (aVar != null) {
            aVar.invoke();
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveSlideAnimHelper", "HorizontalAnimationListener onAnimationEnd onAnimationEnd\uff1a" + this.f124581e, null);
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
