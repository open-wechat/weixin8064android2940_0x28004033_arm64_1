package com.tencent.mm.plugin.mv.ui.view;

import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;

/* loaded from: classes2.dex */
public final class i2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final i2 f143058d = new i2();

    public i2() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.8f, 0.07f);
        valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfFloat.setDuration(300L);
        return valueAnimatorOfFloat;
    }
}
