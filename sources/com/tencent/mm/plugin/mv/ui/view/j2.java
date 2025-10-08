package com.tencent.mm.plugin.mv.ui.view;

import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;

/* loaded from: classes3.dex */
public final class j2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final j2 f143064d = new j2();

    public j2() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.2f, 1.0f);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setDuration(400L);
        valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        return valueAnimatorOfFloat;
    }
}
