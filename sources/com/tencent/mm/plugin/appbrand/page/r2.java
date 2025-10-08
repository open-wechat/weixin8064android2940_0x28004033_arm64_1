package com.tencent.mm.plugin.appbrand.page;

import android.view.ViewGroup;

/* loaded from: classes8.dex */
public class r2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u2 f81962d;

    public r2(u2 u2Var) {
        this.f81962d = u2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        u2 u2Var = this.f81962d;
        u2Var.setLayoutParams(layoutParams);
        u2Var.setScrimColor(0);
        u2Var.H = u2Var.l();
        u2Var.addView(u2Var.getContentView());
        u2Var.setContentView(u2Var.getContentView());
        u2Var.d(u2Var.T);
    }
}
