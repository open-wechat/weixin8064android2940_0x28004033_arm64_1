package rg;

import android.animation.ValueAnimator;

/* loaded from: classes10.dex */
public final class r implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final ValueAnimator.AnimatorUpdateListener f345380d;

    /* renamed from: e, reason: collision with root package name */
    public final String f345381e;

    public r(ValueAnimator.AnimatorUpdateListener origin, String taskName) {
        kotlin.jvm.internal.o.g(origin, "origin");
        kotlin.jvm.internal.o.g(taskName, "taskName");
        this.f345380d = origin;
        this.f345381e = taskName;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator animation) throws Exception {
        kotlin.jvm.internal.o.g(animation, "animation");
        try {
            g.f345283f.h(this.f345381e, this.f345380d.hashCode(), new q(this, animation));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("Matrix.battery.AnimatorTracker", e16, "wrapUpdateListenerErr: " + e16.getMessage(), new Object[0]);
            boolean z16 = k1.f345319n;
            if (k1.f345319n) {
                zn.a.a(1, "errTrackAnimator", e16, null, "UpdateListenerWrap", "onAnimationUpdate");
            }
            throw e16;
        }
    }
}
