package com.tencent.mm.ui.chatting;

import android.animation.ValueAnimator;

/* loaded from: classes7.dex */
public final class w9 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ia f193273d;

    public w9(ia iaVar) {
        this.f193273d = iaVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        int iFloatValue = (int) ((Float) animatedValue).floatValue();
        ia iaVar = this.f193273d;
        ((y9) iaVar.f189616e).b(iFloatValue, iaVar.f189617f);
    }
}
