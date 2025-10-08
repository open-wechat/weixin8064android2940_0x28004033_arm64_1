package com.tencent.mm.plugin.flash.action;

import android.view.animation.Animation;

/* loaded from: classes13.dex */
public class u implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FaceFlashActionPreviewLayout f128986a;

    public u(FaceFlashActionPreviewLayout faceFlashActionPreviewLayout) {
        this.f128986a = faceFlashActionPreviewLayout;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        this.f128986a.f128872g.setVisibility(4);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
