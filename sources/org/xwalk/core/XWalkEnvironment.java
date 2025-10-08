package org.xwalk.core;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import cg5.b;
import cg5.e;
import com.tencent.xweb.XWebCoreContentProvider;
import com.tencent.xweb.f1;
import com.tencent.xweb.h3;
import com.tencent.xweb.t0;
import com.tencent.xweb.t1;
import eg5.k;
import eg5.n;
import gg5.a;
import gg5.b1;
import gg5.o3;
import gg5.t3;
import gg5.u0;
import gg5.w3;
import gg5.x3;
import hg5.m;
import java.io.File;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import zf5.h;
import zf5.i;
import zf5.j;

/* loaded from: classes6.dex */
public class XWalkEnvironment {

    /* renamed from: c */
    public static Context f321769c = null;

    /* renamed from: d */
    public static o3 f321770d = null;

    /* renamed from: e */
    public static String f321771e = null;

    /* renamed from: f */
    public static String f321772f = null;

    /* renamed from: g */
    public static String f321773g = null;

    /* renamed from: h */
    public static boolean f321774h = false;

    /* renamed from: i */
    public static boolean f321775i = false;

    /* renamed from: j */
    public static int f321776j = 2;

    /* renamed from: k */
    public static boolean f321777k;

    /* renamed from: o */
    public static u0 f321781o;

    /* renamed from: p */
    public static String f321782p;

    /* renamed from: a */
    public static final k f321767a = new k();

    /* renamed from: b */
    public static final b f321768b = new b();

    /* renamed from: l */
    public static final Bundle f321778l = new Bundle();
    public static boolean isTurnOnKVLog = false;

    /* renamed from: m */
    public static final Set f321779m = new HashSet();

    /* renamed from: n */
    public static final Bundle f321780n = new Bundle();

    /* renamed from: q */
    public static int f321783q = 0;

    /* renamed from: r */
    public static boolean f321784r = false;

    public static void a(String str) {
        w3.f("XWalkEnvironment", "appendAppInfo:" + str);
        ((HashSet) f321779m).add(str);
    }

    public static Context b(Context context) {
        return context instanceof Application ? context : context.getApplicationContext();
    }

    public static void c(Context context) {
        if (p()) {
            return;
        }
        q(context);
    }

    public static boolean containsAppInfo(String str) {
        w3.f("XWalkEnvironment", "containsAppInfo, strInfos:" + str);
        String[] strArrSplit = str.split("&");
        if (strArrSplit != null && strArrSplit.length != 0) {
            for (String str2 : strArrSplit) {
                if (!TextUtils.isEmpty(str2)) {
                    if (!((HashSet) f321779m).contains(str2.trim())) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static int d() {
        o3 o3Var = f321770d;
        if (o3Var == null) {
            return -1;
        }
        return o3Var.f247047a;
    }

    public static String dumpAppInfo() {
        String strJoin = TextUtils.join(";", f321779m);
        w3.f("XWalkEnvironment", "dumpAppInfo:" + strJoin);
        return strJoin;
    }

    public static synchronized boolean e() {
        if (Build.VERSION.SDK_INT < 26) {
            w3.f("XWalkEnvironment", "getEnableSandbox, disable sandbox because android version below O");
            f321784r = false;
        }
        w3.f("XWalkEnvironment", "getEnableSandbox:" + f321784r);
        return f321784r;
    }

    public static boolean f(int i16) {
        h hVarG;
        i iVarC = j.c(n(d()));
        if (iVarC == null || (hVarG = iVarC.g()) == null) {
            return false;
        }
        return hVarG.hasFeature(i16);
    }

    public static int g(String str) {
        return o3.c(str).f247047a;
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String getProcessName() {
        /*
            java.lang.String r0 = org.xwalk.core.XWalkEnvironment.f321782p
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Lb
            java.lang.String r0 = org.xwalk.core.XWalkEnvironment.f321782p
            return r0
        Lb:
            java.lang.String r0 = "processName"
            android.os.Bundle r1 = org.xwalk.core.XWalkEnvironment.f321780n
            monitor-enter(r1)
            java.lang.Object r0 = r1.get(r0)     // Catch: java.lang.Throwable -> L9a
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L9a
            if (r0 == 0) goto L1f
            java.lang.String r0 = r0.toString()
            org.xwalk.core.XWalkEnvironment.f321782p = r0
            return r0
        L1f:
            android.content.Context r0 = org.xwalk.core.XWalkEnvironment.f321769c
            int r1 = android.os.Build.VERSION.SDK_INT
            java.lang.String r2 = "ProcessUtil"
            r3 = 28
            if (r1 < r3) goto L4a
            java.lang.String r1 = "android.app.Application"
            java.lang.String r3 = "getProcessName"
            java.lang.Object r1 = gg5.k0.d(r1, r3)
            if (r1 == 0) goto L4a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "safeGetProcessName, processName:"
            r0.<init>(r3)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            gg5.w3.f(r2, r0)
            java.lang.String r0 = r1.toString()
            goto L97
        L4a:
            java.lang.String r0 = gg5.h0.a()     // Catch: java.lang.Throwable -> L4f
            goto L97
        L4f:
            if (r0 != 0) goto L52
            goto L96
        L52:
            int r1 = android.os.Process.myPid()
            java.lang.String r3 = "activity"
            java.lang.Object r0 = r0.getSystemService(r3)
            android.app.ActivityManager r0 = (android.app.ActivityManager) r0
            if (r0 == 0) goto L96
            java.util.List r0 = r0.getRunningAppProcesses()
            if (r0 == 0) goto L96
            boolean r3 = r0.isEmpty()
            if (r3 != 0) goto L96
            java.util.Iterator r0 = r0.iterator()
        L70:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L96
            java.lang.Object r3 = r0.next()
            android.app.ActivityManager$RunningAppProcessInfo r3 = (android.app.ActivityManager.RunningAppProcessInfo) r3
            int r4 = r3.pid
            if (r4 != r1) goto L70
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "getProcessNameByPid, processName:"
            r0.<init>(r1)
            java.lang.String r1 = r3.processName
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            gg5.w3.f(r2, r0)
            java.lang.String r0 = r3.processName
            goto L97
        L96:
            r0 = 0
        L97:
            org.xwalk.core.XWalkEnvironment.f321782p = r0
            return r0
        L9a:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L9a
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.xwalk.core.XWalkEnvironment.getProcessName():java.lang.String");
    }

    public static int h() {
        return g(a.b());
    }

    public static int i() {
        return g("armeabi-v7a".equalsIgnoreCase(a.b()) ? "arm64-v8a" : "armeabi-v7a");
    }

    public static int j(Context context, String str) {
        if (context == null) {
            w3.c("XWalkEnvironment", "getInstalledPluginVersion, context is null");
            return -2;
        }
        SharedPreferences sharedPreferencesE = x3.e(str);
        if (sharedPreferencesE != null) {
            return sharedPreferencesE.getInt("availableVersion", -1);
        }
        w3.c("XWalkEnvironment", "getInstalledPluginVersion, sp is null");
        return -3;
    }

    public static synchronized int k() {
        int i16 = f321783q;
        if (i16 < 0 || i16 > 2) {
            w3.g("XWalkEnvironment", "getMultiProcessType, MULTI_PROCESS_TYPE_DISABLE");
            return 0;
        }
        w3.f("XWalkEnvironment", "getMultiProcessType, multiProcessType:" + f321783q);
        return f321783q;
    }

    public static String l() {
        Context context = f321769c;
        if (context != null) {
            return context.getPackageName();
        }
        w3.c("XWalkEnvironment", "getPackageName, sApplicationContext is null");
        return "";
    }

    public static String m(String str) {
        try {
            String processName = getProcessName();
            if (processName == null) {
                processName = "";
            } else if (processName.contains(":")) {
                processName = processName.substring(processName.lastIndexOf(":") + 1).toLowerCase();
            } else if (processName.contains(".")) {
                processName = processName.substring(processName.lastIndexOf(".") + 1).toLowerCase();
            }
            if (!"tools".equalsIgnoreCase(processName) && !"mm".equalsIgnoreCase(processName) && !"support".equalsIgnoreCase(processName)) {
                if (processName.startsWith("appbrand")) {
                    w3.f("XWalkEnvironment", "getSafeModuleName, module = appbrand");
                    return "appbrand";
                }
                w3.f("XWalkEnvironment", "getSafeModuleName, unknown:" + processName + ", use defaultVal:" + str);
                return str;
            }
            w3.f("XWalkEnvironment", "getSafeModuleName, module = " + processName);
            return processName;
        } catch (Throwable th6) {
            w3.d("XWalkEnvironment", "getSafeModuleName, use defaultVal:" + str + ", error", th6);
            return str;
        }
    }

    public static f1 n(int i16) {
        boolean zP = p();
        f1 f1Var = f1.WV_KIND_NONE;
        if (!zP) {
            w3.g("XWalkEnvironment", "getWebViewKindFromVersion, not init yet, version:" + i16);
            return f1Var;
        }
        if (i16 <= 0) {
            w3.g("XWalkEnvironment", "getWebViewKindFromVersion, invalid version:" + i16);
            return f1Var;
        }
        if (t3.s(i16, "libxwebcore.so")) {
            return f1.WV_KIND_PINUS;
        }
        w3.g("XWalkEnvironment", "getWebViewKindFromVersion, version:" + i16 + ", no pinus so file exist");
        return f1Var;
    }

    public static boolean o() {
        return 2000 <= d();
    }

    public static boolean p() {
        return f321769c != null;
    }

    public static synchronized void q(Context context) {
        if (context == null) {
            w3.g("XWalkEnvironment", "init, invalid context");
            return;
        }
        if (p()) {
            w3.g("XWalkEnvironment", "init, already init");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        w3.g("XWalkEnvironment", "init start, sdkVersion:20250904, processName:" + getProcessName() + ", stack:" + Log.getStackTraceString(new Exception("please ignore this exception")));
        f321769c = b(context);
        StringBuilder sb6 = new StringBuilder("init, application context:");
        sb6.append(f321769c);
        w3.f("XWalkEnvironment", sb6.toString());
        x3.i(f321769c);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        f321770d = r();
        w3.f("XWalkEnvironment", "init, initCoreInfo costTime:" + (System.currentTimeMillis() - jCurrentTimeMillis2) + ", coreInfo:" + f321770d);
        w3.f("XWalkEnvironment", "showBuildConfigs, SHOULD_EMBED_XWEB_CORE:false, XWEB_TEST_MODE:false, FORCE_XWEB_CORE:false, NEED_TURN_OFF_DYNAMIC_CODE:false, THIRD_PARD_RELEASE:false");
        b1.f();
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        m.f();
        w3.f("XWalkEnvironment", "init, initPlugins costTime:" + (System.currentTimeMillis() - jCurrentTimeMillis3));
        com.tencent.xweb.u0 u0Var = t0.f204586a;
        u0Var.e(context);
        f321771e = "com.tencent.xweb.pinus.sdk.process.PrivilegedProcessService";
        f321772f = "com.tencent.xweb.pinus.sdk.process.SandboxedProcessService";
        t1.i();
        synchronized (h3.class) {
            SharedPreferences sharedPreferencesD = x3.d();
            if (sharedPreferencesD != null && b1.c()) {
                w3.f("XWebWebViewMode", "init, remove webview mode");
                sharedPreferencesD.edit().remove("SP_KEY_WEBVIEW_MODE_FOR_MM").apply();
            }
        }
        if (b1.c()) {
            w3.f("XWebRemoteDebugHandler", "reset remote debug started to false");
            u0Var.l(false);
        }
        n.b(f321769c, f321767a);
        e.b(f321769c, f321768b);
        XWebCoreContentProvider.d();
        w3.g("XWalkEnvironment", "init end, processName:" + getProcessName() + ", costTime:" + (System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public static o3 r() {
        SharedPreferences sharedPreferencesH;
        SharedPreferences sharedPreferencesH2 = x3.h("xweb_using_core_version");
        if (sharedPreferencesH2 != null && l().equalsIgnoreCase(getProcessName())) {
            w3.f("XWebCoreInfo", "reset using core version in main process");
            sharedPreferencesH2.edit().clear().apply();
        }
        String strB = a.b();
        o3 o3VarC = o3.c(strB);
        int i16 = o3VarC.f247047a;
        if (i16 > 0) {
            File file = new File(t3.b(i16));
            if (!(file.exists() && file.isFile())) {
                w3.f("XWalkEnvironment", "initCoreVersionInfo, no apk in version(" + o3VarC.f247047a + ") dir");
                o3VarC = new o3(-1, null, strB);
                o3.e(o3VarC.f247047a, o3VarC.f247048b, o3VarC.f247049c);
            }
        }
        int i17 = o3VarC.f247047a;
        if (i17 > 0 && t3.s(i17, "libxwalkcore.so")) {
            w3.f("XWalkEnvironment", "initCoreVersionInfo, xwalk core version(" + o3VarC.f247047a + ") no longer support");
            o3VarC = new o3(-1, null, strB);
            o3.e(o3VarC.f247047a, o3VarC.f247048b, o3VarC.f247049c);
        }
        int i18 = o3VarC.f247047a;
        if (i18 > 0 && (sharedPreferencesH = x3.h("xweb_using_core_version")) != null) {
            w3.f("XWebCoreInfo", "save using core version:" + i18);
            sharedPreferencesH.edit().putBoolean("using_core_version_" + i18, true).apply();
        }
        return o3VarC;
    }

    public static void s(Context context, boolean z16) {
        if (context == null) {
            w3.g("XWalkEnvironment", "initInChildProcess, invalid context");
            return;
        }
        if (p()) {
            w3.g("XWalkEnvironment", "initInChildProcess, already init");
            return;
        }
        w3.g("XWalkEnvironment", "initInChildProcess start, sdkVersion:20250904, isIsolated:" + z16 + " stack:" + Log.getStackTraceString(new Exception("please ignore this exception")));
        f321769c = b(context);
        StringBuilder sb6 = new StringBuilder("initInChildProcess, application context:");
        sb6.append(f321769c);
        w3.g("XWalkEnvironment", sb6.toString());
        if (!z16) {
            x3.i(f321769c);
            f321770d = r();
            w3.f("XWalkEnvironment", "initInChildProcess, coreInfo:" + f321770d);
        }
        w3.g("XWalkEnvironment", "initInChildProcess end, processName:" + getProcessName());
    }

    public static boolean t() {
        return o() && f(2020);
    }

    public static void u(Locale locale) {
        if (locale == null) {
            w3.g("XWalkEnvironment", "setLocale, customize locale not set");
            return;
        }
        w3.f("XWalkEnvironment", "setLocale, customize locale:" + locale.toLanguageTag());
        f321773g = locale.toLanguageTag();
    }
}
