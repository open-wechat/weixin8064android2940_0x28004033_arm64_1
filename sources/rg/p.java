package rg;

import android.animation.Animator;

/* loaded from: classes10.dex */
public final class p implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final Animator.AnimatorListener f345363d;

    /* renamed from: e, reason: collision with root package name */
    public final String f345364e;

    public p(Animator.AnimatorListener origin, String taskName) {
        kotlin.jvm.internal.o.g(origin, "origin");
        kotlin.jvm.internal.o.g(taskName, "taskName");
        this.f345363d = origin;
        this.f345364e = taskName;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) throws Exception {
        kotlin.jvm.internal.o.g(animation, "animation");
        try {
            g.f345283f.h(this.f345364e, this.f345363d.hashCode(), new l(this, animation));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("Matrix.battery.AnimatorTracker", e16, "wrapListenerErr: " + e16.getMessage(), new Object[0]);
            boolean z16 = k1.f345319n;
            if (k1.f345319n) {
                zn.a.a(1, "errTrackAnimator", e16, null, "ListenerWrap", "onAnimationCancel");
            }
            throw e16;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) throws Exception {
        kotlin.jvm.internal.o.g(animation, "animation");
        try {
            g.f345283f.h(this.f345364e, this.f345363d.hashCode(), new m(this, animation));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("Matrix.battery.AnimatorTracker", e16, "wrapListenerErr: " + e16.getMessage(), new Object[0]);
            boolean z16 = k1.f345319n;
            if (k1.f345319n) {
                zn.a.a(1, "errTrackAnimator", e16, null, "ListenerWrap", "onAnimationEnd");
            }
            throw e16;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) throws Exception {
        kotlin.jvm.internal.o.g(animation, "animation");
        try {
            g.f345283f.h(this.f345364e, this.f345363d.hashCode(), new n(this, animation));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("Matrix.battery.AnimatorTracker", e16, "wrapListenerErr: " + e16.getMessage(), new Object[0]);
            boolean z16 = k1.f345319n;
            if (k1.f345319n) {
                zn.a.a(1, "errTrackAnimator", e16, null, "ListenerWrap", "onAnimationRepeat");
            }
            throw e16;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) throws Exception {
        kotlin.jvm.internal.o.g(animation, "animation");
        try {
            g.f345283f.h(this.f345364e, this.f345363d.hashCode(), new o(this, animation));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("Matrix.battery.AnimatorTracker", e16, "wrapListenerErr: " + e16.getMessage(), new Object[0]);
            boolean z16 = k1.f345319n;
            if (k1.f345319n) {
                zn.a.a(1, "errTrackAnimator", e16, null, "ListenerWrap", "onAnimationStart");
            }
            throw e16;
        }
    }
}
