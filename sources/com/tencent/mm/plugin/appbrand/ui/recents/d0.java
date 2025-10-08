package com.tencent.mm.plugin.appbrand.ui.recents;

/* loaded from: classes8.dex */
public class d0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ o1 f84832d;

    /* renamed from: e */
    public final /* synthetic */ o1 f84833e;

    /* renamed from: f */
    public final /* synthetic */ AppBrandLauncherRecentsList f84834f;

    public d0(AppBrandLauncherRecentsList appBrandLauncherRecentsList, o1 o1Var, o1 o1Var2) {
        this.f84834f = appBrandLauncherRecentsList;
        this.f84832d = o1Var;
        this.f84833e = o1Var2;
    }

    @Override // java.lang.Runnable
    public void run() {
        androidx.recyclerview.widget.c0 c0VarA = androidx.recyclerview.widget.h0.a(new p1(this.f84832d, this.f84833e), false);
        AppBrandLauncherRecentsList appBrandLauncherRecentsList = this.f84834f;
        r0 r0Var = appBrandLauncherRecentsList.B;
        int i16 = r0.f84913b;
        r0Var.a();
        r0 r0Var2 = appBrandLauncherRecentsList.B;
        r0Var2.sendMessage(r0Var2.obtainMessage(1, new c0(this, c0VarA)));
    }
}
