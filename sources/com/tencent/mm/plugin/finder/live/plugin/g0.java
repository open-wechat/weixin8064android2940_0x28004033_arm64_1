package com.tencent.mm.plugin.finder.live.plugin;

import android.animation.ValueAnimator;

/* loaded from: classes3.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ n0 f106688d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(n0 n0Var) {
        super(0);
        this.f106688d = n0Var;
    }

    @Override // di5.a
    public Object invoke() {
        t0 t0Var = (t0) this.f106688d.W0(t0.class);
        if (t0Var != null) {
            ValueAnimator valueAnimator = t0Var.f108334v;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            t0Var.s1();
        }
        return oh5.f0.f319900a;
    }
}
