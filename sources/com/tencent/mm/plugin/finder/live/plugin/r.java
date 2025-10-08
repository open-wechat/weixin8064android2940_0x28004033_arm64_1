package com.tencent.mm.plugin.finder.live.plugin;

import android.animation.ValueAnimator;

/* loaded from: classes3.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f108036d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(n0 n0Var) {
        super(0);
        this.f108036d = n0Var;
    }

    @Override // di5.a
    public Object invoke() {
        t0 t0Var = (t0) this.f108036d.W0(t0.class);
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
