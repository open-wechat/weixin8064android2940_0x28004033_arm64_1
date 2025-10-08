package com.tencent.mm.plugin.appbrand.jsapi;

import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyTransparentUIProcessTask;
import java.util.HashSet;

/* loaded from: classes15.dex */
public class y6 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ JsApiLaunchApplication$LaunchApplicationTask f79010d;

    /* renamed from: e */
    public final /* synthetic */ z6 f79011e;

    public y6(z6 z6Var, JsApiLaunchApplication$LaunchApplicationTask jsApiLaunchApplication$LaunchApplicationTask) {
        this.f79011e = z6Var;
        this.f79010d = jsApiLaunchApplication$LaunchApplicationTask;
    }

    @Override // java.lang.Runnable
    public void run() {
        JsApiLaunchApplication$LaunchApplicationTask jsApiLaunchApplication$LaunchApplicationTask = this.f79010d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLaunchApplication", "callback task.success:%b", Boolean.valueOf(jsApiLaunchApplication$LaunchApplicationTask.f74120q));
        ((HashSet) AppBrandProxyTransparentUIProcessTask.f73950h).remove(jsApiLaunchApplication$LaunchApplicationTask);
        boolean z16 = jsApiLaunchApplication$LaunchApplicationTask.f74120q;
        z6 z6Var = this.f79011e;
        if (z16) {
            a7 a7Var = z6Var.f79033g;
            a7Var.f74276a.a(a7Var.f74277b, a7Var.f74285j.o("ok"));
            return;
        }
        a7 a7Var2 = z6Var.f79033g;
        a7Var2.f74276a.a(a7Var2.f74277b, a7Var2.f74285j.o("fail:sdk launch fail"));
    }
}
