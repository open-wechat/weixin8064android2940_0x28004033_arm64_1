package com.tencent.mm.mj_publisher.finder.movie_composing.panel.base;

import android.animation.ValueAnimator;

/* loaded from: classes2.dex */
public final class x implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f65177d;

    public x(di5.l lVar) {
        this.f65177d = lVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Float f16 = animatedValue instanceof Float ? (Float) animatedValue : null;
        if (f16 != null) {
            float fFloatValue = f16.floatValue();
            di5.l lVar = this.f65177d;
            if (lVar != null) {
                lVar.invoke(Float.valueOf(fFloatValue));
            }
        }
    }
}
