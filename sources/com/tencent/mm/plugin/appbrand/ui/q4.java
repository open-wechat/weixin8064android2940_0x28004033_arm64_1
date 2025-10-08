package com.tencent.mm.plugin.appbrand.ui;

import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;

/* loaded from: classes8.dex */
public class q4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ di5.a f84729d;

    /* renamed from: e */
    public final /* synthetic */ v4 f84730e;

    public q4(v4 v4Var, di5.a aVar) {
        this.f84730e = v4Var;
        this.f84729d = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        v4 v4Var = this.f84730e;
        ViewParent parent = v4Var.getParent();
        if (!(parent instanceof ViewGroup)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandGameUILoadingSplash", "animateHide, wrong ViewGroup", null);
            return;
        }
        v4Var.H.e();
        ViewPropertyAnimator viewPropertyAnimatorAnimate = v4Var.animate();
        viewPropertyAnimatorAnimate.setStartDelay((long) (viewPropertyAnimatorAnimate.getDuration() * 0.8f));
        viewPropertyAnimatorAnimate.setDuration((long) (viewPropertyAnimatorAnimate.getDuration() * 1.0f));
        viewPropertyAnimatorAnimate.setListener(new p4(this, parent));
        viewPropertyAnimatorAnimate.alpha(0.0f).start();
    }
}
