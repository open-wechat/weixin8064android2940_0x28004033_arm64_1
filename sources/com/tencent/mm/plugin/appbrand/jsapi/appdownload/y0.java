package com.tencent.mm.plugin.appbrand.jsapi.appdownload;

import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyTransparentUIProcessTask;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashSet;

/* loaded from: classes15.dex */
public class y0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ JsApiLaunchApplicationForNative$LaunchApplicationTask f74518d;

    /* renamed from: e */
    public final /* synthetic */ z0 f74519e;

    public y0(z0 z0Var, JsApiLaunchApplicationForNative$LaunchApplicationTask jsApiLaunchApplicationForNative$LaunchApplicationTask) {
        this.f74519e = z0Var;
        this.f74518d = jsApiLaunchApplicationForNative$LaunchApplicationTask;
    }

    @Override // java.lang.Runnable
    public void run() {
        JsApiLaunchApplicationForNative$LaunchApplicationTask jsApiLaunchApplicationForNative$LaunchApplicationTask = this.f74518d;
        m2.j("MicroMsg.JsApiLaunchApplicationForNative", "callback task.success:%b", Boolean.valueOf(jsApiLaunchApplicationForNative$LaunchApplicationTask.f74423q));
        ((HashSet) AppBrandProxyTransparentUIProcessTask.f73950h).remove(jsApiLaunchApplicationForNative$LaunchApplicationTask);
        boolean z16 = jsApiLaunchApplicationForNative$LaunchApplicationTask.f74423q;
        z0 z0Var = this.f74519e;
        if (z16) {
            a1 a1Var = z0Var.f74523g;
            a1Var.f74469a.a(a1Var.f74470b, a1Var.f74478j.o("ok"));
            return;
        }
        a1 a1Var2 = z0Var.f74523g;
        a1Var2.f74469a.a(a1Var2.f74470b, a1Var2.f74478j.o("fail:sdk launch fail"));
    }
}
