package com.tencent.mm.plugin.appbrand.ui;

import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;

/* loaded from: classes8.dex */
public final class kd extends Animatable2.AnimationCallback {

    /* renamed from: a */
    public final jd f84604a;

    /* renamed from: b */
    public final /* synthetic */ SimplifiedLoadingProgressBar f84605b;

    public kd(Animatable2 animatable2, SimplifiedLoadingProgressBar simplifiedLoadingProgressBar) {
        this.f84605b = simplifiedLoadingProgressBar;
        this.f84604a = new jd(animatable2, simplifiedLoadingProgressBar);
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public void onAnimationEnd(Drawable drawable) {
        super.onAnimationEnd(drawable);
        this.f84605b.removeCallbacks(this.f84604a);
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public void onAnimationStart(Drawable drawable) {
        super.onAnimationStart(drawable);
        this.f84605b.postOnAnimation(this.f84604a);
    }
}
