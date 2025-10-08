package com.tencent.mm.plugin.appbrand.jsapi.share;

import com.tencent.mm.modelmulti.WxaInfo;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.p5;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class q0 {

    /* renamed from: a */
    public final String f78345a;

    /* renamed from: b */
    public final boolean f78346b;

    /* renamed from: c */
    public final String f78347c;

    /* renamed from: d */
    public String f78348d;

    /* renamed from: e */
    public final String f78349e;

    /* renamed from: f */
    public final int f78350f;

    /* renamed from: g */
    public String f78351g;

    /* renamed from: h */
    public final WxaInfo f78352h;

    public q0(x0 x0Var, JSONObject data, com.tencent.mm.plugin.appbrand.y env) {
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(env, "env");
        String strOptString = data.optString("imagePath");
        kotlin.jvm.internal.o.f(strOptString, "optString(...)");
        this.f78345a = strOptString;
        boolean zOptBoolean = data.optBoolean("needShowEntrance", false);
        this.f78346b = zOptBoolean;
        String strOptString2 = data.optString("entrancePath");
        this.f78347c = strOptString2;
        String strOptString3 = data.optString("chatroomUsername");
        kotlin.jvm.internal.o.f(strOptString3, "optString(...)");
        this.f78348d = strOptString3;
        String strOptString4 = data.optString("openId");
        kotlin.jvm.internal.o.f(strOptString4, "optString(...)");
        this.f78349e = strOptString4;
        String strOptString5 = data.optString("quality", "compressed");
        kotlin.jvm.internal.o.f(strOptString5, "optString(...)");
        this.f78350f = x0.f78428h.a(strOptString5);
        WxaInfo wxaInfoA = null;
        if (env.getRuntime() instanceof k6) {
            if (strOptString2 == null || strOptString2.length() == 0) {
                com.tencent.mm.plugin.appbrand.page.u2 currentPage = env.getRuntime().d0().getCurrentPage();
                kotlin.jvm.internal.o.d(currentPage);
                p5 currentPageView = currentPage.getCurrentPageView();
                kotlin.jvm.internal.o.e(currentPageView, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.page.AppBrandPageViewWC");
                this.f78347c = com.tencent.mm.plugin.appbrand.menu.k0.e((h7) currentPageView) ? currentPage.getCurrentUrl() : "";
            }
            if (zOptBoolean) {
                AppBrandRuntime runtime = env.getRuntime();
                kotlin.jvm.internal.o.e(runtime, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.AppBrandRuntimeWC");
                AppBrandSysConfigWC appBrandSysConfigWCI0 = ((k6) runtime).i0();
                if ((appBrandSysConfigWCI0 == null ? 1 : h21.a.f258093m.a(appBrandSysConfigWCI0)) != 0) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiShareImageMessageToSpecificContact", "invoke fail, isPosterJumpBanned: true not show entrance", null);
                    this.f78346b = false;
                }
            }
        }
        if (this.f78346b) {
            AppBrandRuntime runtime2 = env.getRuntime();
            kotlin.jvm.internal.o.f(runtime2, "getRuntime(...)");
            String str = this.f78347c;
            wxaInfoA = k2.a(runtime2, str != null ? str : "");
        }
        this.f78352h = wxaInfoA;
    }

    public String toString() {
        return "imagePath: " + this.f78345a + ", compressType: " + this.f78350f + " needEntrance: " + this.f78346b + ", entrancePath: " + this.f78347c + " chatroomUsername: " + this.f78348d + " openId: " + this.f78349e + " wxaInfo: " + this.f78352h;
    }
}
