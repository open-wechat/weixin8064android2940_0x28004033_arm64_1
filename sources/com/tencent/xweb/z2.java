package com.tencent.xweb;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import gg5.o3;
import gg5.v3;
import gg5.w3;
import gg5.x3;
import gg5.y3;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import org.json.JSONObject;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public abstract class z2 extends a3 {
    public static void A(boolean z16) {
        w3.f("XWebSdkInternal", "setWaitForXWeb:" + z16);
        a3.f204199d = z16;
    }

    public static void B(Context context, HashMap map) {
        synchronized (eg5.m0.class) {
            if (!eg5.m0.a()) {
                w3.c("XWebUpdater", "stackCheck, abort check update.");
                return;
            }
            n1 n1Var = gg5.t0.f247072c;
            if (n1Var != null) {
                n1Var.b(577L, 88L, 1L);
            }
            w3.f("XWebUpdater", "startCheck, start check runtime update");
            if (x3.f247091b == null) {
                w3.g("XWebUpdater", "saveCheckUpdateTime, init first");
            } else {
                x3.h("UPDATEINFOTAG").edit().putLong("last_check_update_time", System.currentTimeMillis()).apply();
            }
            ((eg5.h0) eg5.m0.f221258a).e(context, map);
            String str = map != null ? (String) map.get("UpdaterCheckType") : null;
            w3.f("XWebUpdater", "startCheck, check type:" + str);
            if (str == null || !(str.equals("0") || str.equals("7"))) {
                eg5.m0.b(context, map);
            } else {
                new Handler().postDelayed(new eg5.j0(context, map), 5000L);
            }
        }
    }

    public static boolean C(zf5.a aVar, ArrayList arrayList) {
        if (!WebView.f204181q) {
            w3.f("XWebSdk", "updateHttpDnsHostList, xweb core is not initialized!");
            return false;
        }
        try {
            return a3.b(aVar, arrayList);
        } catch (Throwable th6) {
            w3.c("XWebSdk", "updateHttpDnsHostList, unsupported xweb core! " + th6.getMessage());
            return false;
        }
    }

    public static void D(Locale locale) {
        zf5.g gVarA;
        try {
            XWalkEnvironment.u(locale);
            p2.c("lang", locale.toLanguageTag());
            zf5.i iVarC = zf5.j.c(WebView.getCurrentModuleWebCoreType());
            if (iVarC != null && (gVarA = iVarC.a()) != null) {
                ((v1) gVarA).e(locale);
            }
        } catch (Throwable th6) {
            w3.d("XWebSdkInternal", "updateResourceLocale, error", th6);
        }
    }

    public static void E(boolean z16, int i16, int i17, HashMap map) {
        w3.f("XWebAudioHAid", "updateAudioHAidConfig, enable: " + z16 + ", haidType: " + i16 + ", haidDevice: " + i17);
        s1.a(z16, i16, i17, map);
        Intent intent = new Intent();
        intent.setAction("com.tencent.xweb.update");
        intent.putExtra("stage", "audio_haid_config_update");
        intent.putExtra("package_name", XWalkEnvironment.l());
        intent.setPackage(XWalkEnvironment.l());
        intent.putExtra("enable", z16);
        intent.putExtra("haid_type", i16);
        intent.putExtra("haid_device", i17);
        if (map != null) {
            try {
                if (!map.isEmpty()) {
                    intent.putExtra("extra_params", new JSONObject(map).toString());
                }
            } catch (Exception e16) {
                w3.d("XWebRuntimeUpdater", "sendAudioHaidConfigBroadcast failed", e16);
            }
        }
        XWalkEnvironment.f321769c.sendBroadcast(intent);
        s1.b(z16, i16, i17, map);
    }

    public static void c(boolean z16) {
        try {
            Context context = XWalkEnvironment.f321769c;
            if (context == null) {
                w3.g("XWebSdkInternal", "clearAllWebViewCache, invalid context");
            } else {
                zf5.i iVarC = zf5.j.c(WebView.getCurrentModuleWebCoreType());
                if (iVarC != null) {
                    iVarC.f(context, z16);
                }
            }
        } catch (Throwable th6) {
            w3.d("XWebSdkInternal", "clearAllWebViewCache, error", th6);
        }
    }

    public static void d() {
        if (zf5.j.d(80034, null) == null) {
            zf5.j.d(80024, null);
            zf5.j.d(80025, null);
        }
    }

    public static boolean e() {
        return XWalkEnvironment.e();
    }

    public static int f(Context context) {
        eg5.k kVar = XWalkEnvironment.f321767a;
        return o3.b(context);
    }

    public static int g() {
        return XWalkEnvironment.k();
    }

    public static int h() {
        if (!(WebView.f204177m == f1.WV_KIND_PINUS)) {
            w3.g("XWebSdkInternal", "getRenderSandboxProcessMemory, not pinus now");
            return 0;
        }
        Object objD = zf5.j.d(80023, null);
        if (objD instanceof Integer) {
            return ((Integer) objD).intValue();
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x00f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.tencent.xweb.y2 i() {
        /*
            Method dump skipped, instructions count: 840
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.xweb.z2.i():com.tencent.xweb.y2");
    }

    public static boolean j() {
        if (WebView.getCurrentModuleWebCoreType() == f1.WV_KIND_NONE) {
            w3.f("WebView", "hasInited false, current webview type is NONE");
            return false;
        }
        zf5.i iVarC = zf5.j.c(WebView.getCurrentModuleWebCoreType());
        if (iVarC != null) {
            return iVarC.d();
        }
        w3.f("WebView", "hasInited false, current webview provider is null");
        return false;
    }

    public static boolean k(int i16) {
        Object objD = zf5.j.d(80003, new Object[]{Integer.valueOf(i16)});
        if (objD instanceof Boolean) {
            return ((Boolean) objD).booleanValue();
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean l() {
        /*
            long r0 = java.lang.System.currentTimeMillis()
            long r2 = eg5.i0.f221255b
            long r0 = r0 - r2
            long r0 = java.lang.Math.abs(r0)
            r2 = 10000(0x2710, double:4.9407E-320)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 0
            r2 = 1
            if (r0 < 0) goto L35
            boolean r0 = eg5.i0.b()
            if (r0 != 0) goto L35
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "isBusy:"
            r0.<init>(r3)
            boolean r3 = gg5.d1.f246905a
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            java.lang.String r3 = "XWebCleaner"
            gg5.w3.f(r3, r0)
            boolean r0 = gg5.d1.f246905a
            if (r0 == 0) goto L33
            goto L35
        L33:
            r0 = r1
            goto L36
        L35:
            r0 = r2
        L36:
            eg5.k0 r3 = eg5.m0.f221259b
            hg5.p r3 = (hg5.p) r3
            hg5.t r3 = r3.f261535c
            if (r3 == 0) goto L42
            boolean r3 = r3.f261550n
            r3 = r3 ^ r2
            goto L43
        L42:
            r3 = r1
        L43:
            if (r0 != 0) goto L47
            if (r3 == 0) goto L48
        L47:
            r1 = r2
        L48:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.xweb.z2.l():boolean");
    }

    public static boolean m() {
        return XWalkEnvironment.o() && XWalkEnvironment.f(1011);
    }

    public static boolean n() {
        return XWalkEnvironment.f321769c != null;
    }

    public static boolean o(Context context, String str) {
        boolean zB;
        try {
            File file = new File(str);
            if (!file.exists()) {
                w3.g("XWebSdkInternal", "loadPackageFromFileInternal, package does not exist");
                return false;
            }
            String name = file.getName();
            if ("runtime_package.zip".equals(name)) {
                zB = v3.b(context, str, "runtime_package.zip", ig5.a.ZIP, false);
            } else {
                if (!"runtime_package.7z".equals(name)) {
                    w3.g("XWebSdkInternal", "loadPackageFromFileInternal, wrong local package filename");
                    return false;
                }
                zB = v3.b(context, str, "runtime_package.7z", ig5.a.SEVEN_ZIP, false);
            }
            return zB;
        } catch (Throwable th6) {
            w3.d("XWebSdkInternal", "loadPackageFromFileInternal, error", th6);
            return false;
        }
    }

    public static boolean p(boolean z16) {
        synchronized (eg5.m0.class) {
            if (!eg5.m0.a()) {
                return false;
            }
            if (new eg5.a0().k()) {
                w3.f("XWebUpdater", "needCheckUpdate, sRuntimeUpdater ret true");
            } else {
                w3.g("XWebUpdater", "needCheckUpdate, sRuntimeUpdater ret false");
                if (!z16) {
                    return false;
                }
                if (!hg5.p.a()) {
                    w3.g("XWebUpdater", "needCheckUpdate, sPluginUpdater ret false");
                    return false;
                }
                w3.f("XWebUpdater", "needCheckUpdate, sPluginUpdater ret true");
            }
            return true;
        }
    }

    public static boolean q(String str) {
        if (!n0.b()) {
            w3.f("UrlDispatcher", "needSwitchToTools false, init failed, url:" + str);
            return false;
        }
        String strA = n0.a(str);
        if (TextUtils.isEmpty(strA)) {
            w3.c("UrlDispatcher", "needSwitchToTools false, host is empty");
            return false;
        }
        if (n0.c(strA, n0.f204330a)) {
            w3.f("UrlDispatcher", "needSwitchToTools true, host in whitelist, host:" + strA);
            dg5.r.a(strA, 1);
            return true;
        }
        w3.f("UrlDispatcher", "needSwitchToTools false, host:" + strA + ", url:" + str);
        return false;
    }

    public static boolean r(String str) {
        if (!n0.b()) {
            w3.f("UrlDispatcher", "needUseXWeb true, init failed, url:" + str);
            return true;
        }
        String strA = n0.a(str);
        if (TextUtils.isEmpty(strA)) {
            w3.c("UrlDispatcher", "needUseXWeb true, host is empty");
            return true;
        }
        if (n0.c(strA, n0.f204331b)) {
            w3.f("UrlDispatcher", "needUseXWeb true, host in whitelist, host:" + strA);
            dg5.r.a(strA, 2);
            return true;
        }
        if (n0.c(strA, n0.f204332c)) {
            w3.f("UrlDispatcher", "needUseXWeb false, host in blacklist, host:" + strA);
            dg5.r.a(strA, 3);
            return false;
        }
        w3.f("UrlDispatcher", "needUseXWeb true, host:" + strA + ", url:" + str);
        return true;
    }

    public static int s() {
        return gg5.f.e();
    }

    public static boolean t(boolean z16) {
        a3.f204196a = z16;
        w3.f("XWebSdkInternal", "setEnableRemoteDebug, enable:" + z16);
        if (WebView.K0()) {
            try {
                p2.d("remote-debugging", z16);
                return true;
            } catch (Exception e16) {
                w3.d("XWebSdkInternal", "setEnableRemoteDebug, xweb error:", e16);
            }
        } else if (WebView.J0()) {
            try {
                android.webkit.WebView.setWebContentsDebuggingEnabled(z16);
                return true;
            } catch (Exception e17) {
                w3.d("XWebSdkInternal", "setEnableRemoteDebug, sys error:", e17);
            }
        } else {
            w3.c("XWebSdkInternal", "setEnableRemoteDebug, webview core not init yet");
        }
        return false;
    }

    public static void u(boolean z16) {
        eg5.k kVar = XWalkEnvironment.f321767a;
        synchronized (XWalkEnvironment.class) {
            if (Build.VERSION.SDK_INT < 26) {
                w3.f("XWalkEnvironment", "setEnableSandbox, disable sandbox because android version below O");
                XWalkEnvironment.f321784r = false;
            } else {
                w3.f("XWalkEnvironment", "setEnableSandbox:" + z16);
                XWalkEnvironment.f321784r = z16;
            }
        }
    }

    public static synchronized void v(boolean z16) {
        synchronized (g2.class) {
            w3.f("XWebEmbedSetting", "setForbidDownloadCode:" + z16);
            g2.f204273a = z16;
        }
    }

    public static void w(boolean z16) {
        XWalkEnvironment.f321775i = z16;
        w3.f("XWalkEnvironment", "setForceDarkMode, forceDarkMode:" + z16);
    }

    public static void x(int i16) {
        eg5.k kVar = XWalkEnvironment.f321767a;
        synchronized (XWalkEnvironment.class) {
            w3.g("XWalkEnvironment", "setMultiProcessType, multiProcessType:" + i16);
            XWalkEnvironment.f321783q = i16;
        }
    }

    public static void y(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            try {
                if (new Date().after(new SimpleDateFormat("yyyyMMdd").parse(str2))) {
                    w3.g("XWebUpdateConfigUtil", "today is after end date, set temp update config failed");
                    return;
                }
            } catch (Throwable th6) {
                w3.d("XWebUpdateConfigUtil", "setTempUpdateConfigUrl, error", th6);
                return;
            }
        }
        y3.f247096c = str;
    }

    public static void z(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            try {
                if (new Date().after(new SimpleDateFormat("yyyyMMdd").parse(str2))) {
                    w3.g("XWebUpdateConfigUtil", "today is after end date, set temp plugin update config failed");
                    return;
                }
            } catch (Throwable th6) {
                w3.d("XWebUpdateConfigUtil", "setTempPluginConfigUrl, error", th6);
                return;
            }
        }
        y3.f247097d = str;
    }
}
