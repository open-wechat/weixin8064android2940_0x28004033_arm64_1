package com.tencent.mm.plugin.finder.live.view;

import android.animation.ValueAnimator;

/* loaded from: classes3.dex */
public final class b4 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveCameraOptBeautyPowerfulSuitView f109798d;

    /* renamed from: e */
    public final /* synthetic */ int f109799e;

    /* renamed from: f */
    public final /* synthetic */ int f109800f;

    /* renamed from: g */
    public final /* synthetic */ int f109801g;

    public b4(FinderLiveCameraOptBeautyPowerfulSuitView finderLiveCameraOptBeautyPowerfulSuitView, int i16, int i17, int i18) {
        this.f109798d = finderLiveCameraOptBeautyPowerfulSuitView;
        this.f109799e = i16;
        this.f109800f = i17;
        this.f109801g = i18;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        FinderLiveCameraOptBeautyPowerfulSuitView.a(this.f109798d, this.f109799e, this.f109800f, this.f109801g, ((Float) animatedValue).floatValue());
    }
}
