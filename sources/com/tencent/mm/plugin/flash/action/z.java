package com.tencent.mm.plugin.flash.action;

import android.view.animation.Animation;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class z implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ a0 f128995d;

    public z(a0 a0Var) {
        this.f128995d = a0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.FaceFlashActionPreviewLayout", "startTranslateAnimation", null);
        FaceFlashActionPreviewLayout faceFlashActionPreviewLayout = this.f128995d.f128918e;
        Animation animation = faceFlashActionPreviewLayout.f128887x;
        animation.cancel();
        animation.setDuration(500L);
        animation.setAnimationListener(new u(faceFlashActionPreviewLayout));
        faceFlashActionPreviewLayout.f128872g.startAnimation(animation);
        Animation animation2 = faceFlashActionPreviewLayout.f128889y;
        animation2.cancel();
        animation2.setDuration(500L);
        animation2.setAnimationListener(new x(faceFlashActionPreviewLayout));
        faceFlashActionPreviewLayout.f128873h.startAnimation(animation2);
    }
}
