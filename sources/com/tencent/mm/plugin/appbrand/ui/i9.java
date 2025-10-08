package com.tencent.mm.plugin.appbrand.ui;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import android.view.ViewParent;

/* loaded from: classes8.dex */
public class i9 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ b9 f84559d;

    public i9(b9 b9Var) {
        this.f84559d = b9Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUILoadingSplash", "animateHide, start hide with animation", null);
        b9 b9Var = this.f84559d;
        ViewParent parent = b9Var.getParent();
        if (!(parent instanceof ViewGroup)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUILoadingSplash", "animateHide, wrong ViewGroup", null);
            return;
        }
        b9Var.B.e();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(255, 0);
        valueAnimatorOfInt.addUpdateListener(new g9(this, b9Var.getBgColor(), parent));
        valueAnimatorOfInt.setStartDelay(Math.round(160.0f));
        valueAnimatorOfInt.setDuration(Math.round(40.0f));
        valueAnimatorOfInt.setInterpolator(new r4.a());
        valueAnimatorOfInt.start();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(Math.round(160.0f));
        valueAnimatorOfFloat.addUpdateListener(new h9(this, b9Var.getNameTextColor()));
        valueAnimatorOfFloat.setInterpolator(new r4.b());
        valueAnimatorOfFloat.start();
    }
}
