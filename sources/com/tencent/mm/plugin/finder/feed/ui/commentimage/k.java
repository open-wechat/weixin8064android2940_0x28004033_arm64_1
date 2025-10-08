package com.tencent.mm.plugin.finder.feed.ui.commentimage;

import android.animation.ValueAnimator;
import android.view.View;

/* loaded from: classes2.dex */
public final class k implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f104094d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f104095e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f104096f;

    public k(View view, View view2, float f16) {
        this.f104094d = view;
        this.f104095e = view2;
        this.f104096f = f16;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator anim) {
        kotlin.jvm.internal.o.g(anim, "anim");
        Object animatedValue = anim.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        this.f104094d.setTranslationY(fFloatValue);
        this.f104095e.setTranslationY(fFloatValue - this.f104096f);
    }
}
