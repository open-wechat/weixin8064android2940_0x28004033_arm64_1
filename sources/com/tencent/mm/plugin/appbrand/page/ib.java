package com.tencent.mm.plugin.appbrand.page;

import android.util.Base64;
import com.tencent.luggage.sdk.config.AppBrandSysConfigLU;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;

/* loaded from: classes8.dex */
public class ib implements bb {

    /* renamed from: a, reason: collision with root package name */
    public final a f81665a;

    public ib(a renderer) {
        kotlin.jvm.internal.o.g(renderer, "renderer");
        this.f81665a = renderer;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.bb
    public String a(String str) {
        String strP;
        AppBrandSysConfigLU appBrandSysConfigLUI0;
        if (str == null || str.length() == 0) {
            return null;
        }
        String[] SCRIPTS_LIB_FOR_WEBVIEW = com.tencent.luggage.sdk.jsapi.component.o.f28889m0;
        kotlin.jvm.internal.o.f(SCRIPTS_LIB_FOR_WEBVIEW, "SCRIPTS_LIB_FOR_WEBVIEW");
        String string = "";
        if (ph5.z.E(SCRIPTS_LIB_FOR_WEBVIEW, str)) {
            Object objS = this.f81665a.s(ICommLibReader.class);
            kotlin.jvm.internal.o.d(objS);
            strP = ((ICommLibReader) objS).n(str);
        } else if (kotlin.jvm.internal.o.b(str, "app-wxss.js")) {
            ge.n nVarC = c();
            kotlin.jvm.internal.o.d(nVarC);
            strP = com.tencent.mm.plugin.appbrand.appcache.u9.p(nVarC, "app-wxss.js");
        } else if (kotlin.jvm.internal.o.b(str, "page-frame.html")) {
            ge.n nVarC2 = c();
            kotlin.jvm.internal.o.d(nVarC2);
            strP = v6.a(com.tencent.mm.plugin.appbrand.appcache.u9.p(nVarC2, "page-frame.html"));
        } else if (kotlin.jvm.internal.o.b(str, this.f81665a.f81321m)) {
            ge.n nVarC3 = c();
            kotlin.jvm.internal.o.d(nVarC3);
            String strP2 = com.tencent.mm.plugin.appbrand.appcache.u9.p(nVarC3, str);
            StringBuilder sb6 = new StringBuilder();
            int iIndexOf = strP2.indexOf("<style>");
            int iIndexOf2 = strP2.indexOf("</style>");
            String strU = ym5.l.u((iIndexOf == -1 || iIndexOf2 == (-iIndexOf)) ? "" : strP2.substring(iIndexOf + 7, iIndexOf2));
            int iIndexOf3 = strP2.indexOf("<page>");
            int iIndexOf4 = strP2.indexOf("</page>");
            String strU2 = ym5.l.u((iIndexOf3 == -1 || iIndexOf4 == (-iIndexOf3)) ? "" : strP2.substring(iIndexOf3 + 6, iIndexOf4));
            String strA = v6.a(strP2);
            if (!(strU == null || strU.length() == 0)) {
                sb6.append("var style = document.createElement('style');");
                StringBuilder sb7 = new StringBuilder("style.innerHTML = atob(\"");
                kotlin.jvm.internal.o.d(strU);
                byte[] bytes = strU.getBytes(wk5.c.f393260a);
                kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                sb7.append(Base64.encodeToString(bytes, 2));
                sb7.append("\");");
                sb6.append(sb7.toString());
                sb6.append("document.head.appendChild(style);");
            }
            if (!(strU2 == null || strU2.length() == 0)) {
                sb6.append("var page = document.createElement('page');");
                StringBuilder sb8 = new StringBuilder("page.innerHTML = atob(\"");
                kotlin.jvm.internal.o.d(strU2);
                byte[] bytes2 = strU2.getBytes(wk5.c.f393260a);
                kotlin.jvm.internal.o.f(bytes2, "getBytes(...)");
                sb8.append(Base64.encodeToString(bytes2, 2));
                sb8.append("\");");
                sb6.append(sb8.toString());
                sb6.append("document.body.appendChild(page);");
            }
            if (!(strA == null || strA.length() == 0)) {
                sb6.append(strA);
                sb6.append(';');
            }
            strP = sb6.toString();
        } else {
            strP = com.tencent.mm.plugin.appbrand.appcache.u9.p(c(), str);
        }
        StringBuilder sb9 = new StringBuilder("provideScript name[");
        sb9.append(str);
        sb9.append("] source.length[");
        sb9.append(strP != null ? strP.length() : -1);
        sb9.append(']');
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.WXA.MPPageScriptProviderDefaultImpl", sb9.toString(), null);
        if (strP == null || strP.length() == 0) {
            return null;
        }
        kotlin.jvm.internal.o.f(SCRIPTS_LIB_FOR_WEBVIEW, "SCRIPTS_LIB_FOR_WEBVIEW");
        if (ph5.z.E(SCRIPTS_LIB_FOR_WEBVIEW, str)) {
            string = com.tencent.luggage.sdk.jsapi.component.o.f28887k0 + "lib/" + str;
        } else {
            ge.n nVarC4 = c();
            if ((nVarC4 == null || (appBrandSysConfigLUI0 = nVarC4.i0()) == null || !appBrandSysConfigLUI0.f28828w) ? false : true) {
                StringBuilder sb10 = new StringBuilder(com.tencent.luggage.sdk.jsapi.component.o.f28887k0);
                if (c() == null) {
                    sb10.append("preload/");
                } else {
                    ge.n nVarC5 = c();
                    kotlin.jvm.internal.o.d(nVarC5);
                    sb10.append(nVarC5.f70470m);
                    sb10.append("/");
                    ge.n nVarC6 = c();
                    kotlin.jvm.internal.o.d(nVarC6);
                    sb10.append(nVarC6.i0().f258277r.pkgVersion());
                    sb10.append("/");
                }
                sb10.append(str);
                string = sb10.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
            }
        }
        if (string.length() == 0) {
            return strP;
        }
        return strP + "\n//# sourceURL=" + com.tencent.mm.plugin.appbrand.utils.w2.a(string);
    }

    public final ge.n c() {
        return this.f81665a.J();
    }
}
