package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.animation.ValueAnimator;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public final class a1 {

    /* renamed from: a */
    public final m6 f176927a;

    /* renamed from: b */
    public boolean f176928b;

    /* renamed from: c */
    public float f176929c;

    /* renamed from: d */
    public final /* synthetic */ m1 f176930d;

    public a1(m1 m1Var, m6 listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f176930d = m1Var;
        this.f176927a = listener;
    }

    public final void a(boolean z16) {
        if (this.f176928b) {
            return;
        }
        this.f176928b = true;
        m1 m1Var = this.f176930d;
        Animation animationLoadAnimation = 1 == m1Var.f177235s.f177262i ? AnimationUtils.loadAnimation(m1Var.getContext(), R.anim.c6) : AnimationUtils.loadAnimation(m1Var.getContext(), R.anim.c5);
        fd2.u uVar = (fd2.u) this.f176927a;
        uVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("LiveRestrictVideoTransition", "[onTransitionStart] isEnter=" + z16, null);
        uVar.g(z16);
        float f16 = this.f176929c;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f16, 1.0f);
        if (z16) {
            f16 = 1.0f - f16;
        }
        valueAnimatorOfFloat.setDuration((long) (((animationLoadAnimation.getDuration() * 1.2f) * f16) / 1.0f));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.HalfScreenWebView", "[onTransitionStart] duration=" + valueAnimatorOfFloat.getDuration(), null);
        valueAnimatorOfFloat.setInterpolator(animationLoadAnimation.getInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new y0(this, z16));
        valueAnimatorOfFloat.addListener(new z0(this, z16));
        valueAnimatorOfFloat.start();
    }

    public final void b(float f16) {
        this.f176929c = f16;
        fd2.u uVar = (fd2.u) this.f176927a;
        uVar.q(uVar.k(), uVar.f227907g, uVar.f227908h, f16);
    }
}
