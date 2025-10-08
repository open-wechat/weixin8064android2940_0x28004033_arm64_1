package com.tencent.mm.plugin.appbrand.ui;

import android.view.ViewGroup;

/* loaded from: classes8.dex */
public class f9 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ g9 f84482d;

    public f9(g9 g9Var) {
        this.f84482d = g9Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUILoadingSplash", "animateHide, hide ends && remove splash", null);
        g9 g9Var = this.f84482d;
        g9Var.f84510f.f84559d.setVisibility(8);
        ((ViewGroup) g9Var.f84509e).removeView(g9Var.f84510f.f84559d);
        b9.I(g9Var.f84510f.f84559d);
    }
}
