package com.tencent.mm.ui;

import android.view.animation.Animation;

/* loaded from: classes9.dex */
public class qf implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ NewChattingTabUI f196394a;

    public qf(NewChattingTabUI newChattingTabUI) {
        this.f196394a = newChattingTabUI;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) throws SecurityException, IllegalArgumentException {
        NewChattingTabUI newChattingTabUI = this.f196394a;
        newChattingTabUI.f185447l = false;
        newChattingTabUI.f185438c.setVisibility(8);
        rg0.j1.e().o();
        com.tencent.mm.sdk.platformtools.x3.m(0);
        newChattingTabUI.s();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.NewChattingTabUI", "klem pop out onAnimationEnd", null);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) throws SecurityException, IllegalArgumentException {
        NewChattingTabUI newChattingTabUI = this.f196394a;
        newChattingTabUI.f185447l = true;
        rg0.j1.e().p();
        com.tencent.mm.sdk.platformtools.x3.m(-8);
        newChattingTabUI.o(true, 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.NewChattingTabUI", "klem pop out onAnimationStart", null);
    }
}
