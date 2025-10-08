package com.tencent.mm.plugin.finder.feed.ui.commentimage;

import android.animation.ValueAnimator;
import android.view.View;

/* loaded from: classes2.dex */
public final class c implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f104071d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f104072e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f104073f;

    public c(View view, View view2, float f16) {
        this.f104071d = view;
        this.f104072e = view2;
        this.f104073f = f16;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator anim) {
        kotlin.jvm.internal.o.g(anim, "anim");
        Object animatedValue = anim.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        this.f104071d.setTranslationY(fFloatValue);
        this.f104072e.setTranslationY(fFloatValue - this.f104073f);
    }
}
