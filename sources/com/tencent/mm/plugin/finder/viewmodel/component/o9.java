package com.tencent.mm.plugin.finder.viewmodel.component;

import android.animation.Animator;

/* loaded from: classes2.dex */
public final class o9 extends z22.z {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ us4.n f127276d;

    public o9(us4.n nVar) {
        this.f127276d = nVar;
    }

    @Override // z22.z, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f127276d.a(Boolean.FALSE);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f127276d.a(Boolean.TRUE);
    }
}
