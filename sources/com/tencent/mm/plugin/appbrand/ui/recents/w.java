package com.tencent.mm.plugin.appbrand.ui.recents;

import com.tencent.mm.plugin.appbrand.app.h9;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f84938d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppBrandLauncherRecentsList f84939e;

    public w(AppBrandLauncherRecentsList appBrandLauncherRecentsList, long j16) {
        this.f84939e = appBrandLauncherRecentsList;
        this.f84938d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppBrandLauncherRecentsList appBrandLauncherRecentsList = this.f84939e;
        ArrayList arrayListA = appBrandLauncherRecentsList.f84775o.a(h9.Na().f72027f.a(this.f84938d, 32));
        r0 r0Var = appBrandLauncherRecentsList.B;
        int i16 = r0.f84913b;
        r0Var.a();
        r0 r0Var2 = appBrandLauncherRecentsList.B;
        r0Var2.sendMessage(r0Var2.obtainMessage(1, new v(this, arrayListA)));
    }
}
