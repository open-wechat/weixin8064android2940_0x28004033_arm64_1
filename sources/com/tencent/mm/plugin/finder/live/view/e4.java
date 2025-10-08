package com.tencent.mm.plugin.finder.live.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes3.dex */
public final class e4 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ int f109903d;

    /* renamed from: e */
    public final /* synthetic */ int f109904e;

    /* renamed from: f */
    public final /* synthetic */ FinderLiveCameraOptBeautyPowerfulSuitView f109905f;

    public e4(int i16, int i17, FinderLiveCameraOptBeautyPowerfulSuitView finderLiveCameraOptBeautyPowerfulSuitView) {
        this.f109903d = i16;
        this.f109904e = i17;
        this.f109905f = finderLiveCameraOptBeautyPowerfulSuitView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationEnd(animation);
        FinderLiveCameraOptBeautyPowerfulSuitView.c(this.f109905f, this.f109903d, this.f109904e, 1.0f);
    }
}
