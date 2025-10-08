package com.tencent.mm.plugin.finder.live.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes3.dex */
public final class c4 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveCameraOptBeautyPowerfulSuitView f109819d;

    /* renamed from: e */
    public final /* synthetic */ int f109820e;

    /* renamed from: f */
    public final /* synthetic */ int f109821f;

    /* renamed from: g */
    public final /* synthetic */ int f109822g;

    public c4(FinderLiveCameraOptBeautyPowerfulSuitView finderLiveCameraOptBeautyPowerfulSuitView, int i16, int i17, int i18) {
        this.f109819d = finderLiveCameraOptBeautyPowerfulSuitView;
        this.f109820e = i16;
        this.f109821f = i17;
        this.f109822g = i18;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationEnd(animation);
        FinderLiveCameraOptBeautyPowerfulSuitView.a(this.f109819d, this.f109820e, this.f109821f, this.f109822g, 1.0f);
    }
}
