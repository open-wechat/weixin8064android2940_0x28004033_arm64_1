package com.tencent.mm.plugin.appbrand.page;

import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class nc implements vc {

    /* renamed from: a */
    public boolean f81822a = false;

    /* renamed from: b */
    public boolean f81823b = false;

    /* renamed from: c */
    public boolean f81824c = false;

    /* renamed from: d */
    public final /* synthetic */ pc f81825d;

    public nc(pc pcVar) {
        this.f81825d = pcVar;
    }

    public final String a() {
        return com.tencent.luggage.sdk.jsapi.component.o.f28887k0 + String.format(Locale.US, "%s/%d/", this.f81825d.H(), Integer.valueOf(this.f81825d.J().i0().f258277r.pkgVersion));
    }

    public void b(boolean z16) {
        URL url;
        Boolean boolValueOf = Boolean.valueOf(z16);
        pc pcVar = this.f81825d;
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.MPPageViewRenderer", "injectEnvFields preload=%b, hash=%d, viewEngine.hash=%d", boolValueOf, Integer.valueOf(pcVar.hashCode()), Integer.valueOf(pcVar.i0().hashCode()));
        URL url2 = null;
        if (z16) {
            com.tencent.luggage.sdk.jsapi.component.b bVar = (com.tencent.luggage.sdk.jsapi.component.b) pcVar.F();
            JSONObject jSONObjectS1 = ((com.tencent.luggage.sdk.jsapi.component.b) pcVar.F()).S1();
            bVar.getClass();
            bVar.getF139120e().evaluateJavascript("var __wxConfig = " + jSONObjectS1, null);
            c();
            return;
        }
        if (!TextUtils.isEmpty("(function (global) {\n        if (!Object.assign) {\n            Object.defineProperty(Object, \"assign\", {\n                enumerable: false,\n                configurable: true,\n                writable: true,\n                value: function (target, firstSource) {\n                    \"use strict\";\n                    if (target === undefined || target === null)\n                        throw new TypeError(\"Cannot convert first argument to object\");\n                    var to = Object(target);\n                    for (var i = 1; i < arguments.length; i++) {\n                        var nextSource = arguments[i];\n                        if (nextSource === undefined || nextSource === null) continue;\n                        var keysArray = Object.keys(Object(nextSource));\n                        for (var nextIndex = 0, len = keysArray.length; nextIndex < len; nextIndex++) {\n                            var nextKey = keysArray[nextIndex];\n                            var desc = Object.getOwnPropertyDescriptor(nextSource, nextKey);\n                            if (desc !== undefined && desc.enumerable) to[nextKey] = nextSource[nextKey];\n                        }\n                    }\n                    return to;\n                }\n            });\n        }\n})(this);")) {
            ((com.tencent.luggage.sdk.jsapi.component.b) pcVar.F()).getF139120e().evaluateJavascript("(function (global) {\n        if (!Object.assign) {\n            Object.defineProperty(Object, \"assign\", {\n                enumerable: false,\n                configurable: true,\n                writable: true,\n                value: function (target, firstSource) {\n                    \"use strict\";\n                    if (target === undefined || target === null)\n                        throw new TypeError(\"Cannot convert first argument to object\");\n                    var to = Object(target);\n                    for (var i = 1; i < arguments.length; i++) {\n                        var nextSource = arguments[i];\n                        if (nextSource === undefined || nextSource === null) continue;\n                        var keysArray = Object.keys(Object(nextSource));\n                        for (var nextIndex = 0, len = keysArray.length; nextIndex < len; nextIndex++) {\n                            var nextKey = keysArray[nextIndex];\n                            var desc = Object.getOwnPropertyDescriptor(nextSource, nextKey);\n                            if (desc !== undefined && desc.enumerable) to[nextKey] = nextSource[nextKey];\n                        }\n                    }\n                    return to;\n                }\n            });\n        }\n})(this);", null);
        } else if (((com.tencent.luggage.sdk.jsapi.component.b) pcVar.F()).f76753q) {
            throw new IllegalAccessError("Cannot find object_polyfill.js");
        }
        pcVar.i0().evaluateJavascript(String.format(Locale.US, "history.pushState({},\"\",\"%s\");", a() + "page-frame.html"), null);
        pcVar.i0().d0(";(function(){return window.devicePixelRatio})();", new jc(this));
        JSONObject jSONObjectA = je.e.a(pcVar.J().g0().k0());
        try {
            jSONObjectA.put("isFirstPage", ((com.tencent.luggage.sdk.jsapi.component.b) pcVar.F()).Z);
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("Luggage.AbstractMPPageViewRenderer", "generateWxConfig appId[%s] put isFirstPage e=%s", pcVar.H(), e16);
        }
        try {
            jSONObjectA.put("prerender", pcVar.J().a0().M1 == com.tencent.luggage.sdk.launching.p.PRE_RENDER);
        } catch (JSONException e17) {
            com.tencent.mm.sdk.platformtools.m2.e("Luggage.AbstractMPPageViewRenderer", "generateWxConfig appId[%s] put prerender e=%s", pcVar.H(), e17);
        }
        jSONObjectA.remove("permission");
        jSONObjectA.remove("subpackages");
        jSONObjectA.remove("pages");
        String string = jSONObjectA.toString();
        Locale locale = Locale.US;
        String str = String.format(locale, ";if(typeof __wxConfig==='undefined'){var __wxConfig={};};Object.assign(__wxConfig, %s);", string);
        long jCurrentTimeMillis = System.currentTimeMillis();
        oc ocVar = new oc(null);
        pcVar.C = ocVar;
        ocVar.f81855a = string;
        ocVar.f81856b = jCurrentTimeMillis;
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.MPPageViewRenderer", "injectEnvFields, evaluate assignWxConfig start, hash=%d", Integer.valueOf(pcVar.hashCode()));
        wc wcVarI0 = pcVar.i0();
        try {
            url = new URL("https", com.tencent.mm.sdk.platformtools.w9.a(R.string.fyj), "assignWxConfig");
        } catch (MalformedURLException unused) {
            url = null;
        }
        wcVarI0.W(url, str, new kc(this));
        c();
        if (pcVar.J().i0().f28828w && !pcVar.J().N1()) {
            pcVar.R("WAVConsole.js", ((ICommLibReader) ((com.tencent.luggage.sdk.jsapi.component.b) pcVar.F()).B(ICommLibReader.class)).n("WAVConsole.js"));
        }
        if (com.tencent.mm.plugin.appbrand.performance.h.f(pcVar.J())) {
            pcVar.R("WAPerf.js", ((ICommLibReader) ((com.tencent.luggage.sdk.jsapi.component.b) pcVar.F()).B(ICommLibReader.class)).n("WAPerf.js"));
        }
        if (pcVar.J().N1()) {
            pcVar.R("WARemoteDebug.js", ((ICommLibReader) ((com.tencent.luggage.sdk.jsapi.component.b) pcVar.F()).B(ICommLibReader.class)).n("WARemoteDebug.js"));
        }
        String str2 = String.format(locale, ";(function(){ if(__wxConfig.preload) { %s; return true; } else { return false; }})();", com.tencent.mm.plugin.appbrand.jsapi.se.c("onWxConfigReady", "", 0, 0));
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.MPPageViewRenderer", "injectEnvFields, evaluate onWxConfigReady start, hash=%d", Integer.valueOf(pcVar.hashCode()));
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        wc wcVarI02 = pcVar.i0();
        try {
            url2 = new URL("https", com.tencent.mm.sdk.platformtools.w9.a(R.string.fyj), "onWxConfigReady");
        } catch (MalformedURLException unused2) {
        }
        wcVarI02.W(url2, str2, new lc(this, jCurrentTimeMillis2));
        pcVar.f81914y = false;
        if (pcVar.f81319h) {
            return;
        }
        try {
            pcVar.P("injectAppSharedPageFrameScript").d();
            pcVar.f81319h = true;
        } catch (com.tencent.mm.plugin.appbrand.appcache.f6 unused3) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c() {
        /*
            r8 = this;
            com.tencent.mm.plugin.appbrand.page.pc r0 = r8.f81825d
            r0.getClass()
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            com.tencent.mm.plugin.appbrand.jsapi.l r2 = r0.F()
            com.tencent.luggage.sdk.jsapi.component.b r2 = (com.tencent.luggage.sdk.jsapi.component.b) r2
            nb1.g r2 = r2.Y
            android.util.DisplayMetrics r2 = r2.getVDisplayMetrics()
            int r3 = r2.widthPixels
            int r4 = r2.heightPixels
            float r5 = (float) r3
            float r6 = r2.density
            float r5 = r5 / r6
            double r5 = (double) r5
            double r5 = java.lang.Math.ceil(r5)
            int r5 = (int) r5
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            com.tencent.mm.plugin.appbrand.jsapi.l r6 = r0.F()
            com.tencent.luggage.sdk.jsapi.component.b r6 = (com.tencent.luggage.sdk.jsapi.component.b) r6
            java.lang.String r7 = "width"
            r6.b0(r1, r7, r5)
            float r2 = r2.density
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            com.tencent.mm.plugin.appbrand.jsapi.l r5 = r0.F()
            com.tencent.luggage.sdk.jsapi.component.b r5 = (com.tencent.luggage.sdk.jsapi.component.b) r5
            java.lang.String r6 = "pixelRatio"
            r5.b0(r1, r6, r2)
            java.lang.String r2 = r1.toString()
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r5 = "Luggage.AbstractMPPageViewRenderer"
            java.lang.String r6 = "__deviceInfo__:%s"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r6, r2)
            java.util.Locale r2 = java.util.Locale.US
            java.lang.String r5 = r1.toString()
            java.lang.String r1 = r1.toString()
            java.lang.Object[] r1 = new java.lang.Object[]{r5, r1}
            java.lang.String r5 = ";if(typeof __deviceInfo__ ==='undefined'){ var __deviceInfo__ = %s; } else {Object.assign(__deviceInfo__, %s)};"
            java.lang.String r1 = java.lang.String.format(r2, r5, r1)
            com.tencent.mm.plugin.appbrand.jsapi.l r2 = r0.F()
            com.tencent.luggage.sdk.jsapi.component.b r2 = (com.tencent.luggage.sdk.jsapi.component.b) r2
            com.tencent.mm.plugin.appbrand.jsruntime.t r2 = r2.getF139120e()
            r5 = 0
            r2.evaluateJavascript(r1, r5)
            android.view.ViewGroup r1 = r0.f81317f
            if (r1 == 0) goto L82
            java.util.WeakHashMap r2 = g4.o1.f235921a
            boolean r1 = g4.a1.b(r1)
            if (r1 != 0) goto L87
        L82:
            com.tencent.mm.plugin.appbrand.page.za r1 = r0.f81318g
            r1.U(r3, r4)
        L87:
            boolean r1 = r8.f81824c
            r2 = 1
            if (r1 != 0) goto L9c
            boolean r1 = r0.f81326r
            if (r1 == 0) goto L9a
            java.lang.String r1 = "wxa_library/webview_pf.js"
            java.lang.String r3 = zc1.h.e(r1)
            r0.R(r1, r3)
        L9a:
            r8.f81824c = r2
        L9c:
            boolean r1 = r8.f81822a
            if (r1 != 0) goto Lac
            java.lang.String r1 = "wxa_library/android-webview.js"
            java.lang.String r3 = zc1.h.e(r1)
            r0.R(r1, r3)
            r8.f81822a = r2
        Lac:
            boolean r1 = r8.f81823b
            if (r1 != 0) goto Lbf
            com.tencent.mm.plugin.appbrand.page.bb r1 = r0.Q()
            java.lang.String r3 = "WAWebview.js"
            java.lang.String r1 = r1.a(r3)
            r0.R(r3, r1)
            r8.f81823b = r2
        Lbf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.page.nc.c():void");
    }
}
