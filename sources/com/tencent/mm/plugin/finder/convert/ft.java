package com.tencent.mm.plugin.finder.convert;

import android.animation.ValueAnimator;
import com.tencent.mm.view.RingProgressView;

/* loaded from: classes2.dex */
public final class ft implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ jt f97808d;

    public ft(jt jtVar) {
        this.f97808d = jtVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        jt jtVar = this.f97808d;
        RingProgressView ringProgressView = jtVar.f98144q;
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        ringProgressView.setProgress(((Integer) animatedValue).intValue());
        jtVar.f98144q.invalidate();
    }
}
