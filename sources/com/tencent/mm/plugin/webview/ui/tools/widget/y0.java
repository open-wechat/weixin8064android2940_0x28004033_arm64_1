package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.animation.ValueAnimator;

/* loaded from: classes6.dex */
public final class y0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f177435d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f177436e;

    public y0(a1 a1Var, boolean z16) {
        this.f177435d = a1Var;
        this.f177436e = z16;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        if (!this.f177436e) {
            fFloatValue = 1.0f - fFloatValue;
        }
        this.f177435d.b(fFloatValue);
    }
}
