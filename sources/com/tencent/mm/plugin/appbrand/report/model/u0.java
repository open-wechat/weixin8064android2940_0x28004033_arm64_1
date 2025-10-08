package com.tencent.mm.plugin.appbrand.report.model;

import android.os.SystemClock;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import com.tencent.mm.plugin.appbrand.jsapi.pay.s1;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.report.n2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

/* loaded from: classes8.dex */
public abstract class u0 {
    public static void a(r61.g gVar, String str, String str2) {
        String strOptString;
        String strEncode;
        String strEncode2;
        String strEncode3;
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - gVar.f342768d;
        String str3 = gVar.f342769e;
        String strK = gVar.f342766b.k();
        String str4 = gVar.f342767c;
        int i16 = gVar.f342770f;
        if (x8.K0(str)) {
            m2.e("MicroMsg.AppBrand.kv_29060", "appId is Null!", null);
            return;
        }
        AppBrandStatObject appBrandStatObjectD = com.tencent.mm.plugin.appbrand.l.d(str);
        if (appBrandStatObjectD == null) {
            m2.e("MicroMsg.AppBrand.kv_29060", "statObject is Null!", null);
            return;
        }
        if (x8.K0(str4) || x8.K0(strK)) {
            strOptString = "";
        } else {
            try {
                strOptString = strK.equals(s1.NAME) ? new lf0.d(str4).optString("package") : "";
            } catch (lf0.f e16) {
                m2.n("MicroMsg.AppBrand.kv_29060", e16, "get keyParam error!", new Object[0]);
            }
        }
        String strSubstring = (x8.K0(str3) || !str3.contains(".html")) ? "" : str3.substring(0, str3.lastIndexOf(".html") + 5);
        try {
            strEncode = URLEncoder.encode(strSubstring == null ? "" : strSubstring, rv.f32703b);
        } catch (UnsupportedEncodingException e17) {
            m2.n("MicroMsg.AppBrand.kv_29060", e17, "encode page path error!", new Object[0]);
            strEncode = "";
        }
        try {
            strEncode2 = URLEncoder.encode(strOptString == null ? "" : strOptString, rv.f32703b);
        } catch (UnsupportedEncodingException e18) {
            m2.n("MicroMsg.AppBrand.kv_29060", e18, "encode keyParam path error!", new Object[0]);
            strEncode2 = "";
        }
        try {
            strEncode3 = URLEncoder.encode("", rv.f32703b);
        } catch (UnsupportedEncodingException e19) {
            m2.n("MicroMsg.AppBrand.kv_29060", e19, "encode keyResult path error!", new Object[0]);
            strEncode3 = "";
        }
        String str5 = strK == null ? "" : strK;
        String strA = e0.a(str2);
        int iB = e0.b(strA);
        String str6 = appBrandStatObjectD.f82714g;
        String str7 = str6 == null ? "" : str6;
        String strB = n2.b(a3.f181960a);
        if (appBrandStatObjectD.f82713f == 0) {
            appBrandStatObjectD.f82713f = 1000;
        }
        AppBrandSysConfigWC appBrandSysConfigWCE = com.tencent.mm.plugin.appbrand.l.e(str);
        if (appBrandSysConfigWCE == null) {
            return;
        }
        AppBrandInitConfigWC appBrandInitConfigWCA0 = com.tencent.mm.plugin.appbrand.l.b(str).a0();
        int i17 = appBrandSysConfigWCE.f258277r.pkgVersion;
        int i18 = appBrandSysConfigWCE.f258277r.f71036d + 1;
        int iD = com.tencent.mm.plugin.appbrand.report.s0.d(str);
        String str8 = str5;
        m2.j("MicroMsg.AppBrand.kv_29060", "jsapi invoke fields, scene : %s, sceneNote %s, appId %s, appVersion %d, appState %d, pagePath %s, networkType %s, functionName %s, keyParam %s, result %d, permissionValue %d, errorCode %d, costTime %s, errCode %d, errMsg %s, usedState %d, appType %d, keyResult %s, keyRequest %s, instanceId:%s, sessionId:%s", Integer.valueOf(appBrandStatObjectD.f82713f), str7, str, Integer.valueOf(i17), Integer.valueOf(i18), strSubstring, strB, str8, strOptString, Integer.valueOf(iB), Integer.valueOf(i16), 0, Long.valueOf(jElapsedRealtime), 0, strA, Integer.valueOf(appBrandStatObjectD.f82715h), Integer.valueOf(iD), "", "", appBrandInitConfigWCA0.f28808w, appBrandInitConfigWCA0.f28806v);
        Object[] objArr = {Integer.valueOf(appBrandStatObjectD.f82713f), str7, str, Integer.valueOf(i17), Integer.valueOf(i18), strEncode, strB, str8, strEncode2, Integer.valueOf(iB), Integer.valueOf(i16), 0, Long.valueOf(jElapsedRealtime), 0, strA, Integer.valueOf(appBrandStatObjectD.f82715h), Integer.valueOf(appBrandStatObjectD.f82711d), appBrandStatObjectD.f82712e, Integer.valueOf(iD), strEncode3, "", appBrandInitConfigWCA0.f28808w, appBrandInitConfigWCA0.f28806v};
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.n(29060, 1, g0Var.w(objArr), false, false);
    }
}
