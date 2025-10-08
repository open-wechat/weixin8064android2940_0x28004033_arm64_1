package com.tencent.mm.plugin.appbrand.widget.halfscreen;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class s extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ AnimatorListenerAdapter f85962d;

    /* renamed from: e */
    public final /* synthetic */ j0 f85963e;

    public s(AnimatorListenerAdapter animatorListenerAdapter, j0 j0Var) {
        this.f85962d = animatorListenerAdapter;
        this.f85963e = j0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationCancel(animation);
        AnimatorListenerAdapter animatorListenerAdapter = this.f85962d;
        if (animatorListenerAdapter != null) {
            animatorListenerAdapter.onAnimationCancel(animation);
        }
        j0 j0Var = this.f85963e;
        j0Var.getClass();
        Iterator it = j0Var.f85934j.iterator();
        while (it.hasNext()) {
            ((di5.a) it.next()).invoke();
        }
        j0Var.f85934j.clear();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationEnd(animation);
        AnimatorListenerAdapter animatorListenerAdapter = this.f85962d;
        if (animatorListenerAdapter != null) {
            animatorListenerAdapter.onAnimationEnd(animation);
        }
        j0 j0Var = this.f85963e;
        j0Var.getClass();
        Iterator it = j0Var.f85934j.iterator();
        while (it.hasNext()) {
            ((di5.a) it.next()).invoke();
        }
        j0Var.f85934j.clear();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public void onAnimationPause(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationPause(animation);
        AnimatorListenerAdapter animatorListenerAdapter = this.f85962d;
        if (animatorListenerAdapter != null) {
            animatorListenerAdapter.onAnimationPause(animation);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationRepeat(animation);
        AnimatorListenerAdapter animatorListenerAdapter = this.f85962d;
        if (animatorListenerAdapter != null) {
            animatorListenerAdapter.onAnimationRepeat(animation);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public void onAnimationResume(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationResume(animation);
        AnimatorListenerAdapter animatorListenerAdapter = this.f85962d;
        if (animatorListenerAdapter != null) {
            animatorListenerAdapter.onAnimationResume(animation);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationStart(animation);
        AnimatorListenerAdapter animatorListenerAdapter = this.f85962d;
        if (animatorListenerAdapter != null) {
            animatorListenerAdapter.onAnimationStart(animation);
        }
        this.f85963e.getClass();
    }
}
