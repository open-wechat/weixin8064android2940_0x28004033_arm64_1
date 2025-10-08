package com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator;

import android.os.PersistableBundle;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class p0 implements com.tencent.mm.plugin.appbrand.launching.o0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e65.b f77399a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q0 f77400b;

    public p0(q0 q0Var, e65.b bVar) {
        this.f77400b = q0Var;
        this.f77399a = bVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.o0
    public void a(AppBrandInitConfigWC appBrandInitConfigWC, AppBrandStatObject appBrandStatObject) {
        e65.b bVar = this.f77399a;
        q0 q0Var = this.f77400b;
        if (appBrandInitConfigWC == null) {
            m2.e("MicroMsg.MiniProgramNavigatorWC", "onPreInitTaskResult, from(appId:%s, callbackId:%d) get null initConfig for to(appId:%s)", q0Var.f77401a.getAppId(), Integer.valueOf(q0Var.f77403c.f77348a), q0Var.f77402b.f80016e);
            bVar.c(null);
            return;
        }
        m2.j("MicroMsg.MiniProgramNavigatorWC", "onPreInitTaskResult, from(appId:%s, callbackId:%d) to(appId:%s) get initConfig:%s", q0Var.f77401a.getAppId(), Integer.valueOf(q0Var.f77403c.f77348a), q0Var.f77402b.f80016e, appBrandInitConfigWC);
        String strOptString = q0Var.f77404d.optString("adUxInfo", null);
        if (!TextUtils.isEmpty(strOptString)) {
            if (appBrandInitConfigWC.V == null) {
                appBrandInitConfigWC.V = new PersistableBundle();
            }
            appBrandInitConfigWC.V.putString("adUxInfo", strOptString);
            LaunchParcel launchParcel = q0Var.f77402b;
            appBrandInitConfigWC.f28817z1 = launchParcel.V;
            appBrandInitConfigWC.A1 = launchParcel.W;
            appBrandInitConfigWC.B1 = ((k6) q0Var.f77401a.getRuntime()).a0().B1;
        }
        bVar.c(appBrandInitConfigWC);
    }
}
