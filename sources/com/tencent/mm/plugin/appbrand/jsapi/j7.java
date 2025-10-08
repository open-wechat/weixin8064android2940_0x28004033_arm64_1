package com.tencent.mm.plugin.appbrand.jsapi;

import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyTransparentUIProcessTask;
import java.util.HashSet;

/* loaded from: classes15.dex */
public class j7 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ JsApiLaunchApplicationDirectly$LaunchApplicationTask f76540d;

    /* renamed from: e */
    public final /* synthetic */ k7 f76541e;

    public j7(k7 k7Var, JsApiLaunchApplicationDirectly$LaunchApplicationTask jsApiLaunchApplicationDirectly$LaunchApplicationTask) {
        this.f76541e = k7Var;
        this.f76540d = jsApiLaunchApplicationDirectly$LaunchApplicationTask;
    }

    @Override // java.lang.Runnable
    public void run() {
        JsApiLaunchApplicationDirectly$LaunchApplicationTask jsApiLaunchApplicationDirectly$LaunchApplicationTask = this.f76540d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLaunchApplicationDirectly", "callback task.success:%b", Boolean.valueOf(jsApiLaunchApplicationDirectly$LaunchApplicationTask.f74142q));
        ((HashSet) AppBrandProxyTransparentUIProcessTask.f73950h).remove(jsApiLaunchApplicationDirectly$LaunchApplicationTask);
        boolean z16 = jsApiLaunchApplicationDirectly$LaunchApplicationTask.f74142q;
        k7 k7Var = this.f76541e;
        if (z16) {
            l7 l7Var = k7Var.f76561g;
            l7Var.f76576a.a(l7Var.f76577b, l7Var.f76587l.o("ok"));
            return;
        }
        l7 l7Var2 = k7Var.f76561g;
        l7Var2.f76576a.a(l7Var2.f76577b, l7Var2.f76587l.o("fail:sdk launch fail"));
    }
}
