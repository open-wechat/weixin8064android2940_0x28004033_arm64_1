package com.tencent.mm.plugin.appbrand.ui;

import android.view.animation.Animation;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;

/* loaded from: classes8.dex */
public class s8 implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Animation.AnimationListener f84983a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntime f84984b;

    public s8(Animation.AnimationListener animationListener, AppBrandRuntime appBrandRuntime) {
        this.f84983a = animationListener;
        this.f84984b = appBrandRuntime;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        Animation.AnimationListener animationListener = this.f84983a;
        if (animationListener != null) {
            animationListener.onAnimationEnd(animation);
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
        Animation.AnimationListener animationListener = this.f84983a;
        if (animationListener != null) {
            animationListener.onAnimationRepeat(animation);
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        Animation.AnimationListener animationListener = this.f84983a;
        if (animationListener != null) {
            animationListener.onAnimationStart(animation);
        }
        this.f84984b.f70478r.setWillNotDraw(false);
    }
}
