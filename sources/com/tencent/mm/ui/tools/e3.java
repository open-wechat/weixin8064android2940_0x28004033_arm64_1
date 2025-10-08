package com.tencent.mm.ui.tools;

import android.view.animation.Animation;

/* loaded from: classes3.dex */
public class e3 implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i3 f197101a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n3 f197102b;

    public e3(n3 n3Var, i3 i3Var) {
        this.f197102b = n3Var;
        this.f197101a = i3Var;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImagePreviewAnimation", "ExitAnimation end!", null);
        i3 i3Var = this.f197101a;
        if (i3Var != null) {
            i3Var.onAnimationEnd();
        }
        n3 n3Var = this.f197102b;
        n3Var.getClass();
        n3Var.f197296y = 1;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImagePreviewAnimation", "ExitAnimation start!", null);
        i3 i3Var = this.f197101a;
        if (i3Var != null) {
            i3Var.onAnimationStart();
        }
        n3 n3Var = this.f197102b;
        n3Var.getClass();
        n3Var.f197296y = 4;
    }
}
