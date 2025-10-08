package com.tencent.mm.plugin.finder.live.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes9.dex */
public final class n3 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ float f110144d;

    /* renamed from: e */
    public final /* synthetic */ FinderLiveCameraOptBeautyPowerfulDetailsViewV2 f110145e;

    /* renamed from: f */
    public final /* synthetic */ boolean f110146f;

    /* renamed from: g */
    public final /* synthetic */ float f110147g;

    public n3(float f16, FinderLiveCameraOptBeautyPowerfulDetailsViewV2 finderLiveCameraOptBeautyPowerfulDetailsViewV2, boolean z16, float f17) {
        this.f110144d = f16;
        this.f110145e = finderLiveCameraOptBeautyPowerfulDetailsViewV2;
        this.f110146f = z16;
        this.f110147g = f17;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationEnd(animation);
        float f16 = this.f110147g;
        FinderLiveCameraOptBeautyPowerfulDetailsViewV2 finderLiveCameraOptBeautyPowerfulDetailsViewV2 = this.f110145e;
        boolean z16 = this.f110146f;
        FinderLiveCameraOptBeautyPowerfulDetailsViewV2.a(finderLiveCameraOptBeautyPowerfulDetailsViewV2, z16, f16);
        finderLiveCameraOptBeautyPowerfulDetailsViewV2.setVisibility(z16 ? 8 : 0);
        finderLiveCameraOptBeautyPowerfulDetailsViewV2.g();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationStart(animation);
        boolean z16 = this.f110146f;
        float f16 = this.f110144d;
        FinderLiveCameraOptBeautyPowerfulDetailsViewV2 finderLiveCameraOptBeautyPowerfulDetailsViewV2 = this.f110145e;
        FinderLiveCameraOptBeautyPowerfulDetailsViewV2.a(finderLiveCameraOptBeautyPowerfulDetailsViewV2, z16, f16);
        finderLiveCameraOptBeautyPowerfulDetailsViewV2.setVisibility(0);
    }
}
