package com.tencent.mm.plugin.finder.live.view;

import android.animation.ValueAnimator;

/* loaded from: classes3.dex */
public final class d4 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ int f109860d;

    /* renamed from: e */
    public final /* synthetic */ int f109861e;

    /* renamed from: f */
    public final /* synthetic */ FinderLiveCameraOptBeautyPowerfulSuitView f109862f;

    public d4(int i16, int i17, FinderLiveCameraOptBeautyPowerfulSuitView finderLiveCameraOptBeautyPowerfulSuitView) {
        this.f109860d = i16;
        this.f109861e = i17;
        this.f109862f = finderLiveCameraOptBeautyPowerfulSuitView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        FinderLiveCameraOptBeautyPowerfulSuitView.c(this.f109862f, this.f109860d, this.f109861e, fFloatValue);
    }
}
