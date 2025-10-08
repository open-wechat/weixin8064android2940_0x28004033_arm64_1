package com.google.android.material.bottomappbar;

import android.animation.ValueAnimator;

/* loaded from: classes12.dex */
public class f implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ BottomAppBar f26013d;

    public f(BottomAppBar bottomAppBar) {
        this.f26013d = bottomAppBar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        ba.c cVar = this.f26013d.f25993p0;
        cVar.f13672o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        cVar.invalidateSelf();
    }
}
