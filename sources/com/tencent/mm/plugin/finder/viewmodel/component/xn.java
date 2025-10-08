package com.tencent.mm.plugin.finder.viewmodel.component;

import android.animation.Animator;

/* loaded from: classes2.dex */
public final class xn extends z22.z {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lo f128322d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zn f128323e;

    public xn(lo loVar, zn znVar) {
        this.f128322d = loVar;
        this.f128323e = znVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f128322d.B3().f429292d.setVisibility(8);
        this.f128323e.f128508d = false;
    }
}
