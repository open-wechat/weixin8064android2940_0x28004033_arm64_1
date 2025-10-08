package com.tencent.mm.plugin.finder.viewmodel.component;

import android.animation.Animator;

/* loaded from: classes2.dex */
public final class yn extends z22.z {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lo f128406d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zn f128407e;

    public yn(lo loVar, zn znVar) {
        this.f128406d = loVar;
        this.f128407e = znVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f128406d.B3().f429292d.setAlpha(1.0f);
        this.f128407e.f128508d = false;
    }
}
