package com.tencent.mm.ui;

import android.view.animation.Animation;
import com.tencent.mm.ui.conversation.MainUI;
import com.tencent.mm.ui.conversation.MainUIView;

/* loaded from: classes9.dex */
public class nf implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ pf f196255a;

    public nf(pf pfVar) {
        this.f196255a = pfVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        pf pfVar = this.f196255a;
        d8 d8Var = pfVar.f196353a.f185437b;
        if (d8Var != null) {
            MMFragment mMFragmentH = ((HomeUI) d8Var).f185171t.h(0);
            if (mMFragmentH instanceof MainUI) {
                MainUIView mainUIView = ((MainUI) mMFragmentH).G;
                if (mainUIView != null) {
                    mainUIView.a();
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MainUI", "Unexpected. Call resumeRequestLayoutForAnimation() failed", null);
                }
            }
            te.f196678d.b();
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LauncherUI.NewChattingTabUI", "Unexpecte situation, notifyChattingUIAnimationEnd() failed.", null);
        }
        NewChattingTabUI.c(pfVar.f196353a);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        pf pfVar = this.f196255a;
        NewChattingTabUI.b(pfVar.f196353a);
        pfVar.f196353a.o(false, 0);
    }
}
