package com.tencent.mm.ui.tools;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.res.Resources;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public abstract class f4 {
    public static final void a(View view, long j16, float f16, float f17, e4 e4Var) {
        if (view == null || eo.h.a(14)) {
            return;
        }
        Animator animator = (Animator) view.getTag(R.id.lcg);
        if (animator != null) {
            animator.cancel();
        }
        com.tencent.mm.sdk.platformtools.m2.j("Changelcai", "[animTran] target %s, duration:%s x:%s", view, Long.valueOf(j16), Float.valueOf(f16));
        view.animate().cancel();
        view.animate().setListener(null);
        Interpolator interpolatorLoadInterpolator = AnimationUtils.loadInterpolator(view.getContext(), R.anim.f34669cg);
        if (e4Var == null) {
            view.animate().setDuration(j16).translationX(f16).translationY(f17).setInterpolator(interpolatorLoadInterpolator);
        } else {
            view.animate().setDuration(j16).translationX(f16).translationY(f17).setInterpolator(interpolatorLoadInterpolator).setListener(new d4(e4Var));
        }
    }

    public static void b(View view, Animator.AnimatorListener animatorListener) throws Resources.NotFoundException {
        if (view == null || eo.h.a(11)) {
            return;
        }
        Animator animator = (Animator) view.getTag(R.id.lcg);
        if (animator != null) {
            animator.cancel();
        }
        Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(view.getContext(), R.animator.f34807e);
        animatorLoadAnimator.setTarget(view);
        if (animatorListener != null) {
            animatorLoadAnimator.addListener(animatorListener);
        }
        animatorLoadAnimator.start();
        view.setTag(R.id.lcg, animatorLoadAnimator);
    }

    public static final void c(View view, float f16, float f17) {
        if (view == null || eo.h.a(14)) {
            return;
        }
        Animator animator = (Animator) view.getTag(R.id.lcg);
        if (animator != null) {
            animator.cancel();
        }
        view.animate().cancel();
        view.setTranslationX(f16);
        view.setTranslationY(f17);
    }
}
