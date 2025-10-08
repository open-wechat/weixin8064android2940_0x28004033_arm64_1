package com.tencent.mm.plugin.appbrand.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.MotionEvent;

/* loaded from: classes8.dex */
public interface f0 {
    static /* synthetic */ void w(f0 f0Var, c0 c0Var, AnimatorListenerAdapter animatorListenerAdapter, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animateContainer");
        }
        if ((i16 & 4) != 0) {
            z16 = false;
        }
        f0Var.s(c0Var, animatorListenerAdapter, z16);
    }

    o0 getCurrentStatus();

    void m(int i16);

    boolean n(MotionEvent motionEvent);

    void o(int i16, int i17, int i18, int i19);

    boolean p(Animator.AnimatorListener animatorListener);

    void q(int i16, int i17);

    void r();

    void s(c0 c0Var, AnimatorListenerAdapter animatorListenerAdapter, boolean z16);

    boolean t(MotionEvent motionEvent);

    void u(e0 e0Var);

    void v(boolean z16, boolean z17, boolean z18, boolean z19, boolean z26, boolean z27);
}
