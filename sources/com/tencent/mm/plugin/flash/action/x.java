package com.tencent.mm.plugin.flash.action;

import android.view.animation.Animation;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class x implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FaceFlashActionPreviewLayout f128993a;

    public x(FaceFlashActionPreviewLayout faceFlashActionPreviewLayout) {
        this.f128993a = faceFlashActionPreviewLayout;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        de5.c cVar = this.f128993a.F;
        if (cVar != null) {
            cVar.cancel(false);
            this.f128993a.F = null;
        }
        this.f128993a.F = ((rd5.t0) rd5.t0.f344539d).B(new w(this));
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        m2.j("MicroMsg.FaceFlashActionPreviewLayout", "after onAnimationStart ", null);
        FaceFlashActionPreviewLayout faceFlashActionPreviewLayout = this.f128993a;
        faceFlashActionPreviewLayout.f128884u.b(faceFlashActionPreviewLayout.f128873h);
        faceFlashActionPreviewLayout.f128873h.setVisibility(0);
    }
}
