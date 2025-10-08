package com.tencent.mm.ui.chatting.view;

import android.animation.ValueAnimator;
import android.view.ViewGroup;

/* loaded from: classes6.dex */
public final class v implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f190399d;

    public v(h0 h0Var) {
        this.f190399d = h0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        h0 h0Var = this.f190399d;
        ViewGroup viewGroup = h0Var.f190355i;
        ViewGroup.LayoutParams layoutParams = viewGroup != null ? viewGroup.getLayoutParams() : null;
        if (layoutParams != null) {
            layoutParams.height = iIntValue;
        }
        ViewGroup viewGroup2 = h0Var.f190355i;
        if (viewGroup2 != null) {
            viewGroup2.requestLayout();
        }
    }
}
