package com.tencent.mm.plugin.finder.live.view;

import android.animation.ValueAnimator;

/* loaded from: classes9.dex */
public final class m3 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveCameraOptBeautyPowerfulDetailsViewV2 f110114d;

    /* renamed from: e */
    public final /* synthetic */ boolean f110115e;

    public m3(FinderLiveCameraOptBeautyPowerfulDetailsViewV2 finderLiveCameraOptBeautyPowerfulDetailsViewV2, boolean z16) {
        this.f110114d = finderLiveCameraOptBeautyPowerfulDetailsViewV2;
        this.f110115e = z16;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        FinderLiveCameraOptBeautyPowerfulDetailsViewV2.a(this.f110114d, this.f110115e, ((Float) animatedValue).floatValue());
    }
}
