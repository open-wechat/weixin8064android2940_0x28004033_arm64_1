package com.tencent.mm.plugin.finder.live.plugin;

import android.animation.Animator;

/* loaded from: classes2.dex */
public final class ll0 extends z22.z {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f107359d;

    public ll0(di5.a aVar) {
        this.f107359d = aVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        this.f107359d.invoke();
    }
}
