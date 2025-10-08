package com.tencent.mm.plugin.appbrand.jsapi.fakenative;

import com.tencent.luggage.sdk.config.AppBrandInitConfigLU;
import com.tencent.luggage.sdk.config.AppBrandInitWindowConfig;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.plugin.appbrand.ui.d4;
import com.tencent.mm.sdk.platformtools.m2;
import h21.e3;
import h21.f3;

/* loaded from: classes8.dex */
public class j implements com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f76189a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f76190b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f76191c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f76192d;

    public j(k kVar, String str, String str2, boolean z16) {
        this.f76192d = kVar;
        this.f76189a = str;
        this.f76190b = str2;
        this.f76191c = z16;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.g
    public void a(boolean z16, String str) {
        if (z16) {
            m2.j("MicroMsg.JsApiOpenBusinessView", "openBusinessViewByMiniProgram success", null);
            return;
        }
        m2.e("MicroMsg.JsApiOpenBusinessView", "openBusinessViewByMiniProgram fail, reason=%s", str);
        k kVar = this.f76192d;
        kVar.f76200h.D(kVar.f76193a, kVar.f76194b, -1, "fail system error");
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.g
    public void b(AppBrandInitConfig appBrandInitConfig) {
        boolean z16 = !((oc) ((b5) bv4.n0.c(b5.class))).ma();
        AppBrandInitConfigLU appBrandInitConfigLU = (AppBrandInitConfigLU) appBrandInitConfig;
        boolean z17 = appBrandInitConfigLU.N.D;
        boolean zF = d4.f();
        String str = this.f76189a;
        String str2 = this.f76190b;
        boolean z18 = this.f76191c;
        m2.j("MicroMsg.JsApiOpenBusinessView", "openBusinessViewByMiniProgram-onBeforeNavigate, target appId:%s, path:%s, transparent(svr?:%b, compatibility?:%b, app?:%b, app.debug_switch?:%b)", str, str2, Boolean.valueOf(z18), Boolean.valueOf(z16), Boolean.valueOf(z17), Boolean.valueOf(zF));
        if (z18 && z16) {
            if (z17 || zF) {
                AppBrandInitWindowConfig appBrandInitWindowConfig = new AppBrandInitWindowConfig();
                appBrandInitWindowConfig.f28820f = f3.TRANSPARENT;
                e3 e3Var = e3.DISABLED;
                appBrandInitWindowConfig.f28823i = e3Var;
                appBrandInitWindowConfig.f28824m = e3Var;
                appBrandInitConfigLU.f28803t1 = appBrandInitWindowConfig;
            }
        }
    }
}
