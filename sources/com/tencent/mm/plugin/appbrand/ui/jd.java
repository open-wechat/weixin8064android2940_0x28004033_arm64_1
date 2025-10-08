package com.tencent.mm.plugin.appbrand.ui;

import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;

/* loaded from: classes8.dex */
public final class jd implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Animatable2 f84586d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SimplifiedLoadingProgressBar f84587e;

    public jd(Animatable2 animatable2, SimplifiedLoadingProgressBar simplifiedLoadingProgressBar) {
        this.f84586d = animatable2;
        this.f84587e = simplifiedLoadingProgressBar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public void run() {
        Animatable2 animatable2 = this.f84586d;
        kotlin.jvm.internal.o.e(animatable2, "null cannot be cast to non-null type android.graphics.drawable.Drawable");
        SimplifiedLoadingProgressBar simplifiedLoadingProgressBar = this.f84587e;
        if (simplifiedLoadingProgressBar.verifyDrawable((Drawable) animatable2) && animatable2.isRunning()) {
            ((Drawable) animatable2).invalidateSelf();
            simplifiedLoadingProgressBar.postOnAnimation(this);
        }
    }
}
