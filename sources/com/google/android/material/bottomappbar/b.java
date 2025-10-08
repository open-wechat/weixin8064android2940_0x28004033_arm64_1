package com.google.android.material.bottomappbar;

import android.animation.ValueAnimator;

/* loaded from: classes12.dex */
public class b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ BottomAppBar f26005d;

    public b(BottomAppBar bottomAppBar) {
        this.f26005d = bottomAppBar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        BottomAppBar bottomAppBar = this.f26005d;
        bottomAppBar.f25999x0.f26019e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        bottomAppBar.f25993p0.invalidateSelf();
    }
}
