package g11;

import android.view.View;
import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.AppBrandSplashAdWorkerReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.WeAppQualitySplashAdStruct;
import com.tencent.mm.plugin.appbrand.fc;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.report.n2;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySessionRuntime;
import com.tencent.mm.plugin.appbrand.task.v0;
import com.tencent.mm.plugin.appbrand.ui.tc;
import com.tencent.mm.plugin.appbrand.ui.uc;
import com.tencent.mm.plugin.appbrand.ui.wc;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import fk.q0;
import java.util.ArrayList;
import java.util.Collections;
import rd5.t0;
import v55.p0;

/* loaded from: classes8.dex */
public class b0 implements l0 {

    /* renamed from: b */
    public final k6 f234989b;

    /* renamed from: c */
    public com.tencent.mm.plugin.appbrand.service.c0 f234990c;

    /* renamed from: d */
    public final com.tencent.mm.plugin.appbrand.c f234991d;

    /* renamed from: f */
    public e4 f234993f;

    /* renamed from: g */
    public long f234994g;

    /* renamed from: a */
    public final p0 f234988a = new p0(new b0$$b());

    /* renamed from: e */
    public int f234992e = 9;

    /* renamed from: h */
    public long f234995h = 0;

    /* renamed from: i */
    public volatile boolean f234996i = false;

    /* renamed from: j */
    public volatile boolean f234997j = false;

    /* renamed from: k */
    public volatile boolean f234998k = false;

    /* renamed from: l */
    public volatile boolean f234999l = false;

    /* renamed from: m */
    public di5.a f235000m = null;

    public b0(k6 k6Var, com.tencent.mm.plugin.appbrand.c cVar) {
        this.f234989b = k6Var;
        this.f234991d = cVar;
    }

    public static boolean i(k6 k6Var) {
        return a0.a(k6Var).f235039t == 1;
    }

    public final void a() {
        final uc ucVarF;
        m2.j("MicroMsg.AppBrandSplashAdLogic[AppBrandSplashAd]", "checkAllFinished, isSplashAdFinished:%s, canLoadingSplashFinish:%s", Boolean.valueOf(this.f234997j), Boolean.valueOf(this.f234998k));
        if (this.f234997j && this.f234998k && (ucVarF = f()) != null) {
            m2.j("MicroMsg.AppBrandSplashAdLogic[AppBrandSplashAd]", "checkAllFinished, remove AdLoadingSplash", null);
            if (!com.tencent.mm.plugin.appbrand.utils.g0.a() && i(this.f234989b)) {
                h(new di5.a() { // from class: g11.b0$$a
                    @Override // di5.a
                    public final Object invoke() {
                        ucVarF.t();
                        return null;
                    }
                });
            } else {
                ucVarF.t();
            }
            if (this.f235000m == null) {
                m2.j("MicroMsg.AppBrandSplashAdLogic[AppBrandSplashAd]", "call splash hide listener, which is null", null);
                return;
            }
            m2.j("MicroMsg.AppBrandSplashAdLogic[AppBrandSplashAd]", "call splash hide listener", null);
            di5.a aVar = this.f235000m;
            this.f235000m = null;
            aVar.invoke();
        }
    }

    public final void b() {
        m2.j("MicroMsg.AppBrandSplashAdLogic[AppBrandSplashAd]", "checkShowAdPrepareProcessReady   isResourceReady=" + this.f234999l + " isSplashAdFinished=" + this.f234997j, null);
    }

    public void c(final boolean z16, final String str, int i16, final wc wcVar) {
        m2.j("MicroMsg.AppBrandSplashAdLogic[AppBrandSplashAd]", "closeSplashAd, source: %s, closeType: %d", str, Integer.valueOf(i16));
        int i17 = this.f234992e;
        k6 k6Var = this.f234989b;
        if (10 != i17) {
            this.f234992e = 10;
            com.tencent.mm.plugin.appbrand.report.quality.c.g(k6Var, false, i16);
        }
        k6Var.g1(new Runnable() { // from class: g11.b0$$d
            @Override // java.lang.Runnable
            public final void run() {
                uc ucVarF;
                b0 b0Var = this.f235003d;
                boolean z17 = z16;
                String str2 = str;
                wc wcVar2 = wcVar;
                b0Var.getClass();
                if (com.tencent.mm.plugin.appbrand.utils.g0.a() && b0Var.f234998k && (ucVarF = b0Var.f()) != null) {
                    View view = ucVarF.getInternalLoadingSplash().getView();
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ad/AppBrandSplashAdLogic", "hideLoadingSplashImmediately", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/appbrand/ad/AppBrandSplashAdLogic", "hideLoadingSplashImmediately", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                uc ucVarF2 = b0Var.f();
                if (ucVarF2 != null) {
                    ucVarF2.h(z17, str2, wcVar2);
                }
            }
        });
    }

    public void d() {
        m2.j("MicroMsg.AppBrandSplashAdLogic[AppBrandSplashAd]", "closeSplashAdImmediately", null);
        uc ucVarF = f();
        if (ucVarF != null) {
            ucVarF.a();
        }
        b();
        m2.j("MicroMsg.AppBrandSplashAdLogic[AppBrandSplashAd]", "onSplashAdViewContainerHideImmediately", null);
        this.f234997j = true;
        if (g() != null) {
            m2.j("MicroMsg.AppBrandSplashAdLogic[AppBrandSplashAd]", "destroyServiceAdComponentView", null);
            com.tencent.mm.plugin.appbrand.service.c0 c0VarG = g();
            r rVar = c0VarG.V;
            if (rVar != null) {
                rVar.i();
                c0VarG.V = null;
            }
        }
        a();
        boolean z16 = x8.f182599a;
        this.f234995h = System.currentTimeMillis();
        j();
    }

    public final AppBrandSplashAdWorkerReportStruct e(oh5.l lVar, AppBrandSplashAdWorkerReportStruct appBrandSplashAdWorkerReportStruct, int i16, long j16, String str) {
        appBrandSplashAdWorkerReportStruct.f52488g = ((Long) lVar.f319907d).longValue();
        appBrandSplashAdWorkerReportStruct.f52489h = ((Long) lVar.f319908e).longValue();
        appBrandSplashAdWorkerReportStruct.f52491j = i16;
        appBrandSplashAdWorkerReportStruct.f52492k = j16;
        if (str == null) {
            str = "";
        }
        appBrandSplashAdWorkerReportStruct.f52494m = appBrandSplashAdWorkerReportStruct.b("AdWorkerCreateFailErrorMsg", str, true);
        return appBrandSplashAdWorkerReportStruct;
    }

    public final uc f() {
        tc tcVar = this.f234989b.f70480s;
        if (tcVar instanceof uc) {
            return (uc) tcVar;
        }
        return null;
    }

    public final com.tencent.mm.plugin.appbrand.service.c0 g() {
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = this.f234990c;
        if (c0Var != null) {
            return c0Var;
        }
        k6 k6Var = this.f234989b;
        if (k6Var != null) {
            return (com.tencent.mm.plugin.appbrand.service.c0) k6Var.f70473p;
        }
        return null;
    }

    public void h(di5.a aVar) {
        uc ucVarF = f();
        if (ucVarF == null) {
            if (aVar != null) {
                aVar.invoke();
                m2.j("MicroMsg.AppBrandSplashAdLogic[AppBrandSplashAd]", "[hideLoadingSplash] listener invoke3", null);
                return;
            }
            return;
        }
        tc internalLoadingSplash = ucVarF.getInternalLoadingSplash();
        View view = internalLoadingSplash.getView();
        if (view == null || view.getParent() == null) {
            m2.j("MicroMsg.AppBrandSplashAdLogic[AppBrandSplashAd]", "[hideLoadingSplash] listener invoke1", null);
            if (aVar != null) {
                aVar.invoke();
            }
        }
        internalLoadingSplash.y(new c0(this, aVar));
    }

    public final void j() {
        com.tencent.mm.plugin.appbrand.service.c0 c0Var;
        m2.j("MicroMsg.AppBrandSplashAdLogic[AppBrandSplashAd]", "reportSplashAd %s", this.f234989b.f70470m);
        AppBrandSplashAdWorkerReportStruct appBrandSplashAdWorkerReportStructC = a0.c(this.f234989b);
        fl.e0 e0Var = null;
        if (appBrandSplashAdWorkerReportStructC != null) {
            appBrandSplashAdWorkerReportStructC.f52500s = this.f234988a.a() ? 1L : 0L;
            if (i(this.f234989b) && (c0Var = this.f234990c) != null && c0Var.s0() != null) {
                ve1.b bVar = this.f234990c.s0().f81075f;
                if (bVar.f381223b == null) {
                    bVar = null;
                }
                if (bVar != null) {
                    ve1.b bVar2 = this.f234990c.s0().f81075f;
                    if (bVar2.f381223b == null) {
                        bVar2 = null;
                    }
                    long j16 = bVar2.f381231j;
                    ve1.b bVar3 = this.f234990c.s0().f81075f;
                    if (bVar3.f381223b == null) {
                        bVar3 = null;
                    }
                    long j17 = bVar3.f381230i;
                    if (j16 == 0) {
                        m2.j("MicroMsg.AppBrandSplashAdLogic[AppBrandSplashAd]", "WorkerCreateEarlyTime: -2", null);
                        appBrandSplashAdWorkerReportStructC.f52501t = -2L;
                    } else if (j17 == 0) {
                        m2.j("MicroMsg.AppBrandSplashAdLogic[AppBrandSplashAd]", "WorkerCreateEarlyTime: -3", null);
                        appBrandSplashAdWorkerReportStructC.f52501t = -3L;
                    } else if (j16 < j17) {
                        m2.j("MicroMsg.AppBrandSplashAdLogic[AppBrandSplashAd]", "WorkerCreateEarlyTime: -4", null);
                        appBrandSplashAdWorkerReportStructC.f52501t = -4L;
                    } else {
                        StringBuilder sb6 = new StringBuilder("WorkerCreateEarlyTime: ");
                        long j18 = j16 - j17;
                        sb6.append(j18);
                        m2.j("MicroMsg.AppBrandSplashAdLogic[AppBrandSplashAd]", sb6.toString(), null);
                        appBrandSplashAdWorkerReportStructC.f52501t = j18;
                    }
                }
            }
        }
        k6 k6Var = this.f234989b;
        QualitySessionRuntime qualitySessionRuntimeA = com.tencent.mm.plugin.appbrand.report.quality.c.a(k6Var);
        if (qualitySessionRuntimeA != null) {
            e eVarA = a0.a(k6Var);
            WeAppQualitySplashAdStruct weAppQualitySplashAdStruct = new WeAppQualitySplashAdStruct();
            String str = qualitySessionRuntimeA.f83042d;
            weAppQualitySplashAdStruct.f59774d = weAppQualitySplashAdStruct.b("InstanceId", str, true);
            weAppQualitySplashAdStruct.f59775e = weAppQualitySplashAdStruct.b("AppId", qualitySessionRuntimeA.f83043e, true);
            weAppQualitySplashAdStruct.f59776f = qualitySessionRuntimeA.f83047i;
            int i16 = qualitySessionRuntimeA.f83044f;
            if (i16 == 1) {
                e0Var = fl.e0.release;
            } else if (i16 == 2) {
                e0Var = fl.e0.debug;
            } else if (i16 == 3) {
                e0Var = fl.e0.demo;
            }
            weAppQualitySplashAdStruct.f59777g = e0Var;
            weAppQualitySplashAdStruct.f59778h = qualitySessionRuntimeA.f83045g;
            weAppQualitySplashAdStruct.f59780j = qualitySessionRuntimeA.f83046h;
            long j19 = eVarA.f235026g;
            weAppQualitySplashAdStruct.f59781k = j19;
            long j26 = eVarA.f235029j;
            weAppQualitySplashAdStruct.f59782l = j26;
            weAppQualitySplashAdStruct.f59779i = j26 - j19;
            weAppQualitySplashAdStruct.f59783m = k6Var.f79168p2 != null ? r2.f234992e : 9;
            weAppQualitySplashAdStruct.f59784n = j19;
            weAppQualitySplashAdStruct.f59785o = j26;
            weAppQualitySplashAdStruct.f59786p = j26 - j19;
            long j27 = eVarA.f235031l;
            weAppQualitySplashAdStruct.f59787q = j27;
            long j28 = eVarA.f235032m;
            weAppQualitySplashAdStruct.f59788r = j28;
            weAppQualitySplashAdStruct.f59789s = j28 - j27;
            long j29 = eVarA.f235033n;
            weAppQualitySplashAdStruct.f59790t = j29;
            long j36 = eVarA.f235034o;
            weAppQualitySplashAdStruct.f59791u = j36;
            weAppQualitySplashAdStruct.f59792v = j36 - j29;
            weAppQualitySplashAdStruct.f59793w = d.c();
            long j37 = eVarA.f235028i;
            long j38 = eVarA.f235027h;
            weAppQualitySplashAdStruct.B = j37 - j38;
            weAppQualitySplashAdStruct.f59794x = j38;
            weAppQualitySplashAdStruct.f59795y = j38 - eVarA.f235026g;
            weAppQualitySplashAdStruct.f59796z = j37;
            weAppQualitySplashAdStruct.A = eVarA.f235029j - j37;
            weAppQualitySplashAdStruct.C = k6Var.a0() != null ? k6Var.a0().f72865d2 : -1;
            weAppQualitySplashAdStruct.D = 0L;
            weAppQualitySplashAdStruct.E = eVarA.f235030k;
            long j39 = eVarA.f235035p;
            weAppQualitySplashAdStruct.F = j39;
            long j46 = eVarA.f235036q;
            weAppQualitySplashAdStruct.G = j46;
            long j47 = eVarA.f235037r;
            weAppQualitySplashAdStruct.H = j47;
            long j48 = eVarA.f235038s;
            weAppQualitySplashAdStruct.I = j48;
            weAppQualitySplashAdStruct.f59773J = j48 - j39;
            weAppQualitySplashAdStruct.K = j47 - j46;
            weAppQualitySplashAdStruct.M = eVarA.f235024e;
            weAppQualitySplashAdStruct.L = d.c();
            weAppQualitySplashAdStruct.N = 1L;
            weAppQualitySplashAdStruct.O = k6Var.l2(false) != null ? k6Var.l2(false).i() : 0L;
            weAppQualitySplashAdStruct.P = weAppQualitySplashAdStruct.b("networkType", n2.b(a3.f181960a), true);
            weAppQualitySplashAdStruct.Q = eVarA.f235039t;
            weAppQualitySplashAdStruct.S = eVarA.f235025f;
            weAppQualitySplashAdStruct.T = eVarA.f235045z;
            weAppQualitySplashAdStruct.k();
            weAppQualitySplashAdStruct.n();
            AppBrandSplashAdWorkerReportStruct appBrandSplashAdWorkerReportStructC2 = a0.c(k6Var);
            if (appBrandSplashAdWorkerReportStructC2 != null) {
                appBrandSplashAdWorkerReportStructC2.f52486e = appBrandSplashAdWorkerReportStructC2.b("InstanceId", str, true);
                appBrandSplashAdWorkerReportStructC2.f52493l = eVarA.f235029j - eVarA.f235026g;
                appBrandSplashAdWorkerReportStructC2.f52495n = k6Var.f79168p2 != null ? r2.f234992e : 9;
                com.tencent.mm.plugin.appbrand.c cVar = k6Var.f79171s2;
                appBrandSplashAdWorkerReportStructC2.f52490i = eVarA.f235039t;
                appBrandSplashAdWorkerReportStructC2.f52502u = eVarA.f235040u;
                if (cVar != null) {
                    appBrandSplashAdWorkerReportStructC2.f52496o = cVar.f72599g;
                    appBrandSplashAdWorkerReportStructC2.f52497p = cVar.f72600h;
                }
                appBrandSplashAdWorkerReportStructC2.k();
            }
        }
        if (!i(this.f234989b) || appBrandSplashAdWorkerReportStructC == null) {
            return;
        }
        com.tencent.mm.plugin.appbrand.report.quality.c.h(1754L, 200L, appBrandSplashAdWorkerReportStructC.f52498q);
        com.tencent.mm.plugin.appbrand.report.quality.c.h(1755L, 500L, appBrandSplashAdWorkerReportStructC.f52499r);
    }

    public final void k(final int i16) {
        ve1.b bVar;
        k6 k6Var = this.f234989b;
        z zVar = a0.f234980c;
        a0 a0VarA = zVar.a(k6Var);
        if (!this.f234989b.b0()) {
            m2.j("MicroMsg.AppBrandSplashAdLogic[AppBrandSplashAd]", "sendShouldShowAdWhenLaunchIfNeed, can not show ad, reason: %d, appId:%s", Integer.valueOf(this.f234989b.f79170r2), this.f234989b.f70470m);
            this.f234992e = 0;
            return;
        }
        com.tencent.mm.plugin.appbrand.task.c0 c0VarA = com.tencent.mm.plugin.appbrand.task.q.f83951a.a(v0.c(this.f234989b.L1()));
        e eVar = a0VarA.f234983a;
        eVar.f235045z = i16;
        final AppBrandSplashAdWorkerReportStruct appBrandSplashAdWorkerReportStruct = new AppBrandSplashAdWorkerReportStruct();
        boolean z16 = x8.f182599a;
        appBrandSplashAdWorkerReportStruct.f52487f = System.currentTimeMillis();
        appBrandSplashAdWorkerReportStruct.f52485d = appBrandSplashAdWorkerReportStruct.b("Appid", this.f234989b.f70470m, true);
        k6 runtime = this.f234989b;
        kotlin.jvm.internal.o.g(runtime, "runtime");
        zVar.a(runtime).f234984b = appBrandSplashAdWorkerReportStruct;
        com.tencent.mm.plugin.appbrand.service.c0 c0VarF = i16 == 2 ? (com.tencent.mm.plugin.appbrand.service.c0) this.f234989b.f70473p : com.tencent.mm.plugin.appbrand.task.q.f(v0.c(this.f234989b.a0().k()));
        m2.j("MicroMsg.AppBrandSplashAdLogic[AppBrandSplashAd]", "sendShouldShowAdIfNeed, displayMode:%s  appId:%s, may show ad, preloadedService:%s", Integer.valueOf(i16), this.f234989b.f70470m, c0VarF);
        this.f234990c = c0VarF;
        if (c0VarF != null) {
            bVar = c0VarF.s0().f81075f;
            if (bVar.f381223b == null) {
                bVar = null;
            }
            if (bVar != null) {
                eVar.f235039t = i16 == 2 ? 3 : 2;
                m2.j("MicroMsg.AppBrandSplashAdLogic[AppBrandSplashAd]", "sendShouldShowAdWhenLaunchIfNeed, [preload] adWorker is ready", null);
            } else {
                eVar.f235039t = 4;
                m2.j("MicroMsg.AppBrandSplashAdLogic[AppBrandSplashAd]", "sendShouldShowAdWhenLaunchIfNeed, [preload] adWorker is not ready", null);
            }
        } else {
            eVar.f235039t = 1;
            m2.j("MicroMsg.AppBrandSplashAdLogic[AppBrandSplashAd]", "sendShouldShowAdWhenLaunchIfNeed, [not preload] waiting ad worker ready", null);
            bVar = null;
        }
        this.f234992e = 6;
        com.tencent.mm.plugin.appbrand.report.quality.c.f(this.f234989b);
        if (bVar == null) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            this.f234991d.d(new fc() { // from class: g11.b0$$e
                @Override // com.tencent.mm.plugin.appbrand.fc
                public final void a(com.tencent.mm.plugin.appbrand.jsruntime.c0 c0Var, oh5.l lVar, String str) {
                    AppBrandSplashAdWorkerReportStruct appBrandSplashAdWorkerReportStruct2 = appBrandSplashAdWorkerReportStruct;
                    b0 b0Var = this.f235007a;
                    b0Var.getClass();
                    long jLongValue = ((Long) lVar.f319908e).longValue() - ((Long) lVar.f319907d).longValue();
                    boolean z17 = x8.f182599a;
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    k6 k6Var2 = b0Var.f234989b;
                    e eVarA = a0.a(k6Var2);
                    if (eVarA != null) {
                        eVarA.f235025f = jCurrentTimeMillis2;
                    }
                    boolean z18 = false;
                    if (c0Var == null) {
                        m2.j("MicroMsg.AppBrandSplashAdLogic[AppBrandSplashAd]", "sendShouldShowAdWhenLaunchIfNeed, ad worker obtain fail", null);
                        b0Var.m("obtainAdWorkerFail");
                        Long l16 = -1L;
                        Long l17 = -1L;
                        appBrandSplashAdWorkerReportStruct2.f52488g = l16.longValue();
                        appBrandSplashAdWorkerReportStruct2.f52489h = l17.longValue();
                        appBrandSplashAdWorkerReportStruct2.f52491j = 0;
                        appBrandSplashAdWorkerReportStruct2.f52492k = jCurrentTimeMillis2;
                        appBrandSplashAdWorkerReportStruct2.f52494m = appBrandSplashAdWorkerReportStruct2.b("AdWorkerCreateFailErrorMsg", str == null ? "" : str, true);
                        appBrandSplashAdWorkerReportStruct2.k();
                        b0Var.f234992e = 22;
                        com.tencent.mm.plugin.appbrand.report.quality.c.f(k6Var2);
                        b0Var.d();
                        return;
                    }
                    AppBrandSplashAdWorkerReportStruct appBrandSplashAdWorkerReportStructC = a0.c(k6Var2);
                    if (appBrandSplashAdWorkerReportStructC != null) {
                        appBrandSplashAdWorkerReportStructC.f52498q = jLongValue;
                    }
                    b0Var.e(lVar, appBrandSplashAdWorkerReportStruct2, 0, jCurrentTimeMillis2, "");
                    e4 e4Var = b0Var.f234993f;
                    if (e4Var != null && e4Var.e()) {
                        z18 = true;
                    }
                    if (z18) {
                        m2.j("MicroMsg.AppBrandSplashAdLogic[AppBrandSplashAd]", "sendShouldShowAdWhenLaunchIfNeed, ad worker is ready but timeout", null);
                        com.tencent.mm.plugin.appbrand.report.quality.c.f(k6Var2);
                        return;
                    }
                    m2.j("MicroMsg.AppBrandSplashAdLogic[AppBrandSplashAd]", "sendShouldShowAdWhenLaunchIfNeed, ad worker is ready", null);
                    if (b0.i(k6Var2)) {
                        b0Var.f234990c = (com.tencent.mm.plugin.appbrand.service.c0) b0Var.f234991d.f72598f;
                    }
                    com.tencent.mm.plugin.appbrand.service.c0 c0Var2 = b0Var.f234990c;
                    int i17 = i16;
                    c0Var2.D = k6Var2;
                    c0Var2.T = true;
                    com.tencent.mm.plugin.appbrand.ad.jsapi.n nVar = new com.tencent.mm.plugin.appbrand.ad.jsapi.n();
                    nVar.f70600i = "launch";
                    nVar.f70601m = i17;
                    nVar.x(c0Var2, null, c0Var);
                    b0Var.f234992e = 8;
                    com.tencent.mm.plugin.appbrand.report.quality.c.f(k6Var2);
                }
            });
            l(i16, eVar);
            this.f234992e = 7;
            j.b(this.f234989b, c0VarA, false);
            return;
        }
        this.f234991d.f(bVar);
        l(i16, eVar);
        this.f234992e = 8;
        com.tencent.mm.plugin.appbrand.report.quality.c.f(this.f234989b);
        q0 engine = bVar.f381223b;
        kotlin.jvm.internal.o.g(engine, "engine");
        com.tencent.mm.plugin.appbrand.b bVar2 = new com.tencent.mm.plugin.appbrand.b(engine);
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = this.f234990c;
        c0Var.D = this.f234989b;
        c0Var.T = true;
        com.tencent.mm.plugin.appbrand.ad.jsapi.n nVar = new com.tencent.mm.plugin.appbrand.ad.jsapi.n();
        nVar.f70600i = "launch";
        nVar.f70601m = i16;
        nVar.x(c0Var, null, bVar2);
        e(bVar.f381224c, appBrandSplashAdWorkerReportStruct, 1, 0L, null);
        j.b(this.f234989b, c0VarA, true);
    }

    public final void l(int i16, e eVar) {
        int iC;
        boolean z16 = x8.f182599a;
        this.f234994g = System.currentTimeMillis();
        e4 e4Var = this.f234993f;
        if (e4Var != null) {
            e4Var.d();
        }
        this.f234993f = new e4("AppBrandSplashAdLogic.checkShowAdTimeoutTask#" + this.f234989b.f70470m, new d4() { // from class: g11.b0$$g
            @Override // com.tencent.mm.sdk.platformtools.d4
            public final boolean onTimerExpired() {
                final b0 b0Var = this.f235013d;
                if (b0Var.f234996i) {
                    m2.s("MicroMsg.AppBrandSplashAdLogic[AppBrandSplashAd]", "checkShowAdTimer, timer already stopped", null);
                    return false;
                }
                boolean z17 = x8.f182599a;
                m2.e("MicroMsg.AppBrandSplashAdLogic[AppBrandSplashAd]", "checkShowAdTimer timeOut, realTime:%s", Long.valueOf(System.currentTimeMillis() - b0Var.f234994g));
                if (b0Var.f234992e == 7) {
                    b0Var.f234992e = 21;
                } else {
                    b0Var.f234992e = 3;
                }
                ((t0) t0.f344539d).B(new Runnable() { // from class: g11.b0$$h
                    @Override // java.lang.Runnable
                    public final void run() {
                        b0Var.d();
                    }
                });
                e4 e4Var2 = b0Var.f234993f;
                if (e4Var2 == null) {
                    return false;
                }
                e4Var2.d();
                return false;
            }
        }, false);
        if (i16 == 2) {
            m2.j("MicroMsg.AppBrandSplashAdLogic[AppBrandSplashAd]", "RESUME SHOW", null);
            iC = d.d();
            if (iC <= 0) {
                iC = 1500;
            }
        } else if (eVar.f235039t != 2) {
            m2.j("MicroMsg.AppBrandSplashAdLogic[AppBrandSplashAd]", "NOT PRELOAD SHOW", null);
            iw1.e0 e0Var = (iw1.e0) n0.c(iw1.e0.class);
            iw1.d0 d0Var = iw1.d0.clicfg_appbrand_ad_not_preload_timeout_interval;
            this.f234989b.getClass();
            iC = ((oy1.e) e0Var).sa(d0Var, d.c());
            if (iC <= 0) {
                this.f234989b.getClass();
                iC = d.c();
            }
        } else {
            m2.j("MicroMsg.AppBrandSplashAdLogic[AppBrandSplashAd]", "PRELOAD SHOW", null);
            this.f234989b.getClass();
            iC = d.c();
        }
        eVar.f235024e = iC;
        m2.j("MicroMsg.AppBrandSplashAdLogic[AppBrandSplashAd]", "checkShowAdTimer start, timeThreshold:%s", Integer.valueOf(iC));
        this.f234996i = false;
        long j16 = iC;
        this.f234993f.c(j16, j16);
    }

    public final void m(String str) {
        if (this.f234993f != null) {
            String str2 = this.f234989b.f70470m;
            boolean z16 = x8.f182599a;
            m2.j("MicroMsg.AppBrandSplashAdLogic[AppBrandSplashAd]", "stopCheckShowAdTimeoutTick, appId:%s, reason:%s, realTime:%s", str2, str, Long.valueOf(System.currentTimeMillis() - this.f234994g));
            this.f234996i = true;
            this.f234993f.d();
            this.f234993f = null;
        }
        e4 e4Var = this.f234993f;
        if (e4Var != null) {
            e4Var.d();
        }
    }
}
