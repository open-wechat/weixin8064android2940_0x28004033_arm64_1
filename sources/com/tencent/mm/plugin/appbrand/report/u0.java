package com.tencent.mm.plugin.appbrand.report;

import com.tencent.map.geolocation.sapp.internal.TencentExtraKeys;
import com.tencent.mm.autogen.mmdata.rpt.WechatAppJsErrorStruct;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySessionRuntime;
import com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch;

/* loaded from: classes8.dex */
public final class u0 {

    /* renamed from: a, reason: collision with root package name */
    public static final u0 f83318a = new u0();

    public static final void b(com.tencent.mm.plugin.appbrand.service.c0 service, String str, String str2) {
        kotlin.jvm.internal.o.g(service, "service");
        QualitySessionRuntime qualitySessionRuntimeB = com.tencent.mm.plugin.appbrand.report.quality.c.b(service.getAppId(), true);
        if (qualitySessionRuntimeB != null) {
            WechatAppJsErrorStruct wechatAppJsErrorStruct = new WechatAppJsErrorStruct();
            wechatAppJsErrorStruct.f60047d = wechatAppJsErrorStruct.b("appid", qualitySessionRuntimeB.f83043e, true);
            wechatAppJsErrorStruct.f60048e = qualitySessionRuntimeB.f83047i;
            wechatAppJsErrorStruct.f60049f = qualitySessionRuntimeB.f83044f;
            wechatAppJsErrorStruct.f60050g = 9;
            wechatAppJsErrorStruct.f60052i = wechatAppJsErrorStruct.b("errorMessage", str, true);
            wechatAppJsErrorStruct.f60053j = wechatAppJsErrorStruct.b("errorStack", str2, true);
            ICommLibReader iCommLibReaderZ = service.z();
            kotlin.jvm.internal.o.d(iCommLibReaderZ);
            wechatAppJsErrorStruct.f60054k = wechatAppJsErrorStruct.b("sdkversion", iCommLibReaderZ.Z0(), true);
            ICommLibReader iCommLibReaderZ2 = service.z();
            kotlin.jvm.internal.o.d(iCommLibReaderZ2);
            wechatAppJsErrorStruct.f60058o = wechatAppJsErrorStruct.b("sdkupdatetime", iCommLibReaderZ2.S6(), true);
            wechatAppJsErrorStruct.f60055l = qualitySessionRuntimeB.f83045g;
            wechatAppJsErrorStruct.f60059p = qualitySessionRuntimeB.B.get();
            h7 h7VarL0 = service.l0();
            String strE1 = h7VarL0.e1();
            String strS = ym5.l.s(h7VarL0.f1(), strE1.length());
            if (strS == null) {
                strS = "";
            }
            wechatAppJsErrorStruct.f60056m = wechatAppJsErrorStruct.b(TencentExtraKeys.LOCATION_KEY_ROUTE, eo.r0.a(strE1), true);
            wechatAppJsErrorStruct.f60057n = wechatAppJsErrorStruct.b("query", eo.r0.a(strS), true);
            wechatAppJsErrorStruct.f60061r = wechatAppJsErrorStruct.b("networkType", n2.c(null, 1, null), true);
            wechatAppJsErrorStruct.k();
        }
    }

    public final void a(com.tencent.mm.plugin.appbrand.service.c0 service, com.tencent.luggage.sdk.jsapi.component.n scriptInfo, boolean z16, long j16, long j17, Object obj) {
        int i16;
        int i17;
        kotlin.jvm.internal.o.g(service, "service");
        kotlin.jvm.internal.o.g(scriptInfo, "scriptInfo");
        String str = scriptInfo.f28882i;
        if (str == null || str.length() == 0) {
            return;
        }
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandServiceWCScriptReporter", "reportEvaluateResult, !succeed name[" + str + "], appId[" + service.getAppId() + ']', null);
            if (scriptInfo.f28884k <= 0) {
                kotlin.jvm.internal.o.d(str);
                if (kotlin.jvm.internal.o.b(str, "WAServiceMainContext.js")) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(370, 73);
                }
            }
        }
        kotlin.jvm.internal.o.d(str);
        int iHashCode = str.hashCode();
        if (iHashCode != -979125780) {
            if (iHashCode != 293174862) {
                if (iHashCode == 452806299 && str.equals("WAGame.js")) {
                    if (z16) {
                        com.tencent.mm.plugin.appbrand.report.quality.c.f83077a.b(service, str, scriptInfo.f28884k, z16, j16, j17, obj);
                    } else {
                        s0.m(service.getAppId(), 24, 0);
                        s0.i(service.getAppId(), service.I0().A1(), service.I0().f70472o.f72851g, 778, 14, 1);
                    }
                    if (service.I0() != null) {
                        if (z16) {
                            com.tencent.mm.plugin.appbrand.keylogger.w.f(service.getAppId(), KSProcessWeAppLaunch.stepInjectWAGameContext, "WAGame.js", j16, j17);
                            return;
                        } else {
                            com.tencent.mm.plugin.appbrand.keylogger.w.d(service.getAppId(), KSProcessWeAppLaunch.stepInjectWAGameContext, "", "WAGame.js", j16, j17);
                            return;
                        }
                    }
                    return;
                }
            } else if (str.equals("app-service.js")) {
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var.y(370, 9);
                if (!z16) {
                    try {
                        g0Var.y(370, 10);
                        s0.m(service.getAppId(), 24, 0);
                        s0.i(service.getAppId(), service.I0().i0().f258277r.pkgVersion, service.I0().i0().f258277r.f71036d, 370, 10, 1);
                        return;
                    } catch (NullPointerException e16) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandServiceWCScriptReporter", "Inject External Service Script Failed, report npe = %s", e16);
                        return;
                    }
                }
                if (service.a0() || service.isRunning()) {
                    k6 k6VarI0 = service.I0();
                    fk.k1 k1Var = obj instanceof fk.k1 ? (fk.k1) obj : null;
                    long j18 = k1Var != null ? k1Var.f230023a : j16;
                    Object[] objArr = new Object[2];
                    objArr[0] = k6VarI0 != null ? k6VarI0.f70470m : null;
                    objArr[1] = Integer.valueOf(k6VarI0 != null ? k6VarI0.hashCode() : -1);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandServiceWCScriptReporter", "[QualitySystem] app-service.js runtime.appId=[%s], runtime.hashCode = [%d]", objArr);
                    i17 = 370;
                    com.tencent.mm.plugin.appbrand.report.quality.c.d(service, "app-service.js", scriptInfo.f28884k, "", 0, j18, k6VarI0 != null ? k6VarI0.hashCode() : -1, k1Var);
                } else {
                    i17 = 370;
                }
                g0Var.y(i17, 11);
                return;
            }
            i16 = 370;
        } else {
            if (str.equals("WAServiceMainContext.js")) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandServiceWCScriptReporter", "reportEvaluateResult, service_lib_script[" + str + "], succeed[" + z16 + ']', null);
                if (service.I0() != null) {
                    if (z16) {
                        com.tencent.mm.plugin.appbrand.keylogger.w.f(service.getAppId(), KSProcessWeAppLaunch.stepInjectJSWAMainContext, "", j16, j17);
                    } else {
                        com.tencent.mm.plugin.appbrand.keylogger.w.d(service.getAppId(), KSProcessWeAppLaunch.stepInjectJSWAMainContext, "", "", j16, j17);
                    }
                }
                com.tencent.mm.plugin.appbrand.report.quality.c.f83077a.b(service, str, scriptInfo.f28884k, z16, j16, j17, obj);
                oh5.o oVar = kotlin.jvm.internal.o.b(str, "WAServiceMainContext.js") ? new oh5.o(61, 62, 63) : new oh5.o(0, 0, 0);
                int iIntValue = ((Number) oVar.f319915d).intValue();
                int iIntValue2 = ((Number) oVar.f319916e).intValue();
                int iIntValue3 = ((Number) oVar.f319917f).intValue();
                com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var2.y(370, iIntValue);
                if (z16) {
                    g0Var2.y(370, iIntValue3);
                    return;
                }
                g0Var2.y(370, iIntValue2);
                s0.m(service.getAppId(), 24, 0);
                s0.i(service.getAppId(), service.I0() != null ? service.I0().i0().f258277r.pkgVersion : 0, service.I0() != null ? service.I0().i0().f258277r.f71036d : -1, 370, iIntValue2, 1);
                return;
            }
            i16 = 370;
        }
        if (wk5.i0.l(str, "/app-service.js", false)) {
            com.tencent.mm.plugin.report.service.g0 g0Var3 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var3.y(i16, 30);
            if (z16) {
                g0Var3.y(i16, 31);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandServiceWCScriptReporter", "inject module(" + str + ") script failed", null);
            g0Var3.y(i16, 32);
        }
    }
}
