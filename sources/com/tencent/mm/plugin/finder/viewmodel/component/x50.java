package com.tencent.mm.plugin.finder.viewmodel.component;

import android.animation.Animator;
import android.view.ViewGroup;

/* loaded from: classes2.dex */
public final class x50 extends z22.z {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f128256d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f128257e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b60 f128258f;

    public x50(kotlin.jvm.internal.c0 c0Var, kotlin.jvm.internal.h0 h0Var, b60 b60Var) {
        this.f128256d = c0Var;
        this.f128257e = h0Var;
        this.f128258f = b60Var;
    }

    @Override // z22.z, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f128256d.f292771d = true;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        if (this.f128256d.f292771d) {
            return;
        }
        ((ViewGroup) this.f128257e.f292782d).removeView(this.f128258f.f125818d);
    }
}
