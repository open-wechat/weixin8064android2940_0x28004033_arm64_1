package com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.launching.AppBrandPreInitTask;
import com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel;
import com.tencent.mm.plugin.appbrand.launching.report.AppBrandRuntimeReloadReportBundle;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class w extends s {
    @Override // com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.a
    public h C() {
        return r0.f77405b;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.s
    public g E(com.tencent.mm.plugin.appbrand.y yVar, JSONObject jSONObject, int i16) {
        return new x(this, new u(this, yVar, i16), yVar, jSONObject);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.s
    public void F(final AppBrandRuntime appBrandRuntime, int i16, String str, final v vVar) {
        if (!(appBrandRuntime instanceof k6)) {
            super.F(appBrandRuntime, i16, str, vVar);
            return;
        }
        final k6 k6Var = (k6) appBrandRuntime;
        LaunchParcel launchParcelA = h21.f0.a(k6Var.a0());
        final k91.b bVar = k91.b.f287807n;
        launchParcelA.f80018g = i16;
        launchParcelA.f80020i = str;
        launchParcelA.d();
        launchParcelA.M = new AppBrandRuntimeReloadReportBundle(k6Var.a0().f72862a2.f83042d, bVar.h());
        new AppBrandPreInitTask(k6Var.f70463d, launchParcelA, new com.tencent.mm.plugin.appbrand.launching.o0(k6Var, appBrandRuntime, bVar) { // from class: com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.w$$a

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ k6 f77418b;

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ AppBrandRuntime f77419c;

            @Override // com.tencent.mm.plugin.appbrand.launching.o0
            public final void a(AppBrandInitConfigWC appBrandInitConfigWC, AppBrandStatObject appBrandStatObject) {
                v vVar2 = this.f77417a;
                k6 k6Var2 = this.f77418b;
                AppBrandRuntime appBrandRuntime2 = this.f77419c;
                k91.b bVar2 = k91.b.f287807n;
                m2.j("MicroMsg.JsApiNavigateToMiniProgramWC", "handleRestartToTargetVersionType AppBrandPreInitTask callback %s", appBrandInitConfigWC);
                if (appBrandInitConfigWC != null) {
                    vVar2.getClass();
                    if (k6Var2.R || k6Var2.q0()) {
                        return;
                    }
                    appBrandInitConfigWC.R1 = appBrandStatObject;
                    appBrandInitConfigWC.f72861t = true;
                    appBrandRuntime2.X0(appBrandInitConfigWC, bVar2.h());
                    return;
                }
                m2.e("MicroMsg.JsApiNavigateToMiniProgramWC", "showRestartPromptForAttrAsyncUpdated preInitTask callback with null config, appId:%s", k6Var2.f70470m);
                t tVar = (t) vVar2;
                tVar.getClass();
                String str2 = TextUtils.isEmpty("get attrs failed") ? "fail" : "fail:get attrs failed";
                s sVar = tVar.f77413c;
                sVar.f76531e = false;
                tVar.f77411a.a(tVar.f77412b, sVar.o(str2));
            }
        }).C(true).E();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.s
    public boolean H(AppBrandRuntime appBrandRuntime, JSONObject jSONObject) {
        return (((k6) appBrandRuntime).w2() && jSONObject.optBoolean("forceUseEnvVersion", false)) ? false : true;
    }
}
