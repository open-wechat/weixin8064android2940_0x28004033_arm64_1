package com.tencent.mm.plugin.appbrand.widget;

import android.animation.ValueAnimator;

/* loaded from: classes8.dex */
public class k implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f86483d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f86484e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f86485f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f86486g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ AppBrandPipContainerView f86487h;

    public k(AppBrandPipContainerView appBrandPipContainerView, int i16, int i17, int i18, int i19) {
        this.f86487h = appBrandPipContainerView;
        this.f86483d = i16;
        this.f86484e = i17;
        this.f86485f = i18;
        this.f86486g = i19;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        int i16 = this.f86483d;
        int i17 = i16 + ((int) (((this.f86484e * 1.0f) - i16) * fFloatValue));
        int i18 = this.f86485f;
        int i19 = i18 + ((int) (((this.f86486g * 1.0f) - i18) * fFloatValue));
        float f16 = i17;
        float f17 = i19;
        int i26 = AppBrandPipContainerView.K;
        AppBrandPipContainerView appBrandPipContainerView = this.f86487h;
        float x16 = appBrandPipContainerView.getX();
        float x17 = appBrandPipContainerView.getX();
        if (x16 == f16 && x17 == f17) {
            return;
        }
        appBrandPipContainerView.setX(f16);
        appBrandPipContainerView.setY(f17);
    }
}
