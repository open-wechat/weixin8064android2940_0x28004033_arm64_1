package com.tencent.mm.plugin.appbrand.report.quality;

import android.os.Handler;
import android.os.Parcel;
import android.text.TextUtils;
import com.eclipsesource.mmv8.V8;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.autogen.mmdata.rpt.WeAppQualityFlagsStruct;
import com.tencent.mm.autogen.mmdata.rpt.WeAppQualityJSInjectStruct;
import com.tencent.mm.autogen.mmdata.rpt.WeAppQualityLaunchJSStruct;
import com.tencent.mm.autogen.mmdata.rpt.WeAppQualitySplashShowAdStateStruct;
import com.tencent.mm.autogen.mmdata.rpt.WeAppQualitySystemResourceReadyStruct;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.appcache.ModulePkgInfo;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import com.tencent.mm.plugin.appbrand.debugger.DebuggerShell;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.launching.AppStartupPerformanceReportBundle;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.o5;
import com.tencent.mm.plugin.appbrand.page.za;
import com.tencent.mm.plugin.appbrand.report.n2;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import com.tencent.xweb.WebView;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Random;

/* loaded from: classes8.dex */
public abstract class c {

    /* renamed from: a */
    public static final h f83077a = new h();

    /* renamed from: b */
    public static final HashMap f83078b = new HashMap();

    /* renamed from: c */
    public static final b f83079c = new b();

    public static QualitySessionRuntime a(AppBrandRuntime appBrandRuntime) {
        QualitySessionRuntime qualitySessionRuntime;
        if (appBrandRuntime == null) {
            return null;
        }
        HashMap map = f83078b;
        synchronized (map) {
            qualitySessionRuntime = (QualitySessionRuntime) map.get(appBrandRuntime.f70470m);
        }
        if (qualitySessionRuntime == null || appBrandRuntime != qualitySessionRuntime.f83052p) {
            return null;
        }
        return qualitySessionRuntime;
    }

    public static QualitySessionRuntime b(String str, boolean z16) {
        QualitySessionRuntime qualitySessionRuntime;
        HashMap map = f83078b;
        synchronized (map) {
            qualitySessionRuntime = (QualitySessionRuntime) map.get(str);
        }
        if (qualitySessionRuntime == null) {
            String str2 = String.format(Locale.US, "QualitySession not open. appId=%s", str);
            if (z16) {
                String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            }
            m2.n("MicroMsg.AppBrandQualitySystem", new Throwable(), str2, new Object[0]);
        }
        return qualitySessionRuntime;
    }

    public static void c(final AppBrandSysConfigWC appBrandSysConfigWC, final QualitySessionRuntime qualitySessionRuntime, AppStartupPerformanceReportBundle appStartupPerformanceReportBundle, final k6 k6Var, long j16) {
        long jL;
        if (qualitySessionRuntime == null) {
            return;
        }
        qualitySessionRuntime.f83055s = j16;
        qualitySessionRuntime.f83059w = appStartupPerformanceReportBundle;
        fl.r0 r0Var = null;
        if (appStartupPerformanceReportBundle == null) {
            m2.e("MicroMsg.AppBrandQualitySystem", "ReportBundle == null in resourceReady", null);
        } else {
            WeAppQualitySystemResourceReadyStruct weAppQualitySystemResourceReadyStruct = new WeAppQualitySystemResourceReadyStruct();
            weAppQualitySystemResourceReadyStruct.f59881e = weAppQualitySystemResourceReadyStruct.b("AppId", qualitySessionRuntime.f83043e, true);
            weAppQualitySystemResourceReadyStruct.f59880d = weAppQualitySystemResourceReadyStruct.b("InstanceId", qualitySessionRuntime.f83042d, true);
            int i16 = qualitySessionRuntime.f83044f;
            int i17 = 3;
            if (i16 == 1) {
                r0Var = fl.r0.release;
            } else if (i16 == 2) {
                r0Var = fl.r0.debug;
            } else if (i16 == 3) {
                r0Var = fl.r0.demo;
            }
            weAppQualitySystemResourceReadyStruct.f59883g = r0Var;
            weAppQualitySystemResourceReadyStruct.f59884h = qualitySessionRuntime.f83045g;
            weAppQualitySystemResourceReadyStruct.f59886j = qualitySessionRuntime.f83046h;
            weAppQualitySystemResourceReadyStruct.f59882f = qualitySessionRuntime.f83047i;
            long j17 = qualitySessionRuntime.f83053q;
            weAppQualitySystemResourceReadyStruct.f59887k = j17;
            weAppQualitySystemResourceReadyStruct.f59888l = j16;
            weAppQualitySystemResourceReadyStruct.f59885i = j16 - j17;
            weAppQualitySystemResourceReadyStruct.f59897u = appStartupPerformanceReportBundle.f79539m;
            weAppQualitySystemResourceReadyStruct.f59898v = appStartupPerformanceReportBundle.f79541o;
            weAppQualitySystemResourceReadyStruct.f59899w = qualitySessionRuntime.f83048m;
            weAppQualitySystemResourceReadyStruct.f59900x = appStartupPerformanceReportBundle.f79546t;
            AppBrandInitConfigWC appBrandInitConfigWCA0 = k6Var.a0();
            weAppQualitySystemResourceReadyStruct.f59890n = appStartupPerformanceReportBundle.f79547u ? fl.t0.sync : fl.t0.unsync;
            weAppQualitySystemResourceReadyStruct.f59891o = appBrandInitConfigWCA0.K1 ? fl.s0.sync : fl.s0.unsync;
            weAppQualitySystemResourceReadyStruct.f59893q = k6Var.f79156d2 ? 1L : 0L;
            if (!w6.k(appBrandSysConfigWC.f258277r.pkgPath)) {
                Iterator it = appBrandSysConfigWC.f258277r.f71039g.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        jL = 0;
                        break;
                    }
                    ModulePkgInfo modulePkgInfo = (ModulePkgInfo) it.next();
                    if (w6.k(modulePkgInfo.pkgPath)) {
                        jL = w6.l(modulePkgInfo.pkgPath);
                        break;
                    }
                }
            } else {
                jL = w6.l(appBrandSysConfigWC.f258277r.pkgPath);
            }
            weAppQualitySystemResourceReadyStruct.f59889m = k6Var.f79156d2 ? jL : 0L;
            weAppQualitySystemResourceReadyStruct.f59892p = s.c();
            weAppQualitySystemResourceReadyStruct.f59896t = qualitySessionRuntime.H;
            weAppQualitySystemResourceReadyStruct.f59894r = qualitySessionRuntime.a();
            weAppQualitySystemResourceReadyStruct.f59895s = qualitySessionRuntime.f83059w.f79537h - qualitySessionRuntime.f83059w.f79536g;
            weAppQualitySystemResourceReadyStruct.f59901y = appStartupPerformanceReportBundle.f79548v ? fl.v0.sync : fl.v0.unsync;
            weAppQualitySystemResourceReadyStruct.f59902z = appStartupPerformanceReportBundle.f79543q - appStartupPerformanceReportBundle.f79542p;
            weAppQualitySystemResourceReadyStruct.C = appStartupPerformanceReportBundle.f79549w ? fl.u0.sync : fl.u0.unsync;
            weAppQualitySystemResourceReadyStruct.D = appStartupPerformanceReportBundle.f79545s - appStartupPerformanceReportBundle.f79544r;
            weAppQualitySystemResourceReadyStruct.A = qualitySessionRuntime.b();
            weAppQualitySystemResourceReadyStruct.B = weAppQualitySystemResourceReadyStruct.b("NetworkTypeStr", n2.b(a3.f181960a), true);
            if (ne.d1.b(k6Var, k6Var.X(), false)) {
                i17 = 5;
            } else if (!WebView.K0()) {
                i17 = 4;
            }
            weAppQualitySystemResourceReadyStruct.E = i17;
            weAppQualitySystemResourceReadyStruct.k();
            com.tencent.mm.plugin.appbrand.performance.m.f(weAppQualitySystemResourceReadyStruct.f59881e, "ResourcePrepare", weAppQualitySystemResourceReadyStruct.f59887k, weAppQualitySystemResourceReadyStruct.f59888l, null);
        }
        ((rd5.t0) rd5.t0.f344539d).a(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.report.quality.c$$b
            @Override // java.lang.Runnable
            public final void run() {
                QualitySessionRuntime qualitySessionRuntime2 = qualitySessionRuntime;
                k6 k6Var2 = k6Var;
                AppBrandSysConfigWC appBrandSysConfigWC2 = appBrandSysConfigWC;
                if (qualitySessionRuntime2 != c.a(k6Var2) || qualitySessionRuntime2.f83052p.q0() || qualitySessionRuntime2.A) {
                    return;
                }
                r rVar = qualitySessionRuntime2.f83062z;
                rVar.getClass();
                m2.j("MicroMsg.AppBrandRuntimeEventReporter", "AppBrandRuntimeEventReporter.mayStartDependOnClientSampleRate", null);
                int i18 = qualitySessionRuntime2.f83052p.a0().f28811x0;
                double d16 = appBrandSysConfigWC2.Y.G;
                double dNextDouble = new Random(i18 ^ System.nanoTime()).nextDouble();
                boolean z16 = DebuggerShell.f73159d;
                boolean z17 = dNextDouble <= d16 || z16;
                m2.j("MicroMsg.AppBrandRuntimeEventReporter", "shouldEnableReport() returned: [%b], localRandom = [%f] serverPercent = [%f] monkeyMode[%b]", Boolean.valueOf(z17), Double.valueOf(dNextDouble), Double.valueOf(d16), Boolean.valueOf(z16));
                if (z17) {
                    synchronized (rVar) {
                        rVar.c(qualitySessionRuntime2, appBrandSysConfigWC2.Y.H, n.Full, false);
                    }
                }
            }
        });
    }

    public static void d(com.tencent.mm.plugin.appbrand.y yVar, String str, long j16, String str2, int i16, long j17, int i17, fk.k1 k1Var) {
        e(yVar, str, j16, str2, i16, j17, i17, k1Var, str.endsWith("app-service.js") || "game.js".equals(str));
    }

    public static void e(com.tencent.mm.plugin.appbrand.y yVar, String str, long j16, String str2, int i16, long j17, int i17, fk.k1 k1Var, boolean z16) {
        int i18;
        int i19;
        String appId = yVar.getAppId();
        QualitySessionRuntime qualitySessionRuntimeB = b(appId, true);
        if (qualitySessionRuntimeB == null) {
            return;
        }
        m2.j("MicroMsg.AppBrandQualitySystem", "[QualitySystem] onUserScriptInject appId = [%s] session.runtime.hashCode = [%d] runtimeHashCode = [%d] name = [%s].", appId, Integer.valueOf(qualitySessionRuntimeB.f83052p.hashCode()), Integer.valueOf(i17), str);
        if (i17 != qualitySessionRuntimeB.f83052p.hashCode()) {
            m2.e("MicroMsg.AppBrandQualitySystem", "[QualitySystem] onUserScriptInject runtime hashCode mismatch", null);
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            return;
        }
        WeAppQualityJSInjectStruct weAppQualityJSInjectStruct = new WeAppQualityJSInjectStruct();
        weAppQualityJSInjectStruct.f59591e = weAppQualityJSInjectStruct.b("AppId", qualitySessionRuntimeB.f83043e, true);
        weAppQualityJSInjectStruct.f59590d = weAppQualityJSInjectStruct.b("InstanceId", qualitySessionRuntimeB.f83042d, true);
        weAppQualityJSInjectStruct.f59593g = qualitySessionRuntimeB.f83044f;
        weAppQualityJSInjectStruct.f59594h = qualitySessionRuntimeB.f83045g;
        weAppQualityJSInjectStruct.f59592f = qualitySessionRuntimeB.f83047i;
        weAppQualityJSInjectStruct.f59596j = qualitySessionRuntimeB.f83046h;
        weAppQualityJSInjectStruct.f59597k = j17;
        long jI = weAppQualityJSInjectStruct.i();
        weAppQualityJSInjectStruct.f59598l = jI;
        weAppQualityJSInjectStruct.f59595i = jI - weAppQualityJSInjectStruct.f59597k;
        weAppQualityJSInjectStruct.f59599m = j16;
        weAppQualityJSInjectStruct.f59600n = weAppQualityJSInjectStruct.b(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, str, true);
        com.tencent.mm.plugin.appbrand.report.j0 j0VarA = com.tencent.mm.plugin.appbrand.report.j0.a(yVar.getF139120e());
        boolean zO0 = false;
        switch (j0VarA.ordinal()) {
            case 0:
                i18 = 1;
                break;
            case 1:
                i18 = 2;
                break;
            case 2:
                i18 = 3;
                break;
            case 3:
                i18 = 4;
                break;
            case 4:
                i18 = 6;
                break;
            case 5:
                i18 = 5;
                break;
            case 6:
                i18 = 102;
                break;
            case 7:
                i18 = 103;
                break;
            case 8:
                i18 = 104;
                break;
            default:
                i18 = 0;
                break;
        }
        weAppQualityJSInjectStruct.f59601o = i18;
        weAppQualityJSInjectStruct.f59602p = (k1Var == null || (i19 = k1Var.codeCacheStatus) < 0 || i19 >= 7) ? 4L : com.tencent.mm.plugin.appbrand.jsruntime.l0.f79088v0[i19];
        if (yVar instanceof com.tencent.mm.plugin.appbrand.service.c0) {
            zO0 = ((com.tencent.mm.plugin.appbrand.service.c0) yVar).O0();
        } else if (yVar instanceof h7) {
            zO0 = ((h7) yVar).c1().O0();
        }
        weAppQualityJSInjectStruct.f59603q = zO0 ? 1L : 0L;
        weAppQualityJSInjectStruct.f59604r = k1Var != null ? k1Var.flatJSCompileCost : 0L;
        if (ym5.a.b(com.tencent.mm.plugin.appbrand.report.j0.f82807m, j0VarA)) {
            weAppQualityJSInjectStruct.f59605s = weAppQualityJSInjectStruct.b("engineVersion", V8.getV8Version(), true);
        } else if (yVar.getF139120e() instanceof za) {
            weAppQualityJSInjectStruct.f59605s = weAppQualityJSInjectStruct.b("engineVersion", f83077a.d() + "", true);
        }
        weAppQualityJSInjectStruct.f59606t = weAppQualityJSInjectStruct.b("pluginAppid", str2, true);
        weAppQualityJSInjectStruct.f59607u = weAppQualityJSInjectStruct.b("pluginVersion", String.valueOf(i16), true);
        weAppQualityJSInjectStruct.k();
        if (yVar instanceof t8) {
            k61.c cVar = new k61.c();
            cVar.f286591a = "evaluateJavaScript";
            cVar.f286592b = weAppQualityJSInjectStruct.f59597k;
            cVar.f286593c = weAppQualityJSInjectStruct.f59598l;
            cVar.b(DownloadInfo.FILENAME, weAppQualityJSInjectStruct.f59600n);
            cVar.b("size", Long.valueOf(weAppQualityJSInjectStruct.f59599m));
            cVar.a((t8) yVar);
        }
        f fVar = qualitySessionRuntimeB.f83061y;
        if (fVar.f83103a || !z16) {
            return;
        }
        fVar.f83103a = true;
        qualitySessionRuntimeB.f83056t = System.currentTimeMillis();
        k6 k6Var = qualitySessionRuntimeB.f83052p;
        WeAppQualityLaunchJSStruct weAppQualityLaunchJSStruct = new WeAppQualityLaunchJSStruct();
        QualitySessionRuntime qualitySessionRuntimeB2 = b(appId, true);
        if (qualitySessionRuntimeB2 == null) {
            return;
        }
        weAppQualityLaunchJSStruct.f59609e = weAppQualityLaunchJSStruct.b("AppId", qualitySessionRuntimeB2.f83043e, true);
        weAppQualityLaunchJSStruct.f59608d = weAppQualityLaunchJSStruct.b("InstanceId", qualitySessionRuntimeB2.f83042d, true);
        int i26 = qualitySessionRuntimeB2.f83044f;
        weAppQualityLaunchJSStruct.f59611g = i26 != 1 ? i26 != 2 ? i26 != 3 ? null : fl.x.demo : fl.x.debug : fl.x.release;
        weAppQualityLaunchJSStruct.f59612h = qualitySessionRuntimeB2.f83045g;
        weAppQualityLaunchJSStruct.f59610f = qualitySessionRuntimeB2.f83047i;
        weAppQualityLaunchJSStruct.f59614j = qualitySessionRuntimeB2.f83046h;
        weAppQualityLaunchJSStruct.f59615k = qualitySessionRuntimeB2.f83053q;
        long jI2 = weAppQualityLaunchJSStruct.i();
        weAppQualityLaunchJSStruct.f59616l = jI2;
        weAppQualityLaunchJSStruct.f59613i = jI2 - qualitySessionRuntimeB2.f83053q;
        weAppQualityLaunchJSStruct.f59617m = weAppQualityLaunchJSStruct.b(ConstantsKinda.INTENT_LITEAPP_PATH, eo.r0.a(k6Var.X()), true);
        weAppQualityLaunchJSStruct.f59618n = k6Var.f79156d2 ? 1L : 0L;
        if (qualitySessionRuntimeB2.f83059w != null) {
            weAppQualityLaunchJSStruct.f59619o = qualitySessionRuntimeB2.f83059w.a() ? 1L : 0L;
        } else {
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        weAppQualityLaunchJSStruct.f59620p = qualitySessionRuntimeB2.a();
        weAppQualityLaunchJSStruct.f59621q = weAppQualityLaunchJSStruct.b("networkType", n2.b(a3.f181960a), true);
        weAppQualityLaunchJSStruct.f59622r = qualitySessionRuntimeB2.H;
        weAppQualityLaunchJSStruct.f59623s = qualitySessionRuntimeB2.b();
        weAppQualityLaunchJSStruct.f59624t = ((o5) k6Var.b(o5.class)).a() ? 1L : 2L;
        weAppQualityLaunchJSStruct.k();
        com.tencent.mm.plugin.appbrand.performance.m.f(appId, "StartupToJsInject", weAppQualityLaunchJSStruct.f59615k, weAppQualityLaunchJSStruct.f59616l, null);
    }

    public static void f(k6 k6Var) {
        g(k6Var, false, 0L);
    }

    public static void g(k6 k6Var, boolean z16, long j16) {
        WeAppQualitySplashShowAdStateStruct weAppQualitySplashShowAdStateStruct = new WeAppQualitySplashShowAdStateStruct();
        weAppQualitySplashShowAdStateStruct.f59797d = weAppQualitySplashShowAdStateStruct.b("AppId", k6Var.f70470m, true);
        weAppQualitySplashShowAdStateStruct.f59798e = weAppQualitySplashShowAdStateStruct.b("InstanceId", k6Var.a0().f28808w, true);
        weAppQualitySplashShowAdStateStruct.f59799f = k6Var.a0().f28816z + 1000;
        weAppQualitySplashShowAdStateStruct.f59801h = System.currentTimeMillis();
        weAppQualitySplashShowAdStateStruct.f59802i = k6Var.f79168p2 != null ? r1.f234992e : 9;
        weAppQualitySplashShowAdStateStruct.f59803j = z16 ? 1L : 0L;
        weAppQualitySplashShowAdStateStruct.f59804k = j16;
        if (g11.a0.a(k6Var) != null) {
            weAppQualitySplashShowAdStateStruct.f59800g = r4.f235045z;
            weAppQualitySplashShowAdStateStruct.f59805l = r4.f235039t;
        }
        m2.j("MicroMsg.AppBrandQualitySystem", "reportSplashAdShowAdState, instanceId: %s, showAdState: %d, appOpenMode: %d, preloadStatus: %d, isExitMidway: %b", weAppQualitySplashShowAdStateStruct.f59798e, Long.valueOf(weAppQualitySplashShowAdStateStruct.f59802i), Long.valueOf(weAppQualitySplashShowAdStateStruct.f59800g), Long.valueOf(weAppQualitySplashShowAdStateStruct.f59805l), Boolean.valueOf(z16));
        weAppQualitySplashShowAdStateStruct.k();
    }

    public static void h(long j16, long j17, long j18) {
        if (j18 < j17) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(j16, 1L, 1L);
            return;
        }
        if (j18 < 2 * j17) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(j16, 2L, 1L);
            return;
        }
        if (j18 < 3 * j17) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(j16, 3L, 1L);
            return;
        }
        if (j18 < 4 * j17) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(j16, 4L, 1L);
            return;
        }
        if (j18 < 5 * j17) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(j16, 5L, 1L);
            return;
        }
        if (j18 < 6 * j17) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(j16, 6L, 1L);
            return;
        }
        if (j18 < 7 * j17) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(j16, 7L, 1L);
            return;
        }
        if (j18 < 8 * j17) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(j16, 8L, 1L);
            return;
        }
        if (j18 < 9 * j17) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(j16, 9L, 1L);
        } else if (j18 < 10 * j17) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(j16, 10L, 1L);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(j16, 11L, 1L);
        }
    }

    public static void i(final k6 k6Var) {
        m2.j("MicroMsg.AppBrandQualitySystem", "[QualitySystem] startSession appId = [%s] runtime.hashCode = [%d]", k6Var.f70470m, Integer.valueOf(k6Var.hashCode()));
        QualitySession qualitySession = k6Var.a0().f72862a2;
        if (qualitySession == null) {
            m2.e("MicroMsg.AppBrandQualitySystem", "startSession with NULL qualityReportSession in InitConfig", null);
            qualitySession = new QualitySession(com.tencent.mm.plugin.appbrand.utils.t.a(k6Var.a0().f28811x0), k6Var.a0(), k6Var.H1(), 0L);
            k6Var.a0().f72862a2 = qualitySession;
        }
        Parcel parcelObtain = Parcel.obtain();
        kotlin.jvm.internal.o.f(parcelObtain, "obtain(...)");
        parcelObtain.setDataPosition(0);
        qualitySession.writeToParcel(parcelObtain, 0);
        parcelObtain.setDataPosition(0);
        QualitySessionRuntime qualitySessionRuntime = new QualitySessionRuntime(parcelObtain);
        parcelObtain.recycle();
        qualitySessionRuntime.f83052p = k6Var;
        qualitySessionRuntime.A = k6Var.L1();
        qualitySessionRuntime.f83054r = System.currentTimeMillis();
        qualitySessionRuntime.f83053q = k6Var.a0().I;
        double d16 = k6Var.a0().K;
        qualitySessionRuntime.F = k6Var.a0().O1;
        b bVar = f83079c;
        String instanceId = qualitySessionRuntime.f83042d;
        bVar.getClass();
        kotlin.jvm.internal.o.g(instanceId, "instanceId");
        WeAppQualityFlagsStruct weAppQualityFlagsStruct = new WeAppQualityFlagsStruct();
        weAppQualityFlagsStruct.f59587e = weAppQualityFlagsStruct.b("flags", b.f83064a.a(), true);
        weAppQualityFlagsStruct.f59586d = weAppQualityFlagsStruct.b("instanceId", instanceId, true);
        weAppQualityFlagsStruct.k();
        ((rd5.t0) rd5.t0.f344539d).g(new d(qualitySessionRuntime));
        if (1 == k6Var.a0().f28804u) {
            qualitySessionRuntime.H = 2L;
        } else {
            qualitySessionRuntime.H = k6Var.a0().Y1 ? 0L : 1L;
        }
        HashMap map = f83078b;
        synchronized (map) {
            map.put(qualitySessionRuntime.f83043e, qualitySessionRuntime);
        }
        k6Var.I.add(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.report.quality.c$$a
            @Override // java.lang.Runnable
            public final void run() {
                QualitySessionRuntime qualitySessionRuntimeB;
                k6 k6Var2 = k6Var;
                m2.j("MicroMsg.AppBrandQualitySystem", "[QualitySystem] closeSession appId = [%s] runtime.hashCode = [%d]", k6Var2.f70470m, Integer.valueOf(k6Var2.hashCode()));
                String str = k6Var2.f70470m;
                if (TextUtils.isEmpty(str) || (qualitySessionRuntimeB = c.b(str, false)) == null || qualitySessionRuntimeB.f83052p != k6Var2) {
                    return;
                }
                r rVar = qualitySessionRuntimeB.f83062z;
                synchronized (rVar) {
                    m2.j("MicroMsg.AppBrandRuntimeEventReporter", "dl: destroyed", null);
                    rVar.f83213h = null;
                    Handler handler = rVar.f83206a;
                    if (handler != null) {
                        handler.removeCallbacks(rVar.f83207b);
                        rVar.f83206a = null;
                    }
                    com.tencent.mm.plugin.appbrand.performance.t tVar = rVar.f83216k;
                    if (tVar != null) {
                        tVar.b();
                        rVar.f83216k = null;
                    }
                    if (rVar.f83215j) {
                        rVar.f83215j = false;
                    }
                }
                HashMap map2 = c.f83078b;
                synchronized (map2) {
                    map2.put(str, null);
                }
            }
        });
    }
}
