package com.tencent.mm.plugin.finder.live.plugin;

import android.animation.ValueAnimator;
import android.widget.ProgressBar;

/* loaded from: classes3.dex */
public final class r0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t0 f108037d;

    public r0(t0 t0Var) {
        this.f108037d = t0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        t0 t0Var = this.f108037d;
        t0Var.f108331s.setMax(100);
        ProgressBar progressBar = t0Var.f108331s;
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        progressBar.setProgress(((Integer) animatedValue).intValue());
    }
}
