package ru1;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.animation.AccelerateDecelerateInterpolator;

/* loaded from: classes2.dex */
public abstract class o {
    public static final ValueAnimator a(Rect rect, Rect target, long j16, di5.a action) {
        kotlin.jvm.internal.o.g(rect, "<this>");
        kotlin.jvm.internal.o.g(target, "target");
        kotlin.jvm.internal.o.g(action, "action");
        Rect rect2 = new Rect(rect);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(j16);
        valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new n(rect, rect2, target.left - rect.left, target.top - rect.top, target.right - rect.right, target.bottom - rect.bottom, action));
        valueAnimatorOfFloat.start();
        return valueAnimatorOfFloat;
    }
}
