package com.tencent.mm.ui.chatting.component;

import android.animation.ValueAnimator;

/* loaded from: classes7.dex */
public final class ij implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TranslateControllerView f187555d;

    public ij(TranslateControllerView translateControllerView) {
        this.f187555d = translateControllerView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        TranslateControllerView.a(this.f187555d, ((Integer) animatedValue).intValue());
    }
}
