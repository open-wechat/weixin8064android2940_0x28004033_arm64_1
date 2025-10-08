package com.tencent.mm.ui.chatting;

import android.animation.ValueAnimator;

/* loaded from: classes7.dex */
public final class da implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ia f188466d;

    public da(ia iaVar) {
        this.f188466d = iaVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ia iaVar = this.f188466d;
        int i16 = iaVar.f189617f;
        ((y9) iaVar.f189616e).b((int) (i16 * fFloatValue), i16);
    }
}
