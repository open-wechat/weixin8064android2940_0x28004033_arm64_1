package com.tencent.mm.plugin.appbrand.ui;

import android.view.ViewGroup;
import android.view.ViewParent;

/* loaded from: classes8.dex */
public class e9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewParent f84456d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b9 f84457e;

    public e9(b9 b9Var, ViewParent viewParent) {
        this.f84457e = b9Var;
        this.f84456d = viewParent;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUILoadingSplash", "animateHide, remove splash", null);
        b9 b9Var = this.f84457e;
        b9Var.setVisibility(8);
        ((ViewGroup) this.f84456d).removeView(b9Var);
        b9.I(b9Var);
    }
}
