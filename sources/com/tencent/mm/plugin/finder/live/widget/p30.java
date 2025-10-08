package com.tencent.mm.plugin.finder.live.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.plugin.finder.live.cheer.CheerCountDownView;

/* loaded from: classes3.dex */
public final class p30 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v30 f112780d;

    public p30(v30 v30Var) {
        this.f112780d = v30Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationEnd(animation);
        v30 v30Var = this.f112780d;
        CheerCountDownView cheerCountDownView = v30Var.f113384z;
        kotlinx.coroutines.q2 q2Var = cheerCountDownView.f105684h;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        cheerCountDownView.f105686m = 360.0f;
        v30Var.f113384z.setVisibility(8);
    }
}
