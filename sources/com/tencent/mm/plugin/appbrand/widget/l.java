package com.tencent.mm.plugin.appbrand.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class l extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f86490d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f86491e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AppBrandPipContainerView f86492f;

    public l(AppBrandPipContainerView appBrandPipContainerView, int i16, int i17) {
        this.f86492f = appBrandPipContainerView;
        this.f86490d = i16;
        this.f86491e = i17;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        AppBrandPipContainerView appBrandPipContainerView = this.f86492f;
        appBrandPipContainerView.s(appBrandPipContainerView.getY(), true);
        appBrandPipContainerView.f85743r = this.f86490d;
        appBrandPipContainerView.f85744s = this.f86491e;
        m2.j("MicroMsg.AppBrand.AppBrandPipContainerView", "startStickyAnimation, mStablePosX: " + appBrandPipContainerView.f85743r + ", mStablePosY: " + appBrandPipContainerView.f85744s, null);
        appBrandPipContainerView.d(appBrandPipContainerView.f85743r, appBrandPipContainerView.f85744s);
    }
}
