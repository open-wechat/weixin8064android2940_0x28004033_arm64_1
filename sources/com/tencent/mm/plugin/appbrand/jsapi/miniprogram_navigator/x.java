package com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator;

import android.text.TextUtils;
import com.tencent.luggage.sdk.config.AppBrandInitConfigLU;
import com.tencent.luggage.sdk.config.AppBrandInitWindowConfig;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.plugin.appbrand.ui.d4;
import com.tencent.mm.sdk.platformtools.m2;
import h21.e3;
import h21.f3;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class x implements g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f77420a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f77421b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ JSONObject f77422c;

    public x(w wVar, g gVar, com.tencent.mm.plugin.appbrand.y yVar, JSONObject jSONObject) {
        this.f77420a = gVar;
        this.f77421b = yVar;
        this.f77422c = jSONObject;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.g
    public void a(boolean z16, String str) {
        g gVar = this.f77420a;
        if (gVar != null) {
            gVar.a(z16, str);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.g
    public void b(AppBrandInitConfig appBrandInitConfig) {
        String str = appBrandInitConfig.f72848d;
        g gVar = this.f77420a;
        if (gVar != null) {
            gVar.b(appBrandInitConfig);
        }
        boolean z16 = ((ge.n) this.f77421b.getRuntime()).a0().f28816z == 7;
        boolean zOptBoolean = this.f77422c.optBoolean("useTransparentBackground", false);
        boolean zMa = true ^ ((oc) ((b5) bv4.n0.c(b5.class))).ma();
        AppBrandInitConfigLU appBrandInitConfigLU = (AppBrandInitConfigLU) appBrandInitConfig;
        boolean z17 = appBrandInitConfigLU.N.D;
        boolean zF = d4.f();
        if (z16 && zOptBoolean && zMa && (z17 || zF)) {
            AppBrandInitWindowConfig appBrandInitWindowConfig = new AppBrandInitWindowConfig();
            appBrandInitWindowConfig.f28820f = f3.TRANSPARENT;
            e3 e3Var = e3.DISABLED;
            appBrandInitWindowConfig.f28823i = e3Var;
            appBrandInitWindowConfig.f28824m = e3Var;
            appBrandInitConfigLU.f28803t1 = appBrandInitWindowConfig;
        }
        AppBrandRuntime runtime = this.f77421b.getRuntime();
        k6 k6Var = (k6) runtime;
        s31.a aVar = s31.b.f351673a;
        if (aVar.b(k6Var)) {
            k6 k6VarA = ((runtime instanceof k6) && aVar.b(k6Var)) ? aVar.a(k6Var) : null;
            if (k6VarA == null || !TextUtils.equals(str, k6VarA.f70470m)) {
                return;
            }
            m2.j("MicroMsg.JsApiNavigateToMiniProgramWC", "close embedded wxa runtime. REASON[embedded wxa's host will be brought to front].", null);
            runtime.n();
        }
    }
}
