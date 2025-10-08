package com.tencent.mm.plugin.appbrand;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.MutableContextWrapper;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.luggage.sdk.config.AppBrandInitConfigLU;
import com.tencent.luggage.sdk.config.LaunchWxaAppInfoParcelized;
import com.tencent.luggage.sdk.processes.main.LuggagePopRuntimeTask;
import com.tencent.luggage.sdk.processes.main.LuggageRemoveTask;
import com.tencent.mm.R;
import com.tencent.mm.app.MMBugReportContents;
import com.tencent.mm.app.MMCrashReportContents;
import com.tencent.mm.autogen.mmdata.rpt.WALocalPubResUsageReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.WeAppQualityCloseBeforeReadyStruct;
import com.tencent.mm.autogen.mmdata.rpt.WeAppQualityFinishLoadingStruct;
import com.tencent.mm.hardcoder.WXHardCoderJNI;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.plugin.appbrand.appcache.AssetReader;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchModeParams;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.plugin.appbrand.config.WeAppHalfScreenStatusChangeListener;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaDynamicInfo$Setting;
import com.tencent.mm.plugin.appbrand.debugger.DebuggerShell;
import com.tencent.mm.plugin.appbrand.ipc.MMToClientEvent;
import com.tencent.mm.plugin.appbrand.launching.AppStartupPerformanceReportBundle;
import com.tencent.mm.plugin.appbrand.launching.WeAppOpenUICallbackIPCProxy;
import com.tencent.mm.plugin.appbrand.launching.report.AppBrandRuntimeReloadReportBundle;
import com.tencent.mm.plugin.appbrand.networking.lib_server_mode.WxAppLibServerMode;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.report.model.kv_14609;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySession;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySessionRuntime;
import com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch;
import com.tencent.mm.plugin.appbrand.task.ipc.AppBrandNotifyPauseTask;
import com.tencent.mm.plugin.appbrand.task.ipc.AppBrandRegisterTask;
import com.tencent.mm.plugin.appbrand.task.ipc.AppBrandUpdateTask;
import com.tencent.mm.plugin.appbrand.ui.AppBrandUI;
import com.tencent.mm.plugin.appbrand.widget.AppBrandGlobalNativeWidgetContainerView;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.rtmp.TXLiveConstants;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;
import wq4.d74;

/* loaded from: classes8.dex */
public class k6 extends ge.n implements com.tencent.mm.plugin.appbrand.launching.y4, je.f {
    public static final boolean W2;
    public com.tencent.mm.plugin.appbrand.page.t A2;
    public com.tencent.mm.plugin.appbrand.report.model.t0 B2;
    public IListener C2;
    public final v55.x0 D2;
    public LongSparseArray E2;
    public com.tencent.mm.plugin.appbrand.report.quality.f1 F2;
    public final Object G2;
    public volatile v61.a0 H2;
    public final com.tencent.mm.plugin.appbrand.game.preload.i[] I2;
    public final com.tencent.mm.plugin.appbrand.page.ve[] J2;
    public final com.tencent.mm.plugin.appbrand.magicbrush_frame.appbrand_host.a[] K2;
    public boolean L2;
    public w91.p M2;
    public boolean N2;
    public boolean O2;
    public final v55.n0 P2;
    public t31.b Q2;
    public final com.tencent.mm.plugin.appbrand.task.u0 R2;
    public final Queue S2;
    public nb1.o T2;
    public final v55.x0 U2;
    public final wg.f V2;
    public final v55.n0 Z1;

    /* renamed from: a2 */
    public String f79153a2;

    /* renamed from: b2 */
    public final r61.b f79154b2;

    /* renamed from: c2 */
    public volatile com.tencent.mm.plugin.appbrand.report.model.l0 f79155c2;

    /* renamed from: d2 */
    public boolean f79156d2;

    /* renamed from: e2 */
    public int f79157e2;

    /* renamed from: f2 */
    public boolean f79158f2;

    /* renamed from: g2 */
    public final List f79159g2;

    /* renamed from: h2 */
    public com.tencent.mm.sdk.platformtools.e4 f79160h2;

    /* renamed from: i2 */
    public volatile h3 f79161i2;

    /* renamed from: j2 */
    public volatile sd f79162j2;

    /* renamed from: k2 */
    public volatile ts4.a f79163k2;

    /* renamed from: l2 */
    public volatile ts4.a f79164l2;

    /* renamed from: m2 */
    public Configuration f79165m2;

    /* renamed from: n2 */
    public com.tencent.mm.plugin.appbrand.floatball.u f79166n2;

    /* renamed from: o2 */
    public fa1.j f79167o2;

    /* renamed from: p2 */
    public g11.b0 f79168p2;

    /* renamed from: q2 */
    public final v55.p0 f79169q2;

    /* renamed from: r2 */
    public int f79170r2;

    /* renamed from: s2 */
    public c f79171s2;

    /* renamed from: t2 */
    public ge.p f79172t2;

    /* renamed from: u2 */
    public final com.tencent.mm.plugin.appbrand.report.f2 f79173u2;

    /* renamed from: v2 */
    public final com.tencent.mm.plugin.appbrand.report.e2 f79174v2;

    /* renamed from: w2 */
    public final com.tencent.mm.plugin.appbrand.widget.halfscreen.j0 f79175w2;

    /* renamed from: x2 */
    public final com.tencent.mm.plugin.appbrand.widget.h f79176x2;

    /* renamed from: y2 */
    public final da f79177y2;

    /* renamed from: z2 */
    public k21.g f79178z2;

    static {
        boolean z16 = true;
        if (!j21.f.f276189b.getAndSet(true)) {
            MMCrashReportContents.S.f(j21.d.f276186d);
            MMBugReportContents.f50582k.f50793v.f(j21.e.f276187d);
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (!vs4.c.a() && !DebuggerShell.f73159d && !tq4.lf.f366630k && !tq4.lf.f366631l) {
            z16 = false;
        }
        W2 = z16;
    }

    public k6(AppBrandRuntimeContainerWC appBrandRuntimeContainerWC) {
        super((xb) appBrandRuntimeContainerWC);
        this.Z1 = new v55.n0(new k6$$a());
        this.f79153a2 = "";
        this.f79154b2 = new r61.b();
        this.f79157e2 = 0;
        this.f79159g2 = new LinkedList();
        this.f79160h2 = null;
        this.f79169q2 = new v55.p0(new v55.o0() { // from class: com.tencent.mm.plugin.appbrand.k6$$i
            @Override // v55.o0
            public final boolean a() {
                return k6.U1(this.f79193a);
            }
        });
        this.f79170r2 = 0;
        this.f79174v2 = new com.tencent.mm.plugin.appbrand.report.e2(this);
        this.f79175w2 = new com.tencent.mm.plugin.appbrand.widget.halfscreen.j0(this);
        this.f79176x2 = new com.tencent.mm.plugin.appbrand.widget.h(this);
        this.f79177y2 = new da(this);
        this.f79178z2 = null;
        this.D2 = new v55.x0(new v55.w0() { // from class: com.tencent.mm.plugin.appbrand.k6$$j
            @Override // v55.w0
            public final Object a() {
                boolean z16 = k6.W2;
                k6 k6Var = this.f79194a;
                k6Var.getClass();
                return new j6(k6Var);
            }
        }, null);
        this.G2 = new byte[0];
        this.I2 = new com.tencent.mm.plugin.appbrand.game.preload.i[]{null};
        this.J2 = new com.tencent.mm.plugin.appbrand.page.ve[]{null};
        this.K2 = new com.tencent.mm.plugin.appbrand.magicbrush_frame.appbrand_host.a[]{null};
        this.M2 = null;
        this.N2 = false;
        this.O2 = false;
        this.P2 = new v55.n0(new v55.m0() { // from class: com.tencent.mm.plugin.appbrand.k6$$k
            @Override // v55.m0
            public final Object a() {
                boolean z16 = k6.W2;
                k6 k6Var = this.f79195a;
                k6Var.getClass();
                return new y6(k6Var);
            }
        });
        nh5.a.g("AppBrandRuntimeWC's initial context should be AppBrandRuntimePersistentContextWrapper", this.f70463d instanceof com.tencent.mm.plugin.appbrand.ui.y6);
        this.f79173u2 = new com.tencent.mm.plugin.appbrand.report.f2();
        this.f70497z1 = W2;
        this.R2 = new l7(this);
        this.S2 = new LinkedBlockingQueue();
        this.U2 = new v55.x0(new v55.w0() { // from class: com.tencent.mm.plugin.appbrand.k6$$l
            @Override // v55.w0
            public final Object a() {
                boolean z16 = k6.W2;
                k6 k6Var = this.f79196a;
                k6Var.getClass();
                return new com.tencent.mm.plugin.appbrand.trade.d(k6Var);
            }
        }, null);
        this.V2 = new t7(this, true);
        m1(appBrandRuntimeContainerWC);
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0201  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean U1(com.tencent.mm.plugin.appbrand.k6 r14) {
        /*
            Method dump skipped, instructions count: 559
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.k6.U1(com.tencent.mm.plugin.appbrand.k6):boolean");
    }

    public static com.tencent.mm.plugin.appbrand.launching.r1 W1(k6 k6Var, j8 j8Var, w5 w5Var) {
        com.tencent.mm.plugin.appbrand.keylogger.w.g(k6Var.f70470m, KSProcessWeAppLaunch.stepPrepareResourceGroup);
        com.tencent.mm.plugin.appbrand.keylogger.w.g(k6Var.f70470m, KSProcessWeAppLaunch.stepPrepareResourceWaitForResult);
        k6Var.G.d();
        System.currentTimeMillis();
        com.tencent.mm.plugin.appbrand.launching.r1 r1Var = new com.tencent.mm.plugin.appbrand.launching.r1(k6Var.U(), k6Var);
        r1Var.f80220c = new com.tencent.mm.plugin.appbrand.launching.e1(r1Var, k6Var, new e7(k6Var, r1Var, j8Var));
        k6Var.c("before startPrepare(), task[%d]", Integer.valueOf(r1Var.hashCode()));
        r1Var.c();
        return r1Var;
    }

    public static void X1(k6 k6Var) {
        super.C0();
    }

    public static void d2(AppBrandInitConfigWC appBrandInitConfigWC) {
        try {
            com.tencent.luggage.sdk.launching.k.b(appBrandInitConfigWC.f28799p1);
            com.tencent.luggage.sdk.launching.k.b(appBrandInitConfigWC.f28797l1);
            com.tencent.luggage.sdk.launching.k.b(appBrandInitConfigWC.f28800q1);
            WeAppOpenUICallbackIPCProxy weAppOpenUICallbackIPCProxy = appBrandInitConfigWC.f72877p2;
            if (weAppOpenUICallbackIPCProxy != null) {
                com.tencent.luggage.sdk.launching.k.b(weAppOpenUICallbackIPCProxy.f79603d);
                com.tencent.luggage.sdk.launching.k.b(weAppOpenUICallbackIPCProxy.f79604e);
                com.tencent.luggage.sdk.launching.k.b(weAppOpenUICallbackIPCProxy.f79605f);
            }
            WeAppHalfScreenStatusChangeListener weAppHalfScreenStatusChangeListener = appBrandInitConfigWC.D1.f72945p;
            if (weAppHalfScreenStatusChangeListener != null) {
                ResultReceiver resultReceiver = weAppHalfScreenStatusChangeListener.f72976e;
                if (resultReceiver != null) {
                    Bundle bundle = new Bundle();
                    h21.w2[] w2VarArr = h21.w2.f258406d;
                    bundle.putInt("action", 4);
                    resultReceiver.send(0, bundle);
                }
                appBrandInitConfigWC.D1.f72945p = null;
            }
        } finally {
            appBrandInitConfigWC.f28799p1 = null;
            appBrandInitConfigWC.f28797l1 = null;
            appBrandInitConfigWC.f72877p2 = null;
        }
    }

    public void A2(Intent intent) {
        com.tencent.luggage.sdk.jsapi.component.b bVar;
        d0().getReporter().d(intent);
        if (!vn.w0.q() || (bVar = (com.tencent.luggage.sdk.jsapi.component.b) d0().getCurrentPage().getCurrentPageView()) == null) {
            return;
        }
        FrameLayout frameLayout = (FrameLayout) bVar.I.findViewById(R.id.ys);
        if ((frameLayout == null || frameLayout.getVisibility() != 0 || frameLayout.getBackground() == null) ? false : true) {
            return;
        }
        com.tencent.mm.plugin.appbrand.page.za zaVar = d0().getCurrentPage().getCurrentPageView().L;
        if (zaVar instanceof ne.s1) {
            ne.t0 t0Var = (ne.t0) zaVar.getContentView();
            if (t0Var.f310652g) {
                com.tencent.mm.sdk.platformtools.q3 q3Var = t0Var.f310654i;
                q3Var.removeCallbacks(t0Var.f310655m);
                boolean zA = com.tencent.mm.plugin.appbrand.utils.s4.a();
                Runnable runnable = t0Var.f310657o;
                if (zA) {
                    ((ne.r0) runnable).run();
                } else {
                    q3Var.post(runnable);
                }
            }
        }
    }

    @Override // ge.n, com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public da1.g B() {
        return super.B();
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public void B0(Configuration configuration) {
        super.B0(configuration);
        Configuration configuration2 = this.f79165m2;
        this.f79165m2 = new Configuration(configuration);
        this.f79172t2.onConfigurationChanged(configuration);
        com.tencent.mm.plugin.appbrand.floatball.u uVar = this.f79166n2;
        if (uVar != null) {
            uVar.getClass();
            if (configuration2 != null && configuration2.orientation != configuration.orientation) {
                uVar.c(null);
            }
        }
        com.tencent.mm.plugin.appbrand.location.b.d(this.f70470m, D1(), a0().f28806v);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "requestReportLocation from onConfigurationChanged", null);
    }

    public void B2() {
        if (q0() || this.R) {
            return;
        }
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        e1(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.k6$$p
            @Override // java.lang.Runnable
            public final void run() {
                boolean z17 = k6.W2;
                k6 k6Var = this.f79206d;
                k6Var.getClass();
                QualitySessionRuntime qualitySessionRuntimeA = com.tencent.mm.plugin.appbrand.report.quality.c.a(k6Var);
                if (qualitySessionRuntimeA == null || qualitySessionRuntimeA.f83058v > 0) {
                    return;
                }
                qualitySessionRuntimeA.f83058v = jCurrentTimeMillis;
            }
        });
        com.tencent.mm.plugin.appbrand.ui.tc tcVar = this.f70480s;
        if (tcVar != null) {
            tcVar.setCanShowHideAnimation(true);
            if (tcVar instanceof com.tencent.mm.plugin.appbrand.ui.e6) {
                ((com.tencent.mm.plugin.appbrand.ui.e6) tcVar).setLoadingIconVisibility(true);
            }
        }
        k21.g gVar = this.f79178z2;
        if (gVar != null && gVar.f285773c == k21.j.NOT_STARTED) {
            k21.c0 c0Var = (k21.c0) gVar.f285771a;
            c0Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MagicGameLoadingImpl", "[gameload] onHalfScreenDone", null);
            ((z90.n) ((aa0.r) bv4.n0.c(aa0.r.class))).da("halfScreenDone", c0Var.f285759c, "");
            gVar.f285773c = k21.j.HALF_SCREEN;
        }
        if (U() != null) {
            s35.m.b(U()).e();
        }
        if (a0().f72877p2 != null) {
            WeAppOpenUICallbackIPCProxy weAppOpenUICallbackIPCProxy = a0().f72877p2;
            weAppOpenUICallbackIPCProxy.f79603d.a(new IPCVoid());
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public com.tencent.mm.plugin.appbrand.page.g3 C() {
        Context context = this.f70463d;
        try {
            QualitySessionRuntime qualitySessionRuntimeB = com.tencent.mm.plugin.appbrand.report.quality.c.b(this.f70470m, true);
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            qualitySessionRuntimeB.G = System.currentTimeMillis();
        } catch (Throwable unused) {
        }
        com.tencent.mm.plugin.appbrand.page.l5 jVar = L1() ? new l31.j(context, this) : new com.tencent.mm.plugin.appbrand.page.l5(context, this);
        jVar.setDecorWidgetFactory(V());
        if (!L1()) {
            jVar.Z(eb1.n.f220067e, new eb1.a());
        }
        jVar.Z(eb1.n.f220066d, new eb1.b());
        if (this.f79161i2 != null) {
            h3 h3Var = this.f79161i2;
            com.tencent.mm.plugin.appbrand.page.h7 h7Var = h3Var.f73822g;
            h3Var.f73822g = null;
            if (h7Var != null) {
                if (h7Var != null && jVar.getRuntime() != null) {
                    if (h7Var.z().compareTo(jVar.getRuntime().l2(false)) != 0) {
                        throw new IllegalStateException(String.format(Locale.ENGLISH, "stashPreloadedPageView appId[%s] mismatch libReader, runtime[%s] page[%s]", jVar.getAppId(), jVar.getRuntime().l2(false).Z0(), h7Var.z().Z0()));
                    }
                    synchronized (jVar.W) {
                        ((LinkedList) jVar.W).addLast(h7Var);
                    }
                }
                if (h7Var instanceof com.tencent.mm.plugin.appbrand.page.fd) {
                    jVar.setWAAutoWebViewJs(((com.tencent.mm.plugin.appbrand.page.fd) h7Var).f81534b2);
                }
            }
        }
        return jVar;
    }

    @Override // ge.n, com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public void C0() {
        com.tencent.mm.plugin.appbrand.keylogger.w.g(this.f70470m, KSProcessWeAppLaunch.stepPrepareRuntime);
        v5 v5Var = v5.f85390a;
        if (((Boolean) ((oh5.n) v5.f85393d).getValue()).booleanValue()) {
            t0.d dVar = v5.f85394e;
            dVar.add(this);
            if (dVar.f360044f == 1) {
                ni.o oVar = ni.o.f311543n;
                if (oVar.f311550m) {
                    oVar.b(v5Var);
                }
            }
        }
        je.g.b("clearDuplicatedInstanceOnAppCreate", new w6(this));
        com.tencent.mm.plugin.appbrand.report.quality.h hVar = com.tencent.mm.plugin.appbrand.report.quality.c.f83077a;
        AppBrandInitConfigWC appBrandInitConfigWCA0 = a0();
        QualitySession qualitySession = appBrandInitConfigWCA0 != null ? appBrandInitConfigWCA0.f72862a2 : null;
        if (qualitySession != null) {
            ah0.v.J(null, new com.tencent.mm.plugin.appbrand.report.quality.k(l.c(), qualitySession, appBrandInitConfigWCA0));
        }
        l.g(this);
        com.tencent.mm.plugin.appbrand.report.quality.c.i(this);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "AppBrandRuntimeProfile|onCreate %s, scene:%d, instanceId:%s, sessionId:%s", this, Integer.valueOf(D1()), a0().f28808w, a0().f28806v);
        V0(new d8(this));
        V0(new g8(this, null));
        V0(new b8(this));
        V0(new c8(this));
        x5 x5Var = new x5(this);
        V0(x5Var);
        V0(new j8(this, x5Var));
        h3 h3Var = new h3(this);
        this.f79161i2 = h3Var;
        V0(h3Var);
        V0(new l6(this));
        if (a0().R.f73007z) {
            V0(new n6(this));
        }
        V0(new o6(this));
        V0(new k8(this, null));
        V0(new p6(this));
        if (L1()) {
            V0(new q6(this));
        }
        V0(new s6(this));
        ej.k kVarAa = ((dj.k0) ((dj.m) bv4.n0.c(dj.m.class))).aa("MagicAdMiniProgram", "rewardAD");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "MagicAdMiniProgramInstaller[%s], exptInfo: %s, this: %s", this.f70470m, kVarAa, this);
        tk0.r rVar = (tk0.r) bv4.n0.c(tk0.r.class);
        tk0.a aVar = kVarAa.f221723a ? tk0.a.f365083e : tk0.a.f365082d;
        int i16 = kVarAa.f221724b;
        t6 t6Var = new t6(this);
        tk0.a0 a0Var = (tk0.a0) rVar;
        a0Var.getClass();
        if (a0Var.f365089e.contains("MagicAdMiniProgram")) {
            s65.a1.f(new tk0.w(aVar, "MagicAdMiniProgram", i16, t6Var));
        }
        if (kVarAa.f221723a && !w2()) {
            V0(new u6(this));
        }
        wg.t.k().b(this.V2);
        com.tencent.mm.plugin.appbrand.location.b.d(this.f70470m, D1(), a0().f28806v);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "requestReportLocation from onCreate", null);
    }

    public final boolean C2(Runnable runnable) {
        boolean zContainsValue;
        boolean z16 = false;
        if (!u0()) {
            synchronized (l.f79340b) {
                zContainsValue = l.f79339a.containsValue(this);
            }
            if (!zContainsValue) {
                r11.h hVar = this.M;
                if (!(hVar == null ? false : hVar.d())) {
                    z16 = true;
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "[wxa_reload]recycleRuntime %s, recycle[%b]", toString(), Boolean.valueOf(z16));
        if (z16) {
            f2(runnable);
        }
        return z16;
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public com.tencent.mm.plugin.appbrand.widget.q D(Context context) {
        if ((((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_android_appbrand_resizable_user_custom_layout, 1) == 1) && !com.tencent.mm.plugin.appbrand.ui.c1.isBlackListing() && !t0()) {
            return super.D(context);
        }
        com.tencent.mm.plugin.appbrand.widget.q qVar = (com.tencent.mm.plugin.appbrand.widget.q) com.tencent.mm.plugin.appbrand.widget.q.f86597m.pollFirst();
        return qVar != null ? qVar : new com.tencent.mm.plugin.appbrand.widget.q(context);
    }

    @Override // ge.n, com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public void D0() throws Exception {
        boolean z16;
        boolean z17;
        View rootView;
        WeAppQualityCloseBeforeReadyStruct weAppQualityCloseBeforeReadyStruct;
        com.tencent.mm.plugin.appbrand.report.quality.r0.c(this.f70470m, 5);
        if (a0().f72877p2 != null) {
            WeAppOpenUICallbackIPCProxy weAppOpenUICallbackIPCProxy = a0().f72877p2;
            boolean z18 = U() != null && U().isFinishing();
            if (!weAppOpenUICallbackIPCProxy.f79607h) {
                weAppOpenUICallbackIPCProxy.f79604e.a(new IPCBoolean(z18));
            }
        }
        super.D0();
        MMToClientEvent.C((com.tencent.mm.plugin.appbrand.service.c0) this.f70473p);
        MMToClientEvent.D("Common_IPC_appid");
        LinkedHashMap linkedHashMap = j21.f.f276190c;
        synchronized (linkedHashMap) {
        }
        com.tencent.mm.plugin.appbrand.report.quality.h hVar = com.tencent.mm.plugin.appbrand.report.quality.c.f83077a;
        QualitySessionRuntime qualitySessionRuntimeB = com.tencent.mm.plugin.appbrand.report.quality.c.b(this.f70470m, false);
        if (qualitySessionRuntimeB != null && (weAppQualityCloseBeforeReadyStruct = qualitySessionRuntimeB.f83051J) != null) {
            weAppQualityCloseBeforeReadyStruct.f59536d = weAppQualityCloseBeforeReadyStruct.b("InstanceId", qualitySessionRuntimeB.f83042d, true);
            weAppQualityCloseBeforeReadyStruct.f59537e = weAppQualityCloseBeforeReadyStruct.b("AppId", qualitySessionRuntimeB.f83043e, true);
            weAppQualityCloseBeforeReadyStruct.f59538f = qualitySessionRuntimeB.f83047i;
            int i16 = qualitySessionRuntimeB.f83044f;
            weAppQualityCloseBeforeReadyStruct.f59539g = i16 != 1 ? i16 != 2 ? i16 != 3 ? null : fl.u.demo : fl.u.debug : fl.u.release;
            weAppQualityCloseBeforeReadyStruct.f59540h = qualitySessionRuntimeB.f83045g;
            weAppQualityCloseBeforeReadyStruct.f59542j = qualitySessionRuntimeB.f83046h;
            weAppQualityCloseBeforeReadyStruct.f59545m = weAppQualityCloseBeforeReadyStruct.b(gl.d4.COL_USERNAME, a0().f28810x, true);
            weAppQualityCloseBeforeReadyStruct.f59546n = qualitySessionRuntimeB.L ? 1L : 0L;
            weAppQualityCloseBeforeReadyStruct.f59547o = qualitySessionRuntimeB.a();
            weAppQualityCloseBeforeReadyStruct.f59548p = weAppQualityCloseBeforeReadyStruct.b("networkType", com.tencent.mm.plugin.appbrand.report.n2.b(com.tencent.mm.sdk.platformtools.a3.f181960a), true);
            weAppQualityCloseBeforeReadyStruct.f59549q = a0().K1 ? 1L : 0L;
            weAppQualityCloseBeforeReadyStruct.f59550r = qualitySessionRuntimeB.K ? 1L : 0L;
            weAppQualityCloseBeforeReadyStruct.f59543k = qualitySessionRuntimeB.f83053q;
            long jI = weAppQualityCloseBeforeReadyStruct.i();
            weAppQualityCloseBeforeReadyStruct.f59544l = jI;
            weAppQualityCloseBeforeReadyStruct.f59541i = jI - weAppQualityCloseBeforeReadyStruct.f59543k;
            weAppQualityCloseBeforeReadyStruct.f59554v = qualitySessionRuntimeB.M ? 1L : 0L;
            weAppQualityCloseBeforeReadyStruct.f59555w = qualitySessionRuntimeB.N ? 1L : 0L;
            if (qualitySessionRuntimeB.f83059w != null) {
                weAppQualityCloseBeforeReadyStruct.f59551s = 1L;
            } else {
                weAppQualityCloseBeforeReadyStruct.f59551s = 0L;
            }
            weAppQualityCloseBeforeReadyStruct.f59552t = this.f79168p2 != null ? r0.f234992e : 9;
            weAppQualityCloseBeforeReadyStruct.f59553u = g11.d.c();
            weAppQualityCloseBeforeReadyStruct.k();
            if (com.tencent.mm.sdk.platformtools.m2.g() >= 2) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandQualitySystem", "onRuntimeDestroy report 18033 " + weAppQualityCloseBeforeReadyStruct.n(), null);
            }
        }
        v5 v5Var = v5.f85390a;
        if (((Boolean) ((oh5.n) v5.f85393d).getValue()).booleanValue()) {
            v5Var.a(this);
        }
        k21.g gVar = this.f79178z2;
        if (gVar != null) {
            k21.n nVar = (k21.n) gVar.f285772b.f70480s;
            if (nVar != null) {
                ViewGroup viewGroup = (ViewGroup) nVar.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(nVar);
                }
                k6 runtime = nVar.f285791d;
                kotlin.jvm.internal.o.g(runtime, "runtime");
                com.tencent.mm.plugin.appbrand.page.l5 l5VarD0 = runtime.d0();
                View viewFindViewById = (l5VarD0 == null || (rootView = l5VarD0.getRootView()) == null) ? null : rootView.findViewById(R.id.w_);
                yc1.e eVar = viewFindViewById instanceof yc1.e ? (yc1.e) viewFindViewById : null;
                if (eVar != null) {
                    ViewGroup viewGroup2 = eVar.f433706f;
                    if (viewGroup2 != null) {
                        eVar.removeView(viewGroup2);
                    }
                    eVar.f433707g = null;
                }
                runtime.f70480s = null;
            }
            gVar.b();
        }
        if (this.f79157e2 != 0) {
            WXHardCoderJNI.getInstance().stopPerformance(WXHardCoderJNI.getInstance().getHcMiniProgramLaunchEnable(), this.f79157e2);
            this.f79157e2 = 0;
        }
        if (com.tencent.mm.plugin.appbrand.performance.m.c().booleanValue()) {
            if (this.f79160h2 != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "stopDumpTrace", null);
                this.f79160h2.d();
                this.f79160h2 = null;
            }
            String str = this.f70470m;
            HashMap map = com.tencent.mm.plugin.appbrand.performance.h.f82254a;
            com.tencent.mm.plugin.appbrand.performance.f fVar = (com.tencent.mm.plugin.appbrand.performance.f) map.get(str);
            if (fVar != null) {
                map.remove(str);
                fVar.h();
            }
            final com.tencent.mm.plugin.appbrand.performance.a aVar = (com.tencent.mm.plugin.appbrand.performance.a) b(com.tencent.mm.plugin.appbrand.performance.a.class);
            ((rd5.t0) rd5.t0.f344539d).g(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.k6$$b
                @Override // java.lang.Runnable
                public final void run() {
                    boolean z19 = k6.W2;
                    k6 k6Var = this.f79179d;
                    k6Var.getClass();
                    com.tencent.mm.plugin.appbrand.performance.h.b(k6Var, aVar);
                }
            });
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPerformanceTracer", "closeAudits", null);
            com.tencent.mm.plugin.appbrand.performance.m.f82269d = Boolean.FALSE;
        }
        if (DebuggerShell.f73159d) {
            String str2 = this.f70470m;
            String[] strArr = com.tencent.mm.plugin.appbrand.debugger.c0.f73212a;
            for (int i17 = 0; i17 < 3; i17++) {
                String str3 = str2 + "-" + strArr[i17];
                String string = com.tencent.mm.sdk.platformtools.r4.I("MicroMsg.AppBrand.ForceOpenAppNotify.TestInjectJsPath", 2, null).getString(str3, null);
                if (!TextUtils.isEmpty(string)) {
                    com.tencent.mm.vfs.w6.h(string);
                }
                com.tencent.mm.sdk.platformtools.r4.I("MicroMsg.AppBrand.ForceOpenAppNotify.TestInjectJsPath", 2, null).remove(str3);
            }
        }
        if (L1()) {
            com.tencent.mm.plugin.appbrand.game.preload.i[] iVarArr = this.I2;
            if (iVarArr[0] != null) {
                synchronized (iVarArr) {
                    com.tencent.mm.plugin.appbrand.game.preload.i iVar = this.I2[0];
                    if (iVar != null) {
                        try {
                            iVar.b();
                            this.I2[0] = null;
                        } catch (Throwable th6) {
                            this.I2[0] = null;
                            throw th6;
                        }
                    }
                }
            }
        }
        com.tencent.mm.plugin.appbrand.media.music.d dVar = com.tencent.mm.plugin.appbrand.media.music.d.f80821c;
        dVar.f80822a.clear();
        dVar.f80823b = "";
        i6.c(this.f70470m);
        com.tencent.mm.plugin.appbrand.media.record.h.a(this.f70470m);
        y2(true);
        com.tencent.mm.plugin.appbrand.page.t tVar = this.A2;
        if (tVar != null) {
            HashMap map2 = tVar.f82000c.f81978a;
            Collection collectionValues = map2.values();
            kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                ((LinkedList) it.next()).clear();
            }
            map2.clear();
        }
        l.a(this);
        com.tencent.mm.plugin.appbrand.report.model.l0 l0Var = this.f79155c2;
        if (l0Var != null) {
            l0Var.f82960h = a0().f28806v;
            l0Var.f82955c = com.tencent.mm.plugin.appbrand.report.n2.b(com.tencent.mm.sdk.platformtools.a3.f181960a);
            l0Var.f82956d = this.f70470m;
            l0Var.f82957e = i0() == null ? a0().L : i0().f258277r.pkgVersion;
            l0Var.f82958f = this.f70472o.f72851g + 1;
            l0Var.f82959g = D1();
            l0Var.f82961i = l0Var.f82954b ? 1 : 0;
            long j16 = l0Var.f82953a;
            boolean z19 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            l0Var.f82962j = SystemClock.elapsedRealtime() - j16;
            l0Var.f82963k = System.currentTimeMillis();
            l0Var.f82964l = a0().f28810x;
            QualitySessionRuntime qualitySessionRuntimeA = com.tencent.mm.plugin.appbrand.report.quality.c.a(this);
            if (qualitySessionRuntimeA == null) {
                z17 = false;
            } else {
                l0Var.f82965m = qualitySessionRuntimeA.f83045g;
                l0Var.f82966n = qualitySessionRuntimeA.f83042d;
                z17 = true;
            }
            if (z17) {
                l0Var.a();
            }
            if (vc1.d.a(this.f70470m, this.f70472o.f72851g)) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(com.tencent.mm.plugin.appbrand.jsapi.bluetooth.z.CTRL_INDEX, 51);
            }
        }
        this.f79155c2 = null;
        this.f79156d2 = false;
        if (this.f79161i2 != null) {
            h3 h3Var = this.f79161i2;
            com.tencent.mm.plugin.appbrand.service.c0 c0Var = h3Var.f73823h;
            if (c0Var != null) {
                c0Var.F();
                h3Var.f73823h = null;
            }
            com.tencent.mm.plugin.appbrand.page.h7 h7Var = h3Var.f73822g;
            if (h7Var != null) {
                h7Var.F();
                h3Var.f73822g = null;
            }
        }
        this.f79161i2 = null;
        this.f79162j2 = null;
        if (this.f79163k2 != null) {
            this.f79163k2.a();
            this.f79163k2 = null;
        }
        if (this.f79164l2 != null) {
            this.f79164l2.a();
            this.f79164l2 = null;
        }
        g11.b0 b0Var = this.f79168p2;
        if (b0Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandSplashAdLogic[AppBrandSplashAd]", "onDestroy", null);
            b0Var.m("onDestroy");
            k6 k6Var = b0Var.f234989b;
            if (k6Var.b0()) {
                int i18 = b0Var.f234992e;
                if (!(i18 == 10 || g11.m0.L3(i18))) {
                    com.tencent.mm.plugin.appbrand.report.quality.c.g(k6Var, true, 0L);
                }
            }
            this.f79168p2 = null;
        }
        md.g.b(this.f70470m);
        ((LinkedBlockingQueue) this.S2).clear();
        ((LinkedList) this.f79159g2).clear();
        IListener iListener = this.C2;
        if (iListener != null) {
            iListener.dead();
            this.C2 = null;
        }
        com.tencent.mm.plugin.appbrand.floatball.u uVar = this.f79166n2;
        if (uVar != null) {
            uVar.d();
            this.f79166n2 = null;
        }
        fa1.j jVar = this.f79167o2;
        if (jVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMultiTaskLogic", "destroy, runtime:%s", jVar.f227603b.f70470m);
            if (jVar.f227604c != null) {
                jVar.f227604c.getClass();
            }
            jVar.f227603b = null;
            this.f79167o2 = null;
        }
        this.f79154b2.a();
        c cVar = this.f79171s2;
        if (cVar != null) {
            cVar.a(this);
        }
        this.f79171s2 = null;
        this.f79169q2.b();
        this.f79170r2 = 0;
        this.f79176x2.c();
        com.tencent.mm.plugin.appbrand.widget.halfscreen.j0 j0Var = this.f79175w2;
        j0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.HalfScreenManger", "[onRuntimeDestroy] setCapsuleBarBackgroundRenderer null", null);
        j0Var.n(null);
        if (j0Var.e().c()) {
            j0Var.l();
        }
        this.D2.c();
        LongSparseArray longSparseArray = this.E2;
        if (longSparseArray != null) {
            longSparseArray.clear();
            this.E2 = null;
        }
        try {
            com.tencent.mm.plugin.appbrand.report.quality.f1 f1Var = this.F2;
            if (f1Var != null) {
                com.tencent.mm.plugin.appbrand.report.quality.b1 b1Var = f1Var.f83107d;
                if (b1Var.f83068b) {
                    kotlinx.coroutines.y0.e(b1Var.f83075i, null, 1, null);
                }
                j21.j.f276193b.remove(f1Var);
            }
            this.F2 = null;
            synchronized (this.G2) {
                try {
                    if (this.H2 != null) {
                        v61.a0 a0Var = this.H2;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.SecuritySnapshotContext", "destroy for " + a0Var.f379227a.f70470m, null);
                        a0Var.b(true);
                    }
                } finally {
                    this.H2 = null;
                }
            }
            com.tencent.mm.plugin.appbrand.magicbrush_frame.appbrand_host.a[] aVarArr = this.K2;
            if (aVarArr[0] != null) {
                synchronized (aVarArr) {
                    com.tencent.mm.plugin.appbrand.magicbrush_frame.appbrand_host.a aVar2 = this.K2[0];
                    if (aVar2 != null) {
                        try {
                            ((com.tencent.mm.plugin.appbrand.magicbrush_frame.appbrand_host.b) aVar2).a();
                            this.K2[0] = null;
                            z16 = false;
                        } catch (Throwable th7) {
                            this.K2[0] = null;
                            throw th7;
                        }
                    } else {
                        z16 = false;
                    }
                }
            } else {
                z16 = false;
            }
            com.tencent.mm.plugin.appbrand.jsapi.auth.k4.J(this.f70470m);
            ((h11.a) ((v01.m) bv4.n0.c(v01.m.class))).aa(this.f70470m);
            if (bv4.n0.c(com.tencent.mm.plugin.appbrand.complaint.s.class) != null) {
                ((com.tencent.mm.plugin.appbrand.complaint.f) ((com.tencent.mm.plugin.appbrand.complaint.s) bv4.n0.c(com.tencent.mm.plugin.appbrand.complaint.s.class))).aa();
            }
            com.tencent.mm.plugin.appbrand.appstorage.f.f71766i.a(new rj.v(a0().f28811x0).longValue(), this.f70470m);
            AppBrandGlobalNativeWidgetContainerView appBrandGlobalNativeWidgetContainerView = this.f70483t1;
            if (appBrandGlobalNativeWidgetContainerView != null) {
                d81.n.f208955p.a(appBrandGlobalNativeWidgetContainerView);
            }
            if (a0() != null) {
                String wxaLaunchInstanceId = a0().f28808w;
                if (!((wxaLaunchInstanceId == null || wxaLaunchInstanceId.length() == 0) ? true : z16)) {
                    ConcurrentHashMap concurrentHashMap = com.tencent.mm.plugin.appbrand.launching.c.f79648a;
                    kotlin.jvm.internal.o.g(wxaLaunchInstanceId, "wxaLaunchInstanceId");
                }
            }
            F2(h8.OnDestroy);
            w91.p pVar = this.M2;
            if (pVar != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MagicAdMiniProgramInstaller", "appId[" + pVar.f389899a + "], destroy", null);
                pVar.f389904f = true;
                qk0.c cVar2 = pVar.f389901c;
                if (cVar2 != null) {
                    ((uk0.m) ((ok0.t) bv4.n0.c(ok0.t.class))).fa(cVar2);
                }
                com.tencent.mm.plugin.appbrand.page.z zVar = ((v6) pVar.f389900b).f85396a.f84054b.f70485u1;
                if (zVar != null) {
                    zVar.r(3);
                }
                kotlinx.coroutines.y0.e(pVar.f389905g, null, 1, null);
                this.M2 = null;
            }
            wg.t.k().p(this.V2);
        } catch (Throwable th8) {
            this.F2 = null;
            throw th8;
        }
    }

    @Override // ge.n
    public int D1() {
        return H1().f82713f;
    }

    public final void D2(AppBrandInitConfigWC appBrandInitConfigWC, boolean z16) {
        g21.c cVar = (g21.c) i1(g21.c.class);
        if (cVar != null) {
            if (this.Z || z16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "refreshChatToolUser appBrandLaunchModeParams:%s user:%s", appBrandInitConfigWC.T1, appBrandInitConfigWC.S1);
                AppBrandLaunchModeParams appBrandLaunchModeParams = appBrandInitConfigWC.T1;
                if (!"subpackage".equals(appBrandLaunchModeParams == null ? "" : appBrandLaunchModeParams.f72893d)) {
                    AppBrandLaunchModeParams appBrandLaunchModeParams2 = appBrandInitConfigWC.T1;
                    if (!WxaLiteAppInfo.KEY_PAGE.equals(appBrandLaunchModeParams2 != null ? appBrandLaunchModeParams2.f72893d : "")) {
                        ((v41.g) cVar).b();
                        return;
                    } else if (com.tencent.mm.sdk.platformtools.x8.K0(appBrandInitConfigWC.S1)) {
                        ((v41.g) cVar).b();
                        return;
                    } else {
                        ((v41.g) cVar).e(WxaLiteAppInfo.KEY_PAGE, appBrandInitConfigWC.f28815y1, appBrandInitConfigWC.S1);
                        return;
                    }
                }
                String str = appBrandInitConfigWC.f72853i;
                if (g21.b.a(L1(), appBrandInitConfigWC.N.F, str)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "refreshChatToolUser enterPath:%s is chatTool path.", str);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "refreshChatToolUser enterPath:%s is not chatTool path, intercept", str);
                    appBrandInitConfigWC.S1 = "";
                }
                if (com.tencent.mm.sdk.platformtools.x8.K0(appBrandInitConfigWC.S1)) {
                    ((v41.g) cVar).b();
                } else {
                    ((v41.g) cVar).e("subpackage", appBrandInitConfigWC.f28815y1, appBrandInitConfigWC.S1);
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public t8 E() {
        com.tencent.mm.plugin.appbrand.service.c0 pVar;
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = null;
        if (!super.N1()) {
            if (this.f79161i2 != null) {
                h3 h3Var = this.f79161i2;
                com.tencent.mm.plugin.appbrand.service.c0 c0Var2 = h3Var.f73823h;
                h3Var.f73823h = null;
                c0Var = c0Var2;
            }
            if (c0Var != null) {
                Object[] objArr = new Object[3];
                objArr[0] = this.f70470m;
                objArr[1] = L1() ? "WAGame" : "WAService";
                QualitySessionRuntime qualitySessionRuntimeA = com.tencent.mm.plugin.appbrand.report.quality.c.a(this);
                Objects.requireNonNull(qualitySessionRuntimeA);
                objArr[2] = qualitySessionRuntimeA.D.name();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "[%s][%s] [applaunch] [preload] createService preloaded, reason=%s", objArr);
            }
            if (c0Var == null) {
                Object[] objArr2 = new Object[2];
                objArr2[0] = this.f70470m;
                objArr2[1] = L1() ? "WAGame" : "WAService";
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "[%s][%s] [applaunch] [preload] createService got no preloaded", objArr2);
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                if (DebuggerShell.f73159d && com.tencent.mm.plugin.appbrand.task.d.a()) {
                    throw new IllegalStateException("[ForcePreload] enabled, but not preload");
                }
                pVar = L1() ? new b31.p() : new com.tencent.mm.plugin.appbrand.service.c0();
            } else {
                pVar = c0Var;
            }
        } else if (L1()) {
            h3 h3Var2 = this.f79161i2;
            pVar = h3Var2.f73823h;
            h3Var2.f73823h = null;
            if (pVar == null) {
                pVar = new b31.p();
            } else {
                QualitySessionRuntime qualitySessionRuntimeA2 = com.tencent.mm.plugin.appbrand.report.quality.c.a(this);
                Objects.requireNonNull(qualitySessionRuntimeA2);
                qualitySessionRuntimeA2.D = com.tencent.mm.plugin.appbrand.report.quality.m0.PreloadOnProcessCreated;
            }
        } else {
            pVar = com.tencent.mm.plugin.appbrand.debugger.y1.f(a0().F).f73209g == 1 ? new com.tencent.mm.plugin.appbrand.service.c0() : new com.tencent.mm.plugin.appbrand.service.c0(com.tencent.mm.plugin.appbrand.debugger.v1.class);
        }
        com.tencent.mm.plugin.appbrand.profile.o oVar = pVar.L.f29073p;
        if ((oVar != null && oVar.f82602g) && com.tencent.mm.plugin.appbrand.appcache.g0.b(a0().f72851g) && !com.tencent.mm.sdk.platformtools.v9.f182561c) {
            co.a.makeText(U(), U().getString(R.string.f81), 0).show();
            O();
        }
        return pVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public void E0() {
        if (!this.N2) {
            com.tencent.mm.plugin.appbrand.jsapi.fakenative.z.d(this, com.tencent.mm.plugin.appbrand.jsapi.fakenative.h0.DetachFromStack);
        }
        super.E0();
    }

    public void E2() {
        AppBrandSysConfigWC appBrandSysConfigWCI0 = i0();
        if (appBrandSysConfigWCI0 == null) {
            return;
        }
        appBrandSysConfigWCI0.A.f28836g = true;
        IListener iListener = this.C2;
        if (iListener != null) {
            iListener.dead();
        }
        AppBrandRuntimeWC$30 appBrandRuntimeWC$30 = new AppBrandRuntimeWC$30(this, com.tencent.mm.app.b0.f50648d);
        this.C2 = appBrandRuntimeWC$30;
        appBrandRuntimeWC$30.alive();
    }

    @Override // ge.n, com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public void F0() {
        super.F0();
        com.tencent.mm.plugin.appbrand.jsapi.fakenative.c.f76161h.a(this, a0());
        D2(a0(), true);
    }

    public void F2(h8 h8Var) {
        AppBrandInitConfigWC appBrandInitConfigWCA0 = a0();
        if (appBrandInitConfigWCA0 == null) {
            return;
        }
        if (h8.OnDestroy != h8Var) {
            com.tencent.mm.sdk.platformtools.x3.h(new s7(this, appBrandInitConfigWCA0));
        } else {
            if (this.f70474p0) {
                return;
            }
            d2(appBrandInitConfigWCA0);
        }
    }

    @Override // ge.n, com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public void G0() {
        super.G0();
        if (this.f79163k2 != null) {
            this.f79163k2.a();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "[ILaunchWxaAppInfoNotify] onInitBeforeComponentsInstalled, appId[%s] mPendingPermissionUpdateTasks.size=%d", this.f70470m, Integer.valueOf(((LinkedBlockingQueue) this.S2).size()));
        while (!this.S2.isEmpty()) {
            ((Runnable) this.S2.remove()).run();
        }
        if (this.R || q0()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandRuntimeWC", "[ILaunchWxaAppInfoNotify] onInitBeforeComponentsInstalled, appId[%s], may be finish by launch", this.f70470m);
            return;
        }
        if (i0().A.f28837h) {
            z2();
        }
        com.tencent.mm.plugin.appbrand.keylogger.w.e(this.f70470m, KSProcessWeAppLaunch.stepPrepareRuntime);
        com.tencent.mm.plugin.appbrand.keylogger.w.g(this.f70470m, KSProcessWeAppLaunch.stepInitRuntimeGroup);
        com.tencent.mm.plugin.appbrand.keylogger.w.g(this.f70470m, KSProcessWeAppLaunch.stepInitRuntimeGroup_Game);
        ((rd5.t0) rd5.t0.f344539d).a(new m7(this, a0().f28808w));
        if (T(ia1.a.class, false) != null) {
            l1((ia1.a) V1(ia1.a.class), true);
        }
    }

    public final void G2() {
        if (W2) {
            try {
                Context context = this.f70463d;
                Object obj = u3.j.f369215a;
                AccessibilityManager accessibilityManager = (AccessibilityManager) u3.f.b(context, AccessibilityManager.class);
                if (accessibilityManager != null && !accessibilityManager.isTouchExplorationEnabled()) {
                    this.f70478r.setContentDescription(this.f70470m + ":" + a0().f72849e);
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public boolean H0() {
        int i16;
        int i17;
        if (!a0().f28801r1 || !com.tencent.mm.plugin.appbrand.appcache.g0.b(this.f70472o.f72851g) || (i16 = a0().f72884w2) <= (i17 = a0().L)) {
            return false;
        }
        c("onInterceptReloadOnNewConfig, return true for reloadIfExist:true, preferVersionInLaunchParams:%d, appVersion:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        k91.b bVar = k91.b.f287806m;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.RuntimeRestartHelper", "restartAppImplOnLaunchRequestedLatestVersion appId:%s", this.f70470m);
        new qe$$a(this, bVar).run();
        return true;
    }

    public void H2(boolean z16) {
        boolean z17 = this.N2;
        if (z16 == z17) {
            return;
        }
        c("setWillSwitchToNewContainer %b -> %b", Boolean.valueOf(z17), Boolean.valueOf(z16));
        this.N2 = z16;
    }

    @Override // ge.n, com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public void I0() {
        k21.g gVar;
        super.I0();
        H2(false);
        a0();
        if (k21.t.b(this)) {
            gVar = new k21.g(this);
            k(gVar.f285775e);
        } else {
            gVar = null;
        }
        this.f79178z2 = gVar;
        c2();
        AppBrandInitConfigWC appBrandInitConfigWCA0 = a0();
        if (appBrandInitConfigWCA0 != null) {
            appBrandInitConfigWCA0.f28801r1 = false;
            this.f79172t2.init(appBrandInitConfigWCA0);
        }
        c cVar = new c();
        this.f79171s2 = cVar;
        g11.b0 b0Var = new g11.b0(this, cVar);
        this.f79168p2 = b0Var;
        b0Var.k(1);
        AppBrandInitConfigWC initConfig = a0();
        com.tencent.mm.plugin.appbrand.report.f2 f2Var = this.f79173u2;
        f2Var.getClass();
        kotlin.jvm.internal.o.g(initConfig, "initConfig");
        if (initConfig.D1.c()) {
            f2Var.a(0);
            if (initConfig.M1 != com.tencent.luggage.sdk.launching.p.PRE_RENDER) {
                f2Var.a(5);
            }
        }
        f2Var.f82769b = initConfig.D1.c();
        com.tencent.mm.plugin.appbrand.widget.halfscreen.j0 j0Var = this.f79175w2;
        j0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.HalfScreenManger", "[onRuntimeLaunch]", null);
        j0Var.t();
        if (b0()) {
            if (!(this.f79168p2 != null)) {
                return;
            }
        }
        if (appBrandInitConfigWCA0 == null || !appBrandInitConfigWCA0.k() || TextUtils.isEmpty(appBrandInitConfigWCA0.f72852h) || this.f70464e == null) {
            return;
        }
        nb1.m mVarC = nb1.m.c(appBrandInitConfigWCA0.f72852h);
        nb1.n orientationHandler = k0().getOrientationHandler();
        if (mVarC == null) {
            mVarC = nb1.m.PORTRAIT;
        }
        orientationHandler.b(mVarC, null);
    }

    public final void I2() {
        if (this instanceof com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.t) {
            Class[] clsArr = {ia1.a.class, com.tencent.mm.plugin.appbrand.jsapi.file.f.class, com.tencent.mm.plugin.appbrand.utils.s3.class, r11.a.class, com.tencent.mm.plugin.appbrand.performance.a.class};
            for (int i16 = 0; i16 < 5; i16++) {
                ((m2) this.D).add(V1(clsArr[i16]));
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public void J0() {
        QualitySessionRuntime qualitySessionRuntimeB;
        AppBrandLaunchReferrer appBrandLaunchReferrer;
        AppBrandInitConfigWC appBrandInitConfigWCA0 = a0();
        if (appBrandInitConfigWCA0 != null && (appBrandLaunchReferrer = appBrandInitConfigWCA0.D) != null && appBrandLaunchReferrer.f72907t != null) {
            appBrandLaunchReferrer.f72907t = null;
        }
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.wxapp_recent_use_new, 0) == 1) {
            final Bitmap bitmapB2 = b2(false);
            ((rd5.t0) rd5.t0.f344539d).g(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.k6$$o
                @Override // java.lang.Runnable
                public final void run() {
                    k6 k6Var = this.f79204d;
                    Bitmap bitmap = bitmapB2;
                    boolean z16 = k6.W2;
                    k6Var.U();
                    String str = k6Var.f70470m;
                    rj.l lVar = com.tencent.mm.plugin.appbrand.widget.recent.c1.f86678a;
                    int i16 = uk.b.f373543a;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandTask.AppBrandTaskScreenshotBitmap", "saveScreenshotBitmap appId:%s", str);
                    if (bitmap == null || bitmap.isRecycled()) {
                        return;
                    }
                    String str2 = com.tencent.mm.plugin.appbrand.widget.recent.c1.f86679b;
                    if (!com.tencent.mm.vfs.w6.k(str2)) {
                        com.tencent.mm.vfs.w6.v(str2);
                    }
                    String strA = com.tencent.mm.plugin.appbrand.widget.recent.c1.a(str);
                    if (com.tencent.mm.sdk.platformtools.x8.K0(strA)) {
                        return;
                    }
                    com.tencent.mm.vfs.z7 z7VarA = com.tencent.mm.vfs.z7.a(strA);
                    String str3 = z7VarA.f199965f;
                    if (str3 != null) {
                        String strK = com.tencent.mm.vfs.e8.k(str3, false, false);
                        if (!str3.equals(strK)) {
                            z7VarA = new com.tencent.mm.vfs.z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                        }
                    }
                    com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
                    if (z2VarO.a()) {
                        z2VarO.f199952a.e(z2VarO.f199953b);
                    }
                    if (!com.tencent.mm.vfs.w6.k(strA)) {
                        try {
                            com.tencent.mm.sdk.platformtools.x.z0(bitmap, 50, Bitmap.CompressFormat.JPEG, strA, true);
                        } catch (Exception e16) {
                            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandTask.AppBrandTaskScreenshotBitmap", e16, "", new Object[0]);
                        }
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandTask.AppBrandTaskScreenshotBitmap", "saveScreenshotBitmap thumbPath:%s, exist:%b", strA, Boolean.valueOf(com.tencent.mm.vfs.w6.k(strA)));
                    com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(str2);
                    if (r6Var.m() && r6Var.w()) {
                        com.tencent.mm.vfs.r6[] r6VarArrE = r6Var.E();
                        int length = r6VarArrE != null ? r6VarArrE.length : 0;
                        Object[] objArr = {Integer.valueOf(length)};
                        int i17 = uk.b.f373543a;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandTask.AppBrandTaskScreenshotBitmap", "checkRemoveOldestSnapshot cache file count:%d", objArr);
                        if (r6VarArrE == null || length <= 10) {
                            return;
                        }
                        com.tencent.mm.vfs.r6 r6Var2 = r6VarArrE[0];
                        for (com.tencent.mm.vfs.r6 r6Var3 : r6VarArrE) {
                            if (r6Var3.x() && r6Var2 != null && r6Var3.y() < r6Var2.y()) {
                                r6Var2 = r6Var3;
                            }
                        }
                        if (r6Var2 != null) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandTask.AppBrandTaskScreenshotBitmap", "oldestFile deletePath:%s, delete:%b", r6Var2.o(), Boolean.valueOf(r6Var2.l()));
                        }
                    }
                }
            });
        }
        new AppBrandNotifyPauseTask(fe.e.a(this)).d();
        com.tencent.mm.plugin.appbrand.floatball.u uVar = this.f79166n2;
        if (uVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandFloatBallLogic", "pause, runtime:%s", uVar.f73714a.f70470m);
            uVar.f(new com.tencent.mm.plugin.appbrand.floatball.b0(uVar));
        }
        fa1.j jVar = this.f79167o2;
        if (jVar != null && jVar.f227603b != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMultiTaskLogic", "onRuntimePause", jVar.f227602a);
            if (jVar.f227604c != null) {
                jVar.f227604c.getClass();
            }
            jVar.f227604c = null;
        }
        t31.b bVarJ2 = j2();
        if (bVarJ2 != null) {
            bVarJ2.c();
        }
        this.f79175w2.getClass();
        com.tencent.mm.plugin.appbrand.magicbrush_frame.appbrand_host.a aVarN2 = n2();
        if (aVarN2 != null) {
            com.tencent.mm.plugin.appbrand.magicbrush_frame.appbrand_host.b bVar = (com.tencent.mm.plugin.appbrand.magicbrush_frame.appbrand_host.b) aVarN2;
            com.tencent.mm.sdk.platformtools.m2.j(bVar.f80806b, "pause", null);
            SparseArray sparseArray = bVar.f80807c;
            int i16 = 0;
            while (true) {
                if (!(i16 < sparseArray.size())) {
                    break;
                }
                int i17 = i16 + 1;
                t91.x0 x0Var = ((t91.z) ((t91.i) sparseArray.valueAt(i16))).f362734i;
                if (x0Var != null) {
                    com.tencent.mm.sdk.platformtools.m2.j(x0Var.O(), "pause", null);
                    j23.e0 e0Var = x0Var.f327887g;
                    if (e0Var != null) {
                        ((p23.r0) e0Var).r();
                    }
                }
                i16 = i17;
            }
        }
        k21.g gVar = this.f79178z2;
        if (gVar != null && gVar.f285773c.ordinal() <= 1) {
            gVar.f285772b.O();
        }
        w91.p pVar = this.M2;
        if (pVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MagicAdMiniProgramInstaller", "appId[" + pVar.f389899a + "], pause", null);
            qk0.c cVar = pVar.f389901c;
            if (cVar != null) {
                uk0.m mVar = (uk0.m) ((ok0.t) bv4.n0.c(ok0.t.class));
                mVar.getClass();
                pk0.c0 c0VarMa = mVar.ma(cVar, null);
                if (c0VarMa != null) {
                    com.tencent.mm.sdk.platformtools.m2.j(c0VarMa.f327863y, "pauseBiz", null);
                    Iterator it = c0VarMa.B.values().iterator();
                    while (it.hasNext()) {
                        ((pk0.f0) it.next()).e();
                    }
                    k23.f fVar = c0VarMa.f327896s;
                    if (fVar == null) {
                        kotlin.jvm.internal.o.o("autoPauseExt");
                        throw null;
                    }
                    s65.a1.f(new com.tencent.mm.plugin.magicbrush.t4((com.tencent.mm.plugin.magicbrush.x4) fVar));
                }
            }
        }
        String str = this.f70470m;
        synchronized (com.tencent.mm.plugin.appbrand.location.b.f80614b) {
            com.tencent.mm.plugin.appbrand.location.b.f80613a.put(str, Boolean.FALSE);
        }
        com.tencent.mm.plugin.appbrand.report.quality.h hVar = com.tencent.mm.plugin.appbrand.report.quality.c.f83077a;
        String str2 = this.f70470m;
        if (TextUtils.isEmpty(str2) || (qualitySessionRuntimeB = com.tencent.mm.plugin.appbrand.report.quality.c.b(str2, false)) == null || qualitySessionRuntimeB.f83052p != this) {
            return;
        }
        qualitySessionRuntimeB.f83062z.f83214i = false;
    }

    @Override // ge.n
    public WxAppLibServerMode J1() {
        return this.P1;
    }

    public void J2() {
        if (com.tencent.mm.plugin.appbrand.performance.m.c().booleanValue()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "start AuditsTrace", null);
            int i16 = com.tencent.mm.plugin.appbrand.performance.k.f82258b;
            String str = this.f70470m;
            HashMap map = com.tencent.mm.plugin.appbrand.performance.h.f82254a;
            com.tencent.mm.plugin.appbrand.performance.f jVar = (com.tencent.mm.plugin.appbrand.performance.f) map.get(str);
            if (!(jVar instanceof com.tencent.mm.plugin.appbrand.performance.j)) {
                if (jVar != null) {
                    jVar.h();
                }
                jVar = new com.tencent.mm.plugin.appbrand.performance.j(this);
                map.put(str, jVar);
            }
            jVar.g();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "startDumpTrace", null);
            com.tencent.mm.sdk.platformtools.e4 e4Var = this.f79160h2;
            if (e4Var == null) {
                this.f79160h2 = new com.tencent.mm.sdk.platformtools.e4(com.tencent.mm.plugin.appbrand.performance.i.INST.h().getLooper(), (com.tencent.mm.sdk.platformtools.d4) new k7(this, (com.tencent.mm.plugin.appbrand.performance.a) b(com.tencent.mm.plugin.appbrand.performance.a.class)), true);
            } else {
                e4Var.d();
            }
            this.f79160h2.c(1000L, 1000L);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public void K0() {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1761, 20);
        com.tencent.mm.plugin.appbrand.report.s0.i(this.f70470m, A1(), this.f70472o.f72851g, 1761, 20, 1);
        super.K0();
    }

    public final void K2() {
        new AppBrandUpdateTask(this, l2(false)).d();
        k21.g gVar = this.f79178z2;
        if (gVar != null) {
            gVar.d();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public void L0() {
        k21.n nVar;
        c("onPostInit", new Object[0]);
        MMToClientEvent.z((com.tencent.mm.plugin.appbrand.service.c0) this.f70473p);
        MMToClientEvent.A("Common_IPC_appid");
        ((com.tencent.mm.plugin.appbrand.report.a3) com.tencent.mm.plugin.appbrand.report.z2.f83342a.invoke()).b(this.f70470m, D1());
        if (((com.tencent.mm.plugin.appbrand.service.c0) this.f70473p).z().compareTo(l2(false)) != 0) {
            throw new IllegalStateException(String.format(Locale.ENGLISH, "onPostInit appId[%s] mismatch libReader, self[%s] service[%s]", this.f70470m, l2(false).Z0(), ((com.tencent.mm.plugin.appbrand.service.c0) this.f70473p).z().Z0()));
        }
        AppBrandInitConfigWC initConfig = a0();
        com.tencent.mm.plugin.appbrand.performance.m.e(this.f70470m, "Native", "ActivityCreate", "X", a0().I, System.currentTimeMillis(), null);
        com.tencent.mm.plugin.appbrand.report.f2 f2Var = this.f79173u2;
        f2Var.getClass();
        kotlin.jvm.internal.o.g(initConfig, "initConfig");
        if (!f2Var.f82768a && initConfig.M1 == com.tencent.luggage.sdk.launching.p.PRE_RENDER) {
            f2Var.f82768a = true;
        }
        MMToClientEvent.x(this.f70470m, new x6(this));
        MMToClientEvent.x("Common_IPC_appid", new a7(this));
        MMToClientEvent.x(this.f70470m, new b7(this));
        new com.tencent.mm.plugin.appbrand.report.m0(this, null);
        y5.a(2, a0());
        ((com.tencent.mm.plugin.appbrand.service.c0) this.f70473p).G0(k0());
        com.tencent.mm.plugin.appbrand.page.h7 h7VarG2 = g2();
        if (h7VarG2 != null) {
            h7VarG2.O1(k0());
        }
        com.tencent.mm.plugin.appbrand.widget.h hVar = this.f79176x2;
        hVar.getClass();
        hVar.b(initConfig);
        k21.g gVar = this.f79178z2;
        if (gVar != null && (nVar = (k21.n) gVar.f285772b.f70480s) != null) {
            nVar.c();
        }
        com.tencent.mm.plugin.appbrand.menu.g1 g1Var = com.tencent.mm.plugin.appbrand.menu.g1.f80999a;
        if (this.f70497z1) {
            h1(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.k6$$g
                @Override // java.lang.Runnable
                public final void run() {
                    boolean z16 = k6.W2;
                    k6 k6Var = this.f79189d;
                    if (k6Var.g2() != null) {
                        nh5.a.g(null, k6Var.o0());
                    }
                }
            }, 1L);
        }
        kc1.f.f288339b = new kc1.g();
    }

    /* JADX WARN: Removed duplicated region for block: B:780:0x033c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // ge.n, com.tencent.mm.plugin.appbrand.AppBrandRuntime
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void N0() {
        /*
            Method dump skipped, instructions count: 2132
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.k6.N0():void");
    }

    @Override // ge.n
    public boolean N1() {
        return super.N1();
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public final void O() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "finish appId[%s] type[%d] hash[%d] stacktrace=%s", this.f70470m, Integer.valueOf(this.f70472o.f72851g), Integer.valueOf(hashCode()), Log.getStackTraceString(new Throwable()));
        com.tencent.mm.plugin.appbrand.jsapi.fakenative.z.d(this, com.tencent.mm.plugin.appbrand.jsapi.fakenative.h0.BackByClose);
        ConcurrentHashMap concurrentHashMap = v1.f85385a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandProcessSharedPersistentRuntimeStore", "remove: " + this, null);
        boolean zRemove = v1.f85385a.remove(this.f70470m, this);
        if (zRemove) {
            ConcurrentHashMap concurrentHashMap2 = v1.f85385a;
            new LuggagePopRuntimeTask(this).e();
        }
        if (zRemove || this.f70464e == null) {
            g1(new z7(this));
            return;
        }
        super.O();
        com.tencent.mm.plugin.appbrand.floatball.u uVar = this.f79166n2;
        if (uVar != null) {
            uVar.d();
            this.f79166n2 = null;
        }
    }

    @Override // ge.n, com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public void O0(AppBrandInitConfig appBrandInitConfig, Object obj) {
        androidx.lifecycle.o lifecycle;
        nd ndVar = this.f70487v1;
        kd kdVar = ndVar != null ? ndVar.f81087d : null;
        if (kdVar instanceof com.tencent.mm.plugin.appbrand.jsapi.fakenative.c) {
            com.tencent.mm.plugin.appbrand.jsapi.fakenative.c cVar = (com.tencent.mm.plugin.appbrand.jsapi.fakenative.c) kdVar;
            MiniProgramNavigationBackResult miniProgramNavigationBackResult = (MiniProgramNavigationBackResult) obj;
            nh5.a.g(null, miniProgramNavigationBackResult == null || cVar.f76163d == miniProgramNavigationBackResult.f70546d);
            nd ndVar2 = this.f70487v1;
            if (ndVar2 != null) {
                ndVar2.a(cVar);
                nd ndVar3 = this.f70487v1;
                kd kdVar2 = ndVar3.f81087d;
                if (kdVar2 == null) {
                    if (kdVar2 != null && (lifecycle = kdVar2.getLifecycle()) != null) {
                        lifecycle.c((androidx.lifecycle.v) ((oh5.n) ndVar3.f81088e).getValue());
                    }
                    ndVar3.f81087d = null;
                    this.f70487v1 = null;
                }
            }
            if (cVar.f76165f) {
                return;
            }
        }
        super.O0(appBrandInitConfig, obj);
    }

    @Override // ge.n
    public boolean O1() {
        return ((com.tencent.mm.plugin.appbrand.launching.oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).ma();
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public com.tencent.mm.plugin.appbrand.jsapi.f0 P0(Class cls) {
        return V1(cls);
    }

    @Override // ge.n, com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public wg0.a Q0(Class cls) {
        if (hb1.a.class == cls) {
            if (l2(false) != null) {
                return new hb1.p(this, null);
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.WebRenderingCacheProviderNewImpl", "try create provider but rt.libReader is NULL, appId:" + this.f70470m, null);
            return null;
        }
        if (x61.n.class == cls) {
            return com.tencent.mm.plugin.appbrand.luggage.customize.p.f80638d;
        }
        if (com.tencent.mm.plugin.appbrand.widget.h0.class == cls) {
            return com.tencent.mm.plugin.appbrand.widget.i0.f86009d;
        }
        if (ae.b.class == cls) {
            return new ae.a(rj.v.a(((s11.e) bv4.n0.c(s11.e.class)).t3(this.f70470m)), this.f70470m);
        }
        if (g21.c.class == cls) {
            return new v41.g(this);
        }
        if (s61.a.class == cls) {
            return new s61.k(this);
        }
        return null;
    }

    @Override // je.f
    public String R() {
        return "AppBrandRuntimeWC@" + hashCode();
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public void R0() {
        super.R0();
        String string = toString();
        ConcurrentLinkedQueue concurrentLinkedQueue = this.C1;
        if (concurrentLinkedQueue == null || concurrentLinkedQueue.size() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntime", "%s onResourcePrepareTimeout, no pending processes", string);
        } else {
            Iterator it = concurrentLinkedQueue.iterator();
            while (it.hasNext()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntime", "%s onResourcePrepareTimeout, process[%s]", string, ((e3) it.next()).toString());
            }
        }
        y5.a(11, a0());
        com.tencent.mm.plugin.appbrand.keylogger.w.b(this.f70470m, KSProcessWeAppLaunch.stepPrepareResourceTimeout);
    }

    /* JADX WARN: Removed duplicated region for block: B:206:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x023d  */
    @Override // ge.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void R1() {
        /*
            Method dump skipped, instructions count: 1146
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.k6.R1():void");
    }

    @Override // ge.n, com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public void S0() {
        char c16;
        QualitySessionRuntime qualitySessionRuntimeB;
        k21.n nVar;
        AppBrandGlobalNativeWidgetContainerView appBrandGlobalNativeWidgetContainerView;
        super.S0();
        i6.a(this.f70470m).f73918n = System.currentTimeMillis();
        com.tencent.mm.plugin.appbrand.floatball.u uVar = this.f79166n2;
        if (uVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandFloatBallLogic", "resume, runtime:%s", uVar.f73714a.f70470m);
            uVar.f(new com.tencent.mm.plugin.appbrand.floatball.z(uVar));
        }
        fa1.j jVar = this.f79167o2;
        if (jVar != null && jVar.f227603b != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMultiTaskLogic", "onRuntimeResume", jVar.f227602a);
            jVar.f227605d.run();
        }
        com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.k0.a(this.f70470m, X(), H1());
        l.g(this);
        j21.f.b(this);
        K2();
        if (this.Z) {
            d0().getReporter().i();
        }
        ((com.tencent.mm.plugin.appbrand.report.a3) com.tencent.mm.plugin.appbrand.report.z2.f83342a.invoke()).b(this.f70470m, D1());
        com.tencent.mm.plugin.appbrand.utils.j3 j3VarA = com.tencent.mm.plugin.appbrand.utils.j3.a(this, new c7(this));
        keep(j3VarA);
        ((rd5.t0) rd5.t0.f344539d).h(j3VarA, "getCopyPathMenuExpireTime");
        com.tencent.mm.plugin.appbrand.ipc.y.a(null, null);
        if (g2() != null) {
            j2().b(g2().e1());
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandRuntimeWC", "onResume, try upsertHandOff but get NULL PageView, appId:%s", this.f70470m);
        }
        com.tencent.mm.plugin.appbrand.widget.halfscreen.j0 j0Var = this.f79175w2;
        j0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.HalfScreenManger", "[onRuntimeResume]", null);
        s31.a aVar = s31.b.f351673a;
        k6 k6Var = j0Var.f85925a;
        if (!aVar.c(k6Var) && (appBrandGlobalNativeWidgetContainerView = k6Var.f70483t1) != null) {
            appBrandGlobalNativeWidgetContainerView.setCapsuleBarBackgroundRenderer(null);
        }
        if (aVar.b(k6Var) && k6Var.a0().D1.T) {
            j0Var.w();
        }
        j0Var.t();
        k21.g gVar = this.f79178z2;
        if (gVar != null && (nVar = (k21.n) gVar.f285772b.f70480s) != null) {
            nVar.c();
        }
        da daVar = this.f79177y2;
        k6 k6Var2 = daVar.f73146a;
        boolean z16 = k6Var2.Z;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmbedHalfScreenWxaManager", "[onRuntimeResume] check willRelaunch [" + z16 + ']', null);
        if (z16) {
            daVar.f73147b = "";
            daVar.f73148c = 0;
            daVar.f73149d.set(false);
        }
        if (daVar.f73147b.length() > 0) {
            com.tencent.mm.plugin.appbrand.page.h7 h7VarG2 = k6Var2.g2();
            if ((h7VarG2 != null ? h7VarG2.hashCode() : 0) == daVar.f73148c && daVar.f73149d.getAndSet(false)) {
                xb xbVar = k6Var2.f70464e;
                kotlin.jvm.internal.o.e(xbVar, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.AppBrandRuntimeContainerWC");
                ge.n nVar2 = (ge.n) ((AppBrandRuntimeContainerWC) xbVar).E(daVar.f73147b);
                if (nVar2 != null) {
                    k6 k6Var3 = (k6) nVar2;
                    HalfScreenConfig halfScreenConfig = k6Var3.a0().D1;
                    kotlin.jvm.internal.o.f(halfScreenConfig, "halfScreenConfig");
                    if (halfScreenConfig.c()) {
                        if (halfScreenConfig.D == h21.e2.f258156e) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmbedHalfScreenWxaManager", "re-show embedded wxa", null);
                            k6Var2.P1(k6Var3.a0(), k6Var3.a0().R1);
                        }
                    }
                }
                daVar.f73147b = "";
                daVar.f73148c = 0;
                daVar.f73149d.set(false);
            }
        }
        g11.b0 b0Var = this.f79168p2;
        k6 k6Var4 = b0Var.f234989b;
        Map map = g11.j.f235055a;
        String str = k6Var4.f70470m;
        if (k6Var4.f70480s != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAdUtils[AppBrandSplashAd]", "checkCanShowAdWhenResume, previous splashAd has not ended", null);
            c16 = 't';
        } else if (k6Var4.a0().D1.c()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAdUtils[AppBrandSplashAd]", "checkCanShowAdWhenResume, do not show ad in half screen wxa, appId: %s.", str);
            c16 = 'f';
        } else if (k6Var4.a0().n() == h21.f3.TRANSPARENT) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAdUtils[AppBrandSplashAd]", "checkCanShowAdWhenResume, window is transparent, appId: %s.", str);
            c16 = 'g';
        } else if (k6Var4.w2()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAdUtils[AppBrandSplashAd]", "checkCanShowAdWhenResume, do not show ad in plugin app, appId:%s.", str);
            c16 = 'h';
        } else {
            Set set = g11.d.f235019a;
            int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_appbrand_ad_hot_start, 1);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAdABTests[AppBrandSplashAd]", "getIsHotStartEnable, IsHotStartEnable:%d", Integer.valueOf(iSa));
            if (iSa != 1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAdUtils[AppBrandSplashAd]", "checkCanShowAdWhenResume, clicfg_appbrand_ad_hot_start is not available, appId: %s.", str);
                c16 = '\u00ce';
            } else {
                g11.e eVarB = g11.a0.b(str);
                if (eVarB == null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAdUtils[AppBrandSplashAd]", "checkCanShowAdWhenResume, adInfo is null, appId: %s.", str);
                    c16 = 'j';
                } else if (!eVarB.f235042w) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAdUtils[AppBrandSplashAd]", "checkCanShowAdWhenResume, isShowWhenHotStart = false, appId: %s.", str);
                    c16 = 'k';
                } else if (!eVarB.f235044y) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAdUtils[AppBrandSplashAd]", "checkCanShowAdWhenResume, hasSuspended = false, appId: %s.", str);
                    c16 = 'l';
                } else if (System.currentTimeMillis() < eVarB.f235041v + eVarB.f235043x) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAdUtils[AppBrandSplashAd]", "checkCanShowAdWhenResume, time not reach intervalThreshold, appId: %s, difference: %s.", str, Long.valueOf(System.currentTimeMillis() - (eVarB.f235041v + eVarB.f235043x)));
                    c16 = 'm';
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAdUtils[AppBrandSplashAd]", "checkCanShowAdWhenResume, show ad when resume, appId: %s.", str);
                    c16 = 1;
                }
            }
        }
        if (c16 == 1) {
            b0Var.f234989b.q1();
            k6 k6Var5 = b0Var.f234989b;
            com.tencent.mm.plugin.appbrand.ui.tc tcVar = k6Var5.f70480s;
            if (tcVar instanceof com.tencent.mm.plugin.appbrand.ui.g) {
                g11.q qVar = ((com.tencent.mm.plugin.appbrand.ui.g) tcVar).f84497f;
                qVar.getClass();
                if (com.tencent.mm.sdk.platformtools.x3.e()) {
                    qVar.setVisibility(0);
                    qVar.bringToFront();
                } else {
                    com.tencent.mm.sdk.platformtools.x3.h(new g11.k(qVar));
                }
                b0Var.h(null);
                b0Var.k(2);
            } else {
                k6Var5.m0();
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandSplashAdLogic[AppBrandSplashAd]", "splash is not available, appId: %s", b0Var.f234989b.f70470m);
            }
        }
        g11.a0.a(b0Var.f234989b).f235044y = false;
        AppBrandGlobalNativeWidgetContainerView appBrandGlobalNativeWidgetContainerView2 = this.f70483t1;
        if (appBrandGlobalNativeWidgetContainerView2 != null) {
            appBrandGlobalNativeWidgetContainerView2.setTranslationX(0.0f);
            appBrandGlobalNativeWidgetContainerView2.setTranslationY(0.0f);
        }
        com.tencent.mm.plugin.appbrand.magicbrush_frame.appbrand_host.a aVarN2 = n2();
        if (aVarN2 != null) {
            com.tencent.mm.plugin.appbrand.magicbrush_frame.appbrand_host.b bVar = (com.tencent.mm.plugin.appbrand.magicbrush_frame.appbrand_host.b) aVarN2;
            com.tencent.mm.sdk.platformtools.m2.j(bVar.f80806b, "resume", null);
            SparseArray sparseArray = bVar.f80807c;
            int i16 = 0;
            while (true) {
                if (!(i16 < sparseArray.size())) {
                    break;
                }
                int i17 = i16 + 1;
                t91.x0 x0Var = ((t91.z) ((t91.i) sparseArray.valueAt(i16))).f362734i;
                if (x0Var != null) {
                    com.tencent.mm.sdk.platformtools.m2.j(x0Var.O(), "resume", null);
                    j23.e0 e0Var = x0Var.f327887g;
                    if (e0Var != null) {
                        ((p23.r0) e0Var).v();
                    }
                }
                i16 = i17;
            }
        }
        w91.p pVar = this.M2;
        if (pVar != null) {
            pVar.b(U());
        }
        com.tencent.mm.plugin.appbrand.report.quality.h hVar = com.tencent.mm.plugin.appbrand.report.quality.c.f83077a;
        String str2 = this.f70470m;
        if (TextUtils.isEmpty(str2) || (qualitySessionRuntimeB = com.tencent.mm.plugin.appbrand.report.quality.c.b(str2, false)) == null || qualitySessionRuntimeB.f83052p != this) {
            return;
        }
        qualitySessionRuntimeB.f83062z.f83214i = true;
    }

    @Override // ge.n
    public boolean S1() {
        return w2();
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public void T0() {
        MMToClientEvent.z((com.tencent.mm.plugin.appbrand.service.c0) this.f70473p);
        MMToClientEvent.A("Common_IPC_appid");
        x2();
    }

    @Override // ge.n
    public boolean T1(AppBrandInitConfig appBrandInitConfig) {
        AppBrandInitConfigWC appBrandInitConfigWC = (AppBrandInitConfigWC) appBrandInitConfig;
        AppBrandStatObject appBrandStatObject = appBrandInitConfigWC.R1;
        if (this.f79158f2 || appBrandStatObject.f82713f == 1099) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "shouldRelaunch return true. appId[%s] mShouldRelaunchCausedByFunctionalPageOpen[%b] newScene[%d]", this.f70470m, Boolean.valueOf(this.f79158f2), Integer.valueOf(appBrandStatObject.f82713f));
            this.f79158f2 = appBrandStatObject.f82713f == 1099;
            return true;
        }
        if (TextUtils.isEmpty(appBrandInitConfigWC.f72853i) && tb.a(this)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "shouldRelaunch return true. appId[%s] enterPath[%s], old is gameFunctionalPage", this.f70470m, appBrandInitConfigWC.f72853i);
            return true;
        }
        if (1038 == appBrandStatObject.f82713f) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "shouldRelaunch return false. appId[%s], reason=1038 back from other MiniProgram", this.f70470m);
            return false;
        }
        if (appBrandInitConfigWC.f28798p0) {
            AppBrandInitConfigWC appBrandInitConfigWCA0 = a0();
            Objects.requireNonNull(appBrandInitConfigWCA0);
            String currentUrl = d0().getCurrentUrl();
            Boolean bool = (ym5.l.e(appBrandInitConfigWC.f72853i) || ym5.l.c(appBrandInitConfigWC.f72853i, currentUrl)) ? Boolean.TRUE : (!"wxca8d4b8e8feedc2a".equals(this.f70470m) && ym5.l.c(appBrandInitConfigWC.f72853i, appBrandInitConfigWCA0.f72853i) && appBrandInitConfigWC.C1 == appBrandInitConfigWCA0.C1) ? Boolean.TRUE : Boolean.FALSE;
            if (bool.booleanValue()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "shouldRelaunch return false. appId:%s, by forceIndexNoReLaunch, newUrl:%s, oldUrl:%s, currentUrl:%s, newMode:%d, oldMode:%d", this.f70470m, appBrandInitConfigWC.f72853i, appBrandInitConfigWCA0.f72853i, currentUrl, Integer.valueOf(appBrandInitConfigWC.C1), Integer.valueOf(appBrandInitConfigWCA0.C1));
                return false;
            }
        }
        nh5.a.e(com.tencent.luggage.sdk.launching.p.HEADLESS, appBrandInitConfigWC.M1);
        if (d0() != null && d0().u()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "shouldRelaunch return true, appId[%s], coldStartMode:%s, hasHeadlessPage:true", this.f70470m, appBrandInitConfigWC.M1);
            return true;
        }
        Iterator it = this.f79159g2.iterator();
        while (it.hasNext()) {
            Boolean boolB = ((wb) it.next()).b(appBrandInitConfigWC);
            if (boolB != null) {
                return boolB.booleanValue();
            }
        }
        if (!TextUtils.isEmpty(appBrandInitConfigWC.f72853i)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "shouldRelaunch return true. appId[%s] enterPath[%s]", this.f70470m, appBrandInitConfigWC.f72853i);
            return true;
        }
        if (a0().D1.c() != appBrandInitConfigWC.D1.c()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "shouldRelaunch return true. appId[%s] halfScreenConfig enable change to:%b", this.f70470m, Boolean.valueOf(appBrandInitConfigWC.D1.c()));
            return true;
        }
        if (ym5.a.a(new int[]{1001, 1003, 1023, 1038, u51.s.CTRL_INDEX, 1080, com.tencent.mm.plugin.appbrand.jsapi.o6.CTRL_INDEX, com.tencent.mm.plugin.appbrand.jsapi.bluetooth.z.CTRL_INDEX, com.tencent.mm.plugin.appbrand.jsapi.bluetooth.h0.CTRL_INDEX, 1103, 1104, 1113, 1114, 1117, 1131, TXLiveConstants.PUSH_EVT_ROOM_OUT, 1112, 1127, 1134, 1187, 1223}, appBrandStatObject.f82713f)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "shouldRelaunch return false. keepNoRelaunch appId[%s] newScene[%d]", this.f70470m, Integer.valueOf(appBrandStatObject.f82713f));
            return false;
        }
        if (1030 == appBrandStatObject.f82713f && TextUtils.isEmpty(appBrandInitConfigWC.f72853i)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "shouldRelaunch return false. special for monkey test appId[%s]", this.f70470m);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "shouldRelaunch return true. appId[%s] fallback logic", this.f70470m);
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public void U0() {
        com.tencent.mm.plugin.appbrand.report.quality.h hVar = com.tencent.mm.plugin.appbrand.report.quality.c.f83077a;
        QualitySessionRuntime qualitySessionRuntimeB = com.tencent.mm.plugin.appbrand.report.quality.c.b(this.f70470m, true);
        if (qualitySessionRuntimeB == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandQualitySystem", "onAppBrandSplashViewRemoved appId[%s] NULL session", this.f70470m);
        } else {
            WeAppQualityFinishLoadingStruct weAppQualityFinishLoadingStruct = new WeAppQualityFinishLoadingStruct();
            weAppQualityFinishLoadingStruct.f59556d = weAppQualityFinishLoadingStruct.b("InstanceId", qualitySessionRuntimeB.f83042d, true);
            weAppQualityFinishLoadingStruct.f59557e = weAppQualityFinishLoadingStruct.b("AppId", qualitySessionRuntimeB.f83043e, true);
            weAppQualityFinishLoadingStruct.f59558f = qualitySessionRuntimeB.f83047i;
            int i16 = qualitySessionRuntimeB.f83044f;
            weAppQualityFinishLoadingStruct.f59559g = i16 != 1 ? i16 != 2 ? i16 != 3 ? null : fl.v.demo : fl.v.debug : fl.v.release;
            weAppQualityFinishLoadingStruct.f59560h = qualitySessionRuntimeB.f83045g;
            weAppQualityFinishLoadingStruct.f59562j = a0().I;
            long jCurrentTimeMillis = System.currentTimeMillis();
            weAppQualityFinishLoadingStruct.f59563k = jCurrentTimeMillis;
            weAppQualityFinishLoadingStruct.f59561i = jCurrentTimeMillis - weAppQualityFinishLoadingStruct.f59562j;
            String strX = X();
            if (strX == null) {
                strX = "";
            }
            weAppQualityFinishLoadingStruct.f59564l = weAppQualityFinishLoadingStruct.b(ConstantsKinda.INTENT_LITEAPP_PATH, eo.r0.a(strX), true);
            weAppQualityFinishLoadingStruct.f59565m = qualitySessionRuntimeB.L ? 1L : 0L;
            weAppQualityFinishLoadingStruct.f59566n = (qualitySessionRuntimeB.f83059w == null || !qualitySessionRuntimeB.f83059w.a()) ? 0L : 1L;
            weAppQualityFinishLoadingStruct.f59567o = qualitySessionRuntimeB.a();
            weAppQualityFinishLoadingStruct.f59568p = qualitySessionRuntimeB.H;
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            long j16 = qualitySessionRuntimeB.f83058v;
            if (j16 > 0 && jCurrentTimeMillis2 > j16) {
                weAppQualityFinishLoadingStruct.f59569q = jCurrentTimeMillis2;
            } else {
                weAppQualityFinishLoadingStruct.f59569q = 0L;
            }
            weAppQualityFinishLoadingStruct.k();
        }
        e1(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.k6$$q
            @Override // java.lang.Runnable
            public final void run() {
                k6 k6Var = this.f79208d;
                boolean z16 = k6.W2;
                k6Var.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "showThirdBusiTipsWhenSplashRemoved", null);
                if (k6Var.q0() || k6Var.R) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandRuntimeWC", "showThirdBusiTipsWhenSplashRemoved fail, isDestroyed:%b isFinishing:%b", Boolean.valueOf(k6Var.R), Boolean.valueOf(k6Var.q0()));
                    return;
                }
                if (k6Var.i0() != null && k6Var.i0().A != null) {
                    final com.tencent.mm.plugin.appbrand.trade.d dVar = (com.tencent.mm.plugin.appbrand.trade.d) k6Var.U2.b();
                    k6 k6Var2 = dVar.f84025a;
                    final LaunchWxaAppInfoParcelized launchWxaAppInfoParcelized = k6Var2.i0().A;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandThirdBusiTipsManager", "showThirdBusiTips: %b", Boolean.valueOf(launchWxaAppInfoParcelized.f28839m));
                    if (launchWxaAppInfoParcelized.f28839m) {
                        cb1.o0.f21636a.a(k6Var2, new di5.a() { // from class: com.tencent.mm.plugin.appbrand.trade.d$$a
                            @Override // di5.a
                            public final Object invoke() {
                                d dVar2 = dVar;
                                LaunchWxaAppInfoParcelized launchWxaAppInfoParcelized2 = launchWxaAppInfoParcelized;
                                dVar2.getClass();
                                launchWxaAppInfoParcelized2.f28839m = false;
                                com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new IPCString(dVar2.f84025a.f70470m), e.class, null);
                                return null;
                            }
                        });
                    }
                }
                wq4.x5 x5Var = new wq4.x5();
                x5Var.f414018d = k6Var.f70470m;
                com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
                lVar.f66577d = 7107;
                lVar.f66576c = "/cgi-bin/mmbiz-bin/wxabusiness/afterlaunchwxaapp";
                lVar.f66574a = x5Var;
                lVar.f66575b = new wq4.y5();
                com.tencent.mm.modelbase.o oVarA = lVar.a();
                ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).da(oVarA, new com.tencent.mm.plugin.appbrand.trade.h(k6Var), k6Var);
            }
        });
    }

    public final com.tencent.mm.plugin.appbrand.jsapi.f0 V1(Class cls) {
        boolean zBooleanValue;
        ArrayList arrayList;
        if (ia1.a.class != cls) {
            if (com.tencent.mm.plugin.appbrand.jsapi.file.f.class == cls) {
                WxaAttributes$WxaDynamicInfo$Setting wxaAttributes$WxaDynamicInfo$Setting = a0().R;
                String str = this.f70470m;
                int i16 = wxaAttributes$WxaDynamicInfo$Setting.f72988d;
                h21.u0 u0Var = h21.v0.f258387d;
                u0Var.getClass();
                if (!TextUtils.isEmpty(str)) {
                    synchronized (u0Var.f258381a) {
                        u0Var.f258381a.put(str.hashCode(), i16);
                    }
                }
                String str2 = this.f70470m;
                int i17 = wxaAttributes$WxaDynamicInfo$Setting.f72989e;
                h21.u0 u0Var2 = h21.v0.f258388e;
                u0Var2.getClass();
                if (!TextUtils.isEmpty(str2)) {
                    synchronized (u0Var2.f258381a) {
                        u0Var2.f258381a.put(str2.hashCode(), i17);
                    }
                }
                return com.tencent.mm.plugin.appbrand.config.a.b(a0());
            }
            if (com.tencent.mm.plugin.appbrand.utils.s3.class == cls) {
                String str3 = com.tencent.mm.plugin.appbrand.config.a.f73095a;
                com.tencent.mm.plugin.appbrand.utils.s3 s3Var = new com.tencent.mm.plugin.appbrand.utils.s3();
                s3Var.f85309h = AppBrandGlobalSystemConfig.b().B;
                return s3Var;
            }
            if (r11.a.class == cls) {
                String str4 = com.tencent.mm.plugin.appbrand.config.a.f73095a;
                AppBrandSysConfigWC appBrandSysConfigWCI0 = i0();
                h21.r rVarP = P();
                r11.a aVar = new r11.a();
                if (appBrandSysConfigWCI0 != null && rVarP != null) {
                    if (com.tencent.mm.plugin.appbrand.appcache.g0.a(appBrandSysConfigWCI0.f258277r.f71036d)) {
                        aVar.f341379d = ((HashSet) rVarP.f258358t).contains("audio");
                        aVar.f341380e = ((HashSet) rVarP.f258358t).contains(oa.b.LOCATION);
                        aVar.f341381f = ((HashSet) rVarP.f258358t).contains("bluetooth");
                    } else {
                        aVar.f341379d = appBrandSysConfigWCI0.f258270h;
                        aVar.f341380e = appBrandSysConfigWCI0.f258271i;
                        aVar.f341381f = appBrandSysConfigWCI0.f258272m;
                    }
                }
                return aVar;
            }
            if (com.tencent.mm.plugin.appbrand.performance.a.class != cls) {
                return null;
            }
            AppBrandSysConfigWC appBrandSysConfigWCI02 = i0();
            if (appBrandSysConfigWCI02 == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandRuntimeWC", "RUNTIME_CONFIG_FACTORY for appId:%s, AppBrandMonitorConfig, null SysConfig", this.f70470m);
                return null;
            }
            String str5 = com.tencent.mm.plugin.appbrand.config.a.f73095a;
            com.tencent.mm.plugin.appbrand.performance.a aVar2 = new com.tencent.mm.plugin.appbrand.performance.a();
            aVar2.f82227d = appBrandSysConfigWCI02.f28829x && (appBrandSysConfigWCI02.f258277r.f71036d == 1 || appBrandSysConfigWCI02.f258277r.f71036d == 2 || vs4.c.a());
            z = appBrandSysConfigWCI02.f258277r.f71036d != 0;
            aVar2.f82228e = z;
            aVar2.f82229f = appBrandSysConfigWCI02.f28828w;
            aVar2.f82227d |= DebuggerShell.f73159d;
            String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
            aVar2.f82228e = vs4.c.a() | z;
            return aVar2;
        }
        AppBrandSysConfigWC appBrandSysConfigWCI03 = i0();
        if (appBrandSysConfigWCI03 == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandRuntimeWC", "RUNTIME_CONFIG_FACTORY for appId:%s, AppBrandNetworkConfig, null SysConfig", this.f70470m);
            return null;
        }
        h21.r rVarP2 = P();
        if (rVarP2 == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandRuntimeWC", "RUNTIME_CONFIG_FACTORY for appId:%s, AppBrandNetworkConfig, null AppConfig", this.f70470m);
            return null;
        }
        String str7 = com.tencent.mm.plugin.appbrand.config.a.f73095a;
        AppBrandInitConfigWC appBrandInitConfigWCA0 = a0();
        ia1.a aVar3 = new ia1.a();
        Boolean bool = appBrandInitConfigWCA0.A;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            if (com.tencent.mm.sdk.platformtools.x8.K0(appBrandInitConfigWCA0.N.f73034r)) {
                appBrandInitConfigWCA0.A = Boolean.FALSE;
            } else {
                try {
                    JSONArray jSONArrayOptJSONArray = new JSONObject(appBrandInitConfigWCA0.N.f73034r).optJSONArray("call_plugin_info");
                    Boolean boolValueOf = Boolean.valueOf(jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0);
                    appBrandInitConfigWCA0.A = boolValueOf;
                    zBooleanValue = boolValueOf.booleanValue();
                } catch (Exception unused) {
                }
            }
            zBooleanValue = false;
        }
        aVar3.f268694d = zBooleanValue || appBrandInitConfigWCA0.k();
        aVar3.f268695e = com.tencent.mm.plugin.appbrand.config.a.c(appBrandSysConfigWCI03);
        h21.e eVar = rVarP2.f258355q;
        int i18 = eVar.f258148a;
        if (i18 > 0) {
            aVar3.f268696f = i18;
        }
        int i19 = eVar.f258149b;
        if (i19 > 0) {
            aVar3.f268697g = i19;
        }
        int i26 = eVar.f258150c;
        if (i26 > 0) {
            aVar3.f268698h = i26;
        }
        int i27 = eVar.f258151d;
        if (i27 > 0) {
            aVar3.f268699i = i27;
        }
        aVar3.f268700m = appBrandSysConfigWCI03.F;
        aVar3.f268701n = appBrandSysConfigWCI03.I;
        aVar3.f268702o = appBrandSysConfigWCI03.G;
        aVar3.f268703p = appBrandSysConfigWCI03.H;
        aVar3.f268704q = appBrandSysConfigWCI03.P;
        aVar3.f268705r = appBrandSysConfigWCI03.Q;
        aVar3.f268706s = appBrandSysConfigWCI03.R;
        aVar3.f268707t = appBrandSysConfigWCI03.S;
        aVar3.f268708u = appBrandSysConfigWCI03.T;
        aVar3.f268709v = appBrandSysConfigWCI03.U;
        AppBrandGlobalSystemConfig.HttpSetting httpSetting = appBrandSysConfigWCI03.Y.f72796s;
        int i28 = httpSetting.f72821d;
        if (i28 == 1) {
            ArrayList arrayList2 = httpSetting.f72822e;
            if (arrayList2 != null) {
                aVar3.f268710w = arrayList2;
            }
        } else if (i28 == 2 && (arrayList = httpSetting.f72823f) != null) {
            aVar3.f268711x = arrayList;
        }
        aVar3.E = i28;
        ArrayList arrayList3 = new ArrayList();
        zc1.e0 e0Var = new zc1.e0();
        Z().readFile("cer", e0Var);
        if (e0Var.f443487a != null) {
            byte[] bArrA = zc1.h.a((ByteBuffer) e0Var.f443487a);
            try {
                d74 d74Var = new d74();
                d74Var.parseFrom(bArrA);
                LinkedList linkedList = d74Var.f397207d;
                if (linkedList != null) {
                    Iterator it = linkedList.iterator();
                    while (it.hasNext()) {
                        arrayList3.add(((com.tencent.mm.protobuf.g) it.next()).f181696a);
                    }
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("", "readPkgCertificate, parse error: " + e16, null);
            }
        }
        aVar3.f268712y = arrayList3;
        aVar3.f268713z = appBrandInitConfigWCA0.k() ? appBrandSysConfigWCI03.Y.E : appBrandSysConfigWCI03.Y.f72784h;
        aVar3.A = appBrandSysConfigWCI03.K;
        aVar3.G = appBrandSysConfigWCI03.L;
        aVar3.B = h21.j2.a(com.tencent.mm.sdk.platformtools.a3.f181960a, h21.k0.a());
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.FULL.AppBrandConfigAdapter", "runtime(%s).getNetworkConfig.userAgentString = [ %s ]", this.f70470m, aVar3.B);
        o61.a aVar4 = (o61.a) uc.f.a(o61.a.class);
        if (aVar4 != null) {
            aVar3.C = ((com.tencent.mm.plugin.appbrand.utils.e5) aVar4).a(rVarP2.K);
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("", "getNetworkConfig, referrerHelper is null", null);
        }
        aVar3.D = com.tencent.mm.plugin.appbrand.config.a.a(appBrandSysConfigWCI03);
        aVar3.F = appBrandInitConfigWCA0.G;
        if (wd.a.f390555a != null) {
            String strJ = qy1.d.g().j("clicfg_appbrand_network_check_user_trust_ca", "", true, true);
            com.tencent.mm.sdk.platformtools.m2.j("Luggage.FULL.AppBrandConfigAdapter", "exptCheckCA = %s", strJ);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(strJ) && strJ.equalsIgnoreCase("false")) {
                aVar3.I = false;
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("Luggage.FULL.AppBrandConfigAdapter", "exptCheckCA has no delegate", null);
        }
        boolean zA = com.tencent.mm.plugin.appbrand.appcache.g0.a(appBrandSysConfigWCI03.f258277r.f71036d);
        aVar3.H = zA;
        if (zA || !com.tencent.mm.sdk.platformtools.x8.L0(aVar3.f268712y)) {
            com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) this.f70473p;
            com.tencent.mm.plugin.appbrand.jsruntime.t f139120e = c0Var == null ? null : c0Var.getF139120e();
            com.tencent.mm.plugin.appbrand.jsruntime.f0 f0Var = f139120e != null ? (com.tencent.mm.plugin.appbrand.jsruntime.f0) f139120e.r0(com.tencent.mm.plugin.appbrand.jsruntime.f0.class) : null;
            if (f0Var != null && f0Var.h()) {
                z = true;
            }
            if (!z) {
                ia1.j0.q(aVar3);
            }
        }
        return aVar3;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.tencent.mm.plugin.appbrand.k6$$c] */
    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public final void X0(AppBrandInitConfig appBrandInitConfig, final String str) {
        ?? r06 = new Object() { // from class: com.tencent.mm.plugin.appbrand.k6$$c
            public final Object a(Object obj) {
                k6 k6Var = this.f79181a;
                String str2 = str;
                boolean z16 = k6.W2;
                k6Var.getClass();
                AppBrandInitConfigWC appBrandInitConfigWC = (AppBrandInitConfigWC) ((AppBrandInitConfig) obj);
                appBrandInitConfigWC.h();
                boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                appBrandInitConfigWC.I = System.currentTimeMillis();
                appBrandInitConfigWC.f28796J = TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis()) + (System.nanoTime() % 1000000);
                appBrandInitConfigWC.K = jc1.l.a();
                appBrandInitConfigWC.Q1 = new AppBrandRuntimeReloadReportBundle(k6Var.a0().f72862a2.f83042d, str2);
                appBrandInitConfigWC.f72862a2 = new QualitySession(com.tencent.mm.plugin.appbrand.utils.t.a(k6Var.a0().f28811x0), k6Var.a0(), k6Var.H1(), 0L);
                appBrandInitConfigWC.g(k6Var.a0().f72862a2.f83042d);
                return null;
            }
        };
        if (appBrandInitConfig == null) {
            r06.a(a0());
            if (this.V1) {
                a0().D1 = HalfScreenConfig.Y;
            }
            if (k21.t.c(a0())) {
                a0().D1 = HalfScreenConfig.Y;
                a0().Y = false;
                a0().U1 = false;
                a0().E1 = false;
                a0().f28805u1 = null;
            }
        } else if (appBrandInitConfig instanceof AppBrandInitConfigWC) {
            AppBrandInitConfigWC appBrandInitConfigWC = (AppBrandInitConfigWC) appBrandInitConfig;
            if (ym5.l.c(appBrandInitConfigWC.f28808w, a0().f28808w)) {
                r06.a(appBrandInitConfig);
                if (appBrandInitConfigWC.R1 == null) {
                    appBrandInitConfigWC.R1 = H1();
                }
            }
        }
        this.K.c(ICommLibReader.class);
        super.X0(appBrandInitConfig, str);
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public com.tencent.mm.plugin.appbrand.jsapi.g0 Y(Class cls) {
        com.tencent.mm.plugin.appbrand.jsapi.g0 g0VarY = super.Y(cls);
        if (g0VarY != null) {
            return g0VarY;
        }
        if (bv4.m.class.isAssignableFrom(cls)) {
            return (com.tencent.mm.plugin.appbrand.jsapi.g0) bv4.n0.c(cls);
        }
        return null;
    }

    public void Y1(Runnable runnable) {
        z6 z6Var = new z6(this, runnable);
        this.S2.add(z6Var);
        e1(z6Var);
    }

    public final void Z1(ICommLibReader iCommLibReader) {
        if (l2(false) != null) {
            throw new IllegalStateException("Duplicated call!!");
        }
        iCommLibReader.getClass();
        W0(ICommLibReader.class, iCommLibReader);
    }

    public final void a2() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "callSuperClose appId:%s", this.f70470m);
        o(null, null);
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public boolean b0() {
        return this.f79169q2.a();
    }

    public Bitmap b2(boolean z16) {
        cb1.v vVar = this.f70493y;
        Bitmap bitmapB = null;
        if (vVar != null && !z16) {
            vVar.j();
            cb1.v vVar2 = this.f70493y;
            if (vVar2.f21684b != null) {
                vVar2.c().setVisibility(4);
                com.tencent.mm.sdk.platformtools.m2.j("AppBrandCapsuleBarManager", "hideCapsuleBar", null);
            }
        }
        boolean zShouldInLargeScreenCompatMode = k0().shouldInLargeScreenCompatMode();
        com.tencent.mm.plugin.appbrand.widget.q qVar = this.f70478r;
        if (zShouldInLargeScreenCompatMode) {
            int width = d0().getWidth();
            int height = d0().getHeight();
            if (qVar.getWidth() > 0 && qVar.getHeight() > 0 && width > 0 && height > 0) {
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                ArrayList arrayList = new ArrayList();
                arrayList.add(config);
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(height));
                arrayList.add(Integer.valueOf(width));
                Object obj = new Object();
                Collections.reverse(arrayList);
                ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/page/ScreenshotDrawableTraversal", "getScreenshotBitmapForChildView", "(Landroid/view/ViewGroup;II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
                ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/appbrand/page/ScreenshotDrawableTraversal", "getScreenshotBitmapForChildView", "(Landroid/view/ViewGroup;II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                int childCount = qVar.getChildCount();
                for (int i16 = 0; i16 < childCount; i16++) {
                    com.tencent.mm.plugin.appbrand.page.ee.a(qVar.getChildAt(i16), qVar.getChildAt(i16), canvas);
                }
                bitmapB = bitmapCreateBitmap;
            }
        } else {
            bitmapB = com.tencent.mm.plugin.appbrand.page.ee.b(qVar);
        }
        cb1.v vVar3 = this.f70493y;
        if (vVar3 != null && !z16) {
            vVar3.i();
        }
        return bitmapB;
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public final void c1(boolean z16, String str, com.tencent.mm.plugin.appbrand.appcache.h8 h8Var) {
        if (z16) {
            y5.a(53, a0());
            return;
        }
        AppBrandInitConfigWC initConfig = a0();
        kotlin.jvm.internal.o.g(initConfig, "initConfig");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1906, 53);
        com.tencent.mm.plugin.appbrand.report.s0.i(initConfig.f72848d, com.tencent.mm.plugin.appbrand.appcache.g0.b(initConfig.f72851g) ? initConfig.N.f73023d : 0, initConfig.f72851g, 1906, 53, 1);
    }

    public final void c2() {
        if (!(a0().D1.c() || a0().E1) || U() == null) {
            return;
        }
        if (k21.t.b(this)) {
            this.f79172t2 = new k21.u(this, super.k0());
        } else {
            this.f79172t2 = new com.tencent.mm.plugin.appbrand.widget.halfscreen.f(this, super.k0());
        }
        if (((com.tencent.mm.plugin.appbrand.service.c0) this.f70473p) != null) {
            ((com.tencent.mm.plugin.appbrand.service.c0) this.f70473p).G0(k0());
        }
        com.tencent.mm.plugin.appbrand.page.h7 h7VarG2 = g2();
        if (h7VarG2 != null) {
            h7VarG2.O1(k0());
        }
    }

    public void d(ICommLibReader iCommLibReader) {
        int i16 = iCommLibReader instanceof AssetReader ? 2 : iCommLibReader.getF85410d().pkgVersion() == 0 ? 0 : 1;
        if (i16 != 1) {
            WALocalPubResUsageReportStruct wALocalPubResUsageReportStruct = new WALocalPubResUsageReportStruct();
            wALocalPubResUsageReportStruct.f59039d = wALocalPubResUsageReportStruct.b("Appid", this.f70470m, true);
            wALocalPubResUsageReportStruct.f59040e = wALocalPubResUsageReportStruct.b("Username", Q(), true);
            wALocalPubResUsageReportStruct.f59041f = A1();
            wALocalPubResUsageReportStruct.f59042g = this.f70472o.f72851g;
            if (this instanceof com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.t) {
                wALocalPubResUsageReportStruct.f59043h = wALocalPubResUsageReportStruct.b("InstanceId", hashCode() + "#Functional", true);
            } else {
                wALocalPubResUsageReportStruct.f59043h = wALocalPubResUsageReportStruct.b("InstanceId", String.valueOf(hashCode()), true);
            }
            wALocalPubResUsageReportStruct.f59044i = i16;
            wALocalPubResUsageReportStruct.f59045j = iCommLibReader.getF85410d().pkgVersion();
            if (com.tencent.mm.plugin.appbrand.appcache.h7.f71176d) {
                wALocalPubResUsageReportStruct.f59046k = 2L;
            } else {
                wALocalPubResUsageReportStruct.f59046k = com.tencent.mm.plugin.appbrand.appcache.h7.f71175c ? 1L : 0L;
            }
            wALocalPubResUsageReportStruct.k();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "[attachLibReader]" + iCommLibReader.getF85410d().pkgVersion(), null);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public void d1() {
        if (com.tencent.mm.plugin.appbrand.ui.t8.o(this)) {
            return;
        }
        super.d1();
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public com.tencent.mm.plugin.appbrand.pip.o0 e0() {
        com.tencent.mm.plugin.appbrand.pip.o0 o0VarE0 = super.e0();
        if (o0VarE0 != null) {
            com.tencent.mm.plugin.appbrand.pip.u0 u0Var = com.tencent.mm.plugin.appbrand.pip.u0.f82459a;
            if (o0VarE0.A != u0Var) {
                o0VarE0.A = u0Var;
                o0VarE0.f();
            }
            o0VarE0.C = com.tencent.mm.plugin.appbrand.pip.p0.INSTANCE;
        }
        return o0VarE0;
    }

    public final void e2() {
        this.f70469l1 = false;
        xb xbVar = this.f70464e;
        if (xbVar != null) {
            try {
                xbVar.k(this);
            } finally {
                if (xbVar instanceof AppBrandRuntimeContainerWC) {
                    ((AppBrandRuntimeContainerWC) xbVar).T();
                }
            }
        }
        O();
    }

    public final void f2(Runnable runnable) {
        if (runnable != null) {
            this.M.a(new y7(this, runnable));
        }
        O();
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public t8 g0() {
        return (com.tencent.mm.plugin.appbrand.service.c0) this.f70473p;
    }

    public com.tencent.mm.plugin.appbrand.page.h7 g2() {
        if (d0() == null || d0().getCurrentPage() == null) {
            return null;
        }
        return (com.tencent.mm.plugin.appbrand.page.h7) d0().getCurrentPage().getCurrentPageView();
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public final com.tencent.mm.plugin.appbrand.ui.tc h0() {
        return this.f70480s;
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    /* renamed from: h2 */
    public final com.tencent.mm.plugin.appbrand.page.t V() {
        if (this.A2 == null) {
            this.A2 = com.tencent.mm.plugin.appbrand.page.v.f82054a.a(com.tencent.mm.plugin.appbrand.task.v0.c(L1()));
        }
        return this.A2;
    }

    public com.tencent.mm.plugin.appbrand.game.preload.i i2() {
        if (this.I2[0] == null) {
            if (q0() || this.R) {
                return null;
            }
            synchronized (this.I2) {
                com.tencent.mm.plugin.appbrand.game.preload.i[] iVarArr = this.I2;
                if (iVarArr[0] == null) {
                    iVarArr[0] = new com.tencent.mm.plugin.appbrand.game.preload.i(this);
                }
            }
        }
        return this.I2[0];
    }

    public t31.b j2() {
        if (this.Q2 == null && !q0()) {
            if (a0().f28816z == 19) {
                t31.b bVar = t31.b.f360378a;
                this.Q2 = bVar;
                return bVar;
            }
            this.Q2 = new v7(this);
        }
        return this.Q2;
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public nb1.g k0() {
        nb1.g windowAndroid;
        xb xbVar = this.f70464e;
        if (xbVar == null || (windowAndroid = xbVar.getWindowAndroid()) == null) {
            return super.k0();
        }
        ge.p pVar = this.f79172t2;
        if (pVar == null || !(pVar instanceof nb1.p)) {
            return windowAndroid;
        }
        if (!((nb1.p) pVar).shouldInLargeScreenCompatMode() && !(this.f79172t2 instanceof com.tencent.mm.plugin.appbrand.widget.halfscreen.f)) {
            return windowAndroid;
        }
        nb1.o oVar = this.T2;
        if (oVar == null || oVar.f309631d != windowAndroid || oVar.f309632e != this.f79172t2) {
            this.T2 = new nb1.o(windowAndroid, (nb1.p) this.f79172t2);
        }
        return this.T2;
    }

    @Override // ge.n, com.tencent.mm.plugin.appbrand.AppBrandRuntime
    /* renamed from: k2 */
    public AppBrandInitConfigWC a0() {
        return (AppBrandInitConfigWC) ((AppBrandInitConfigLU) this.f70472o);
    }

    public final ICommLibReader l2(boolean z16) {
        ICommLibReader iCommLibReader = (ICommLibReader) i1(ICommLibReader.class);
        if (iCommLibReader == null && z16) {
            throw new com.tencent.mm.plugin.appbrand.appstorage.q1();
        }
        return iCommLibReader;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public void m1(xb xbVar) {
        com.tencent.mm.plugin.appbrand.page.p5 currentPageView;
        super.m1(xbVar);
        Activity activityA = null;
        if (xbVar != 0) {
            H2(false);
            if (xbVar instanceof com.tencent.mm.plugin.appbrand.platform.window.activity.r0) {
                activityA = ((com.tencent.mm.plugin.appbrand.platform.window.activity.r0) xbVar).r();
            } else if (xbVar instanceof j5) {
                activityA = mt4.a.a(xbVar.getContext());
            }
            ((com.tencent.mm.plugin.appbrand.ui.y6) this.f70463d).setBaseContext(activityA);
            cb1.v vVar = this.f70493y;
            if (vVar != null) {
                Objects.requireNonNull(activityA);
                vVar.h(activityA);
            }
            boolean zM1 = com.tencent.mm.sdk.platformtools.x8.m1((Boolean) je.g.a("AppBrandRuntimeProfile|isFoldableDevice", new p7(this)), false);
            if ((k0().isLargeScreenWindow() || zM1) && !com.tencent.mm.plugin.appbrand.ui.c1.isBlackListing()) {
                this.f79172t2 = new com.tencent.mm.plugin.appbrand.ui.c1(this, k0().getOrientationHandler(), super.k0());
            } else {
                this.f79172t2 = new ge.o();
            }
            if (((com.tencent.mm.plugin.appbrand.service.c0) this.f70473p) != null) {
                ((com.tencent.mm.plugin.appbrand.service.c0) this.f70473p).G0(k0());
            }
            com.tencent.mm.plugin.appbrand.page.h7 h7VarG2 = g2();
            if (h7VarG2 != null) {
                h7VarG2.O1(k0());
                d0().b0(h7VarG2);
            }
            com.tencent.mm.plugin.appbrand.pip.o0 o0Var = this.f70481s1;
            if (o0Var != null) {
                com.tencent.mm.plugin.appbrand.pip.m.a(o0Var, k0());
            }
            if (d0() != null) {
                com.tencent.mm.plugin.appbrand.page.l5 l5VarD0 = d0();
                l5VarD0.getClass();
                Context context = activityA == null ? com.tencent.mm.sdk.platformtools.a3.f181960a : activityA;
                if (l5VarD0.getContext() instanceof MutableContextWrapper) {
                    ((MutableContextWrapper) l5VarD0.getContext()).setBaseContext(context);
                }
            }
            Configuration configuration = new Configuration(AppBrandUI.g7(activityA));
            Configuration configuration2 = this.f79165m2;
            if (configuration2 != null && pc1.a.a(this, configuration2, configuration)) {
                this.Y = true;
            }
            this.f79165m2 = configuration;
            if (this.f79166n2 == null && o0()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "setRuntimeContainer != NULL, appId:%s, retry initFloatBallHelper", this.f70470m);
                t2();
            }
            com.tencent.mm.plugin.appbrand.floatball.u uVar = this.f79166n2;
            if (uVar != null) {
                uVar.e(true);
            }
            if (this.f79167o2 == null && o0()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "setRuntimeContainer != NULL, appId:%s, retry initMultiTaskHelper", this.f70470m);
                u2();
            }
            if (fa1.b.f227592a) {
                this.f70491x0 = new com.tencent.mm.plugin.appbrand.ui.d7(this.f70463d, this);
                return;
            }
            return;
        }
        this.f70491x0 = null;
        ((com.tencent.mm.plugin.appbrand.ui.y6) this.f70463d).setBaseContext(com.tencent.mm.sdk.platformtools.a3.f181960a);
        if (((com.tencent.mm.plugin.appbrand.service.c0) this.f70473p) != null) {
            ((com.tencent.mm.plugin.appbrand.service.c0) this.f70473p).G0(null);
        }
        if (d0() != null) {
            com.tencent.mm.plugin.appbrand.page.l5 l5VarD02 = d0();
            kotlin.jvm.internal.o.g(l5VarD02, "<this>");
            Iterator itH0 = l5VarD02.h0(true);
            while (true) {
                com.tencent.mm.plugin.appbrand.page.e4 e4Var = (com.tencent.mm.plugin.appbrand.page.e4) itH0;
                if (!e4Var.hasNext()) {
                    break;
                }
                com.tencent.mm.plugin.appbrand.page.u2 u2Var = (com.tencent.mm.plugin.appbrand.page.u2) e4Var.next();
                if (u2Var instanceof jd.h ? true : u2Var instanceof com.tencent.mm.plugin.appbrand.page.l8) {
                    u2Var.getCurrentPageView().O1(null);
                } else if (u2Var instanceof com.tencent.mm.plugin.appbrand.page.x1) {
                    com.tencent.mm.plugin.appbrand.page.x1 x1Var = (com.tencent.mm.plugin.appbrand.page.x1) u2Var;
                    x1Var.getClass();
                    Iterator it = ((HashMap) x1Var.f82135q1).values().iterator();
                    while (it.hasNext()) {
                        ((com.tencent.mm.plugin.appbrand.page.p5) it.next()).O1(null);
                    }
                }
            }
            List<com.tencent.mm.plugin.appbrand.page.p5> preloadedPageView = l5VarD02.getPreloadedPageView();
            if (preloadedPageView != null) {
                Iterator<T> it5 = preloadedPageView.iterator();
                while (it5.hasNext()) {
                    ((com.tencent.mm.plugin.appbrand.page.p5) it5.next()).O1(null);
                }
            }
            com.tencent.mm.plugin.appbrand.page.u2 currentPage = l5VarD02.getCurrentPage();
            if (currentPage != null && (currentPageView = currentPage.getCurrentPageView()) != null) {
                l5VarD02.b0(currentPageView);
            }
            com.tencent.mm.plugin.appbrand.page.l5 l5VarD03 = d0();
            Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            l5VarD03.getClass();
            if (context2 == null) {
                context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            }
            if (l5VarD03.getContext() instanceof MutableContextWrapper) {
                ((MutableContextWrapper) l5VarD03.getContext()).setBaseContext(context2);
            }
        }
        com.tencent.mm.plugin.appbrand.pip.o0 o0Var2 = this.f70481s1;
        if (o0Var2 != null) {
            com.tencent.mm.plugin.appbrand.pip.m.a(o0Var2, null);
        }
        cb1.v vVar2 = this.f70493y;
        if (vVar2 != null) {
            vVar2.h(com.tencent.mm.sdk.platformtools.a3.f181960a);
        }
        this.f79172t2 = new ge.o();
        this.T2 = null;
        if (this.M != null) {
            E0();
        }
        com.tencent.mm.plugin.appbrand.ui.tc tcVar = this.f70480s;
        if (tcVar != null && (tcVar instanceof com.tencent.mm.plugin.appbrand.ui.ka)) {
            com.tencent.mm.plugin.appbrand.ui.ka kaVar = (com.tencent.mm.plugin.appbrand.ui.ka) tcVar;
            Context context3 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            if (kaVar.getContext() != null && (kaVar.getContext() instanceof MutableContextWrapper)) {
                Context context4 = kaVar.getContext();
                kotlin.jvm.internal.o.e(context4, "null cannot be cast to non-null type android.content.MutableContextWrapper");
                ((MutableContextWrapper) context4).setBaseContext(context3);
            }
        }
        com.tencent.mm.plugin.appbrand.floatball.u uVar2 = this.f79166n2;
        if (uVar2 != null) {
            uVar2.e(false);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:70:0x002c
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public com.tencent.mm.plugin.appbrand.magicbrush_frame.appbrand_host.a m2() {
        /*
            r5 = this;
            r0 = 0
            com.tencent.mm.plugin.appbrand.magicbrush_frame.appbrand_host.a[] r1 = r5.K2     // Catch: java.lang.Throwable -> L3f
            r1 = r1[r0]     // Catch: java.lang.Throwable -> L3f
            if (r1 != 0) goto L31
            boolean r1 = r5.q0()     // Catch: java.lang.Throwable -> L3f
            if (r1 != 0) goto L2f
            boolean r1 = r5.R     // Catch: java.lang.Throwable -> L3f
            if (r1 == 0) goto L12
            goto L2f
        L12:
            com.tencent.mm.plugin.appbrand.magicbrush_frame.appbrand_host.a[] r1 = r5.K2     // Catch: java.lang.Throwable -> L3f
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L3f
            com.tencent.mm.plugin.appbrand.magicbrush_frame.appbrand_host.a[] r2 = r5.K2     // Catch: java.lang.Throwable -> L2c
            r3 = r2[r0]     // Catch: java.lang.Throwable -> L2c
            if (r3 != 0) goto L24
            com.tencent.mm.plugin.appbrand.magicbrush_frame.appbrand_host.b r3 = new com.tencent.mm.plugin.appbrand.magicbrush_frame.appbrand_host.b     // Catch: java.lang.Throwable -> L2c
            r3.<init>(r5)     // Catch: java.lang.Throwable -> L2c
            r2[r0] = r3     // Catch: java.lang.Throwable -> L2c
            r2 = 1
            goto L25
        L24:
            r2 = r0
        L25:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L27
            goto L32
        L27:
            r0 = move-exception
            r4 = r2
            r2 = r0
            r0 = r4
            goto L2d
        L2c:
            r2 = move-exception
        L2d:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L2c
            throw r2     // Catch: java.lang.Throwable -> L3f
        L2f:
            r0 = 0
            return r0
        L31:
            r2 = r0
        L32:
            com.tencent.mm.plugin.appbrand.magicbrush_frame.appbrand_host.a[] r1 = r5.K2     // Catch: java.lang.Throwable -> L3c
            r0 = r1[r0]     // Catch: java.lang.Throwable -> L3c
            if (r2 == 0) goto L3b
            r5.K2()
        L3b:
            return r0
        L3c:
            r1 = move-exception
            r0 = r2
            goto L40
        L3f:
            r1 = move-exception
        L40:
            if (r0 == 0) goto L45
            r5.K2()
        L45:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.k6.m2():com.tencent.mm.plugin.appbrand.magicbrush_frame.appbrand_host.a");
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:127:? A[RETURN, SYNTHETIC] */
    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void n() {
        /*
            Method dump skipped, instructions count: 379
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.k6.n():void");
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public boolean n1() {
        xb xbVar;
        if (w2() && (xbVar = this.f70464e) != null && xbVar.m(this)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "shouldHandleSuspendTimeout skip for in stack fakeNative, appId:%s", this.f70470m);
            return false;
        }
        nd ndVar = this.f70487v1;
        if ((ndVar != null ? ndVar.f81087d : null) != null) {
            if ((ndVar != null ? ndVar.f81087d : null).g1()) {
                return false;
            }
        }
        return super.n1();
    }

    public com.tencent.mm.plugin.appbrand.magicbrush_frame.appbrand_host.a n2() {
        com.tencent.mm.plugin.appbrand.magicbrush_frame.appbrand_host.a aVar;
        com.tencent.mm.plugin.appbrand.magicbrush_frame.appbrand_host.a[] aVarArr = this.K2;
        com.tencent.mm.plugin.appbrand.magicbrush_frame.appbrand_host.a aVar2 = aVarArr[0];
        if (aVar2 != null) {
            return aVar2;
        }
        synchronized (aVarArr) {
            aVar = this.K2[0];
        }
        return aVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public boolean o1() {
        return !L1();
    }

    public fa1.c o2() {
        fa1.j jVar = this.f79167o2;
        if (jVar != null) {
            return jVar.f227604c;
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public boolean p1(Runnable runnable) {
        if (this.f70480s instanceof com.tencent.mm.plugin.appbrand.ui.sc) {
            h1(runnable, 3000L);
            return true;
        }
        if (!((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_appbrand_game_splashscreen, false)) {
            return false;
        }
        boolean z16 = P().f258361w;
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandRuntimeWC", "manualHideSplash:%b", Boolean.valueOf(z16));
        return z16;
    }

    @Override // ge.n, com.tencent.mm.plugin.appbrand.AppBrandRuntime
    /* renamed from: p2 */
    public com.tencent.mm.plugin.appbrand.page.l5 d0() {
        return (com.tencent.mm.plugin.appbrand.page.l5) ((de.a) this.f70476q);
    }

    public final v61.a0 q2() {
        if (this.H2 == null) {
            if (q0() || this.R) {
                return null;
            }
            synchronized (this.G2) {
                if (this.H2 == null) {
                    this.H2 = new v61.a0(this);
                }
            }
        }
        return this.H2;
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.y4
    public void r(int i16) {
        com.tencent.mm.plugin.appbrand.ui.tc tcVar = this.f70480s;
        if (tcVar instanceof com.tencent.mm.plugin.appbrand.launching.y4) {
            ((com.tencent.mm.plugin.appbrand.launching.y4) tcVar).r(i16);
        }
    }

    @Override // ge.n, com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public void r1(AppBrandInitConfig appBrandInitConfig) {
        k21.g gVar = this.f79178z2;
        boolean z16 = (gVar == null || gVar.f285773c == k21.j.DESTROYED) ? false : true;
        AppBrandInitConfigWC appBrandInitConfigWC = (AppBrandInitConfigWC) appBrandInitConfig;
        if (k21.t.c(appBrandInitConfigWC) && !z16) {
            k21.t.a(appBrandInitConfigWC);
        }
        AppBrandInitConfigWC appBrandInitConfigWCA0 = a0();
        if (appBrandInitConfigWCA0 != appBrandInitConfig && appBrandInitConfigWC.R1.f82713f == 1038) {
            appBrandInitConfigWC.U = null;
        }
        if (appBrandInitConfigWCA0.E1 || appBrandInitConfigWCA0.D1.c()) {
            appBrandInitConfigWC.E1 = true;
        }
        AppBrandLaunchReferrer appBrandLaunchReferrer = appBrandInitConfigWCA0.D;
        if (appBrandLaunchReferrer.f72894d == 1) {
            String str = appBrandLaunchReferrer.f72895e;
            if (!(str == null || str.length() == 0)) {
                AppBrandLaunchReferrer appBrandLaunchReferrer2 = appBrandInitConfigWC.D;
                if (appBrandLaunchReferrer2.f72894d != 1 || !kotlin.jvm.internal.o.b(appBrandLaunchReferrer2.f72895e, appBrandLaunchReferrer.f72895e)) {
                    String appId = appBrandLaunchReferrer.f72895e;
                    kotlin.jvm.internal.o.f(appId, "appId");
                    df0.a.b(new IPCString(appId), new hc1.r(), null);
                }
            }
        }
        super.r1(appBrandInitConfig);
        boolean z17 = a0().C1 != appBrandInitConfigWCA0.C1 && (a0().C1 == 1 || appBrandInitConfigWCA0.C1 == 1);
        if (z17) {
            this.Y = true;
        }
        if (appBrandInitConfigWC.f28801r1) {
            this.Y = true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "updateConfig %s, willRestart[%b], willRelaunch[%b], destroyed[%b], scene[%d], lastLaunchMode[%d], currentLaunchMode[%d], instanceId[%s], sessionId[%s]", this, Boolean.valueOf(this.Y), Boolean.valueOf(this.Z), Boolean.valueOf(q0()), Integer.valueOf(D1()), Integer.valueOf(appBrandInitConfigWCA0.C1), Integer.valueOf(a0().C1), appBrandInitConfigWC.f28808w, appBrandInitConfigWC.f28806v);
        com.tencent.mm.plugin.appbrand.jsapi.fakenative.z.g(this);
        if (this.Y || q0()) {
            return;
        }
        if (!ym5.l.c(appBrandInitConfigWC.f28808w, appBrandInitConfigWCA0.f28808w)) {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            int i16 = appBrandInitConfigWC.f72851g;
            int i17 = appBrandInitConfigWCA0.f72851g;
            if (i16 != i17) {
                this.Y = true;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "updateConfig %s, versionType changed[%d]->[%d], setWillRestart", this, Integer.valueOf(i17), Integer.valueOf(appBrandInitConfigWC.f72851g));
                return;
            }
            if (com.tencent.mm.plugin.appbrand.appcache.g0.b(i16)) {
                int i18 = appBrandInitConfigWC.L;
                int i19 = appBrandInitConfigWCA0.L;
                if (i18 != i19) {
                    this.Y = true;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "updateConfig %s, appVersion changed[%d]->[%d], setWillRestart", this, Integer.valueOf(i19), Integer.valueOf(appBrandInitConfigWC.L));
                    return;
                }
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandRuntimeWC", "updateConfig %s, newConfig.instanceId changed, reset [%s]->[%s]", this, appBrandInitConfigWC.f28808w, appBrandInitConfigWCA0.f28808w);
            appBrandInitConfigWC.g(appBrandInitConfigWCA0.f28808w);
        }
        QualitySessionRuntime qualitySessionRuntimeB = com.tencent.mm.plugin.appbrand.report.quality.c.b(this.f70470m, true);
        Objects.requireNonNull(qualitySessionRuntimeB);
        qualitySessionRuntimeB.f83049n = false;
        com.tencent.mm.plugin.appbrand.report.quality.s.e(this, true, com.tencent.mm.plugin.appbrand.utils.t.b(a0().X1));
        he3.a.a("onNewConfig", this.f70470m, a0().V);
        Iterator it = this.f79159g2.iterator();
        while (it.hasNext()) {
            ((wb) it.next()).a(a0());
        }
        if (d0() != null) {
            com.tencent.mm.plugin.appbrand.page.l5 l5VarD0 = d0();
            l5VarD0.getReporter().f();
            l5VarD0.M = false;
            l5VarD0.N = false;
            l5VarD0.P = false;
            l5VarD0.U = null;
        }
        com.tencent.mm.plugin.appbrand.launching.n2.a(this);
        G2();
        c2();
        AppBrandInitConfigWC initConfigWC = a0();
        if (initConfigWC != null) {
            this.f79172t2.onInitConfigUpdated(initConfigWC);
            com.tencent.mm.plugin.appbrand.widget.h hVar = this.f79176x2;
            hVar.getClass();
            hVar.b(initConfigWC);
            com.tencent.mm.plugin.appbrand.jsapi.fakenative.c.f76161h.a(this, initConfigWC);
        }
        da daVar = this.f79177y2;
        daVar.getClass();
        kotlin.jvm.internal.o.g(initConfigWC, "initConfigWC");
        if ((daVar.f73147b.length() > 0) && !initConfigWC.D1.c() && 1038 != initConfigWC.R1.f82713f) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmbedHalfScreenWxaManager", "[onInitConfigUpdated] mark should re-show embedded wxa", null);
            daVar.f73149d.set(true);
        }
        com.tencent.mm.plugin.appbrand.report.f2 f2Var = this.f79173u2;
        f2Var.getClass();
        boolean zC = appBrandInitConfigWC.D1.c();
        com.tencent.luggage.sdk.launching.p pVar = com.tencent.luggage.sdk.launching.p.PRE_RENDER;
        if (zC) {
            f2Var.a(1);
            if (appBrandInitConfigWC.M1 != pVar) {
                f2Var.a(6);
                if (f2Var.f82768a) {
                    f2Var.a(8);
                }
                if (!f2Var.f82770c) {
                    f2Var.a(7);
                    if (f2Var.f82768a) {
                        f2Var.a(9);
                    }
                    f2Var.f82770c = true;
                }
            }
        }
        if (z17) {
            f2Var.a(4);
        }
        if (f2Var.f82769b != appBrandInitConfigWC.D1.c() && appBrandInitConfigWC.M1 != pVar) {
            if (appBrandInitConfigWC.D1.c()) {
                f2Var.a(3);
            } else {
                f2Var.a(2);
            }
        }
        if (appBrandInitConfigWC.M1 != pVar) {
            f2Var.f82769b = appBrandInitConfigWC.D1.c();
        }
        if (!appBrandInitConfigWC.D1.c()) {
            cb1.v vVar = this.f70493y;
            if (vVar.f21684b != null) {
                vVar.c().setAlpha(1.0f);
            }
            cb1.v vVar2 = this.f70493y;
            rd1.h0 h0Var = rd1.h0.HalfScreenConfig;
            vVar2.getClass();
            ((cb1.o) vVar2.f21689g.getValue()).e(true, h0Var);
        }
        D2(appBrandInitConfigWC, false);
        if (this.Z && appBrandInitConfigWC.n() == h21.f3.TRANSPARENT && this.f70478r != null) {
            Runnable runnable = (Runnable) this.P2.b();
            runnable.run();
            this.f70478r.post(runnable);
        }
    }

    @Override // ge.n, com.tencent.mm.plugin.appbrand.AppBrandRuntime
    /* renamed from: r2 */
    public AppBrandSysConfigWC i0() {
        return (AppBrandSysConfigWC) T(AppBrandSysConfigWC.class, false);
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public boolean s0() {
        AppBrandInitConfigWC appBrandInitConfigWCA0 = a0();
        return appBrandInitConfigWCA0 != null && appBrandInitConfigWCA0.D1.c() && appBrandInitConfigWCA0.D1.D == h21.e2.f258155d;
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public boolean s1() {
        return fa1.b.f227592a;
    }

    public final void s2(String targetAppId) {
        kotlin.jvm.internal.o.g(targetAppId, "targetAppId");
        if (x1()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.RuntimeMigrateRestartHelper", "handleStartMigrateTargetApp(" + this.f70470m + "), finish directly because prerender-ing", null);
            e2();
            return;
        }
        if (!com.tencent.mm.plugin.appbrand.appcache.g0.a(this.f70472o.f72851g)) {
            String str = a0().f28808w;
            kotlin.jvm.internal.o.f(str, "getWxaLaunchInstanceId(...)");
            df0.a.b(new RuntimeMigrateRestartHelper$MigrateRestartPreLaunchArgs(str, targetAppId), ke.f79212d, new me(this, targetAppId));
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.RuntimeMigrateRestartHelper", "handleStartMigrateTargetApp(" + this.f70470m + "), finish directly because versionType:" + this.f70472o.f72851g, null);
            e2();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public cb1.v t() {
        cb1.v vVar = new cb1.v(this);
        vVar.f21686d = new r7(this);
        return vVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public boolean t0() {
        AppBrandInitConfigWC appBrandInitConfigWCA0 = a0();
        if (appBrandInitConfigWCA0 != null) {
            return appBrandInitConfigWCA0.D1.c();
        }
        return false;
    }

    public final void t2() {
        if (w2() || cf.a(this)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandRuntimeWC", "initFloatBallHelper appId[%s], skip fakeNative", this.f70470m);
            return;
        }
        if (this.f79166n2 != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "initFloatBallHelper, destroy", null);
            this.f79166n2.d();
        }
        final com.tencent.mm.plugin.appbrand.floatball.u uVar = new com.tencent.mm.plugin.appbrand.floatball.u(this);
        this.f79166n2 = uVar;
        k6 k6Var = uVar.f73714a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandFloatBallLogic", "init, runtime:%s", k6Var.f70470m);
        k6Var.l(new com.tencent.mm.plugin.appbrand.floatball.v(uVar, k6Var));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandFloatBallLogic", "resume, runtime:%s", uVar.f73714a.f70470m);
        uVar.f(new com.tencent.mm.plugin.appbrand.floatball.z(uVar));
        ((rd5.t0) rd5.t0.f344539d).h(new com.tencent.mm.plugin.appbrand.floatball.x(uVar, k6Var), "FloatBallHelperThread");
        if (!uVar.f73716c || !fa1.b.a() || uVar.f73714a.w2() || uVar.f73714a.L1()) {
            return;
        }
        final vt.f0 f0Var = (vt.f0) ((wt.d0) bv4.n0.c(wt.d0.class));
        if (f0Var.ga(wt.b0.f416951g)) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandFloatBallLogic", "addFloatBallEduView wait init", null);
        uVar.f(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.floatball.u$$a
            @Override // java.lang.Runnable
            public final void run() {
                u uVar2 = uVar;
                uVar2.getClass();
                m2.j("MicroMsg.AppBrandFloatBallLogic", "addFloatBallEduView wait ui", null);
                uVar2.f73727n.postDelayed(new y(uVar2, f0Var), 1500L);
            }
        });
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public String toString() {
        return String.format(Locale.ENGLISH, "[AppBrandRuntimeWC::%s::%s::%d::@%d]", this.f70470m, Q(), Integer.valueOf(this.f70472o.f72851g), Integer.valueOf(hashCode()));
    }

    @Override // ge.n, com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public com.tencent.mm.plugin.appbrand.appstorage.t1 u() {
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            uc.f.f(com.tencent.mm.plugin.appbrand.appstorage.u1.class, new com.tencent.mm.plugin.appbrand.jsapi.file.b());
            com.tencent.mm.plugin.appbrand.jsapi.file.f fVar = (com.tencent.mm.plugin.appbrand.jsapi.file.f) T(com.tencent.mm.plugin.appbrand.jsapi.file.f.class, false);
            if (fVar == null) {
                fVar = (com.tencent.mm.plugin.appbrand.jsapi.file.f) V1(com.tencent.mm.plugin.appbrand.jsapi.file.f.class);
            }
            Objects.requireNonNull(fVar);
            return new com.tencent.mm.plugin.appbrand.jsapi.file.d(this, fVar);
        } finally {
            c("createFileSystem() cost %dms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        }
    }

    public final void u2() {
        if (w2() || cf.a(this)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandRuntimeWC", "initMultiTaskHelper appId[%s], skip fakeNative", this.f70470m);
            return;
        }
        if (this.f79167o2 != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "initMultiTaskHelper, destroy", null);
            fa1.j jVar = this.f79167o2;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMultiTaskLogic", "destroy, runtime:%s", jVar.f227603b.f70470m);
            if (jVar.f227604c != null) {
                jVar.f227604c.getClass();
            }
            jVar.f227603b = null;
        }
        fa1.j jVar2 = new fa1.j(this);
        this.f79167o2 = jVar2;
        if (jVar2.f227603b == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMultiTaskLogic", "init, runtime:%s", jVar2.f227603b.f70470m);
        jVar2.f227602a = jVar2.f227603b.f70470m;
        ((rd5.t0) rd5.t0.f344539d).h(jVar2.f227605d, "MultiTaskHelperThread");
    }

    public final void v2() {
        W0(com.tencent.mm.plugin.appbrand.networking.c0.class, com.tencent.mm.plugin.appbrand.networking.m0.INSTANCE);
        this.K.c(com.tencent.mm.plugin.appbrand.networking.d0.class);
        W0(com.tencent.mm.plugin.appbrand.networking.d0.class, new com.tencent.mm.plugin.appbrand.networking.h0(this));
        W0(c41.k.class, new z9());
        i6.a(this.f70470m);
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public boolean w0() {
        return fa1.b.f227594c;
    }

    public boolean w2() {
        return a0().U1;
    }

    public final void x2() {
        if (w1() || x1()) {
            a0().Y = true;
            new AppBrandRegisterTask(this, l2(false)).e();
        } else {
            new AppBrandRegisterTask(this, l2(false)).d();
        }
        k21.g gVar = this.f79178z2;
        if (gVar != null) {
            gVar.d();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public com.tencent.mm.plugin.appbrand.ui.tc y() {
        if (L1()) {
            com.tencent.mm.plugin.appbrand.game.preload.j jVarA = com.tencent.mm.plugin.appbrand.game.preload.j.a();
            jVarA.f73787f = 1;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WAGamePreloadStatisManager", "misPreload:%d", 1);
            AppBrandInitConfigWC appBrandInitConfigWCA0 = a0();
            jVarA.f73782a = appBrandInitConfigWCA0.f72848d;
            jVarA.f73783b = appBrandInitConfigWCA0.L;
            jVarA.f73784c = appBrandInitConfigWCA0.f72851g;
            jVarA.f73785d = appBrandInitConfigWCA0.f28816z + 1000;
            jVarA.f73786e = appBrandInitConfigWCA0.f72862a2.f83042d;
            int i16 = jVarA.f73784c;
            if (i16 == 0) {
                jVarA.f73784c = 1;
            } else if (i16 == 1) {
                jVarA.f73784c = 2;
            } else if (i16 == 2) {
                jVarA.f73784c = 3;
            }
            if (H1() != null) {
                jVarA.f73788g = H1().f82713f;
            }
            int i17 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_appbrand_game_splashscreen, false) ? 1 : 0;
            jVarA.f73790i = i17;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WAGamePreloadStatisManager", "mHasSplashScreen:%d", Integer.valueOf(i17));
        }
        com.tencent.mm.plugin.appbrand.ui.tc tcVarA = com.tencent.mm.plugin.appbrand.ui.r5.a(U(), this);
        tcVarA.m(a0().f72850f, a0().f72849e);
        tcVarA.setCanShowHideAnimation(false);
        if (tcVarA instanceof com.tencent.mm.plugin.appbrand.ui.e6) {
            ((com.tencent.mm.plugin.appbrand.ui.e6) tcVarA).setLoadingIconVisibility(true ^ TextUtils.isEmpty(a0().X1));
        }
        return tcVarA;
    }

    @Override // ge.n
    public final boolean y1() {
        return a0().f72883v2 && (super.y1() || (vs4.c.a() && yy0.o1.f440466p));
    }

    public final void y2(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "notifyRemovedToMMTaskManager(isForDestroy:%b), appId:%s", Boolean.valueOf(z16), this.f70470m);
        if (z16 || !q0()) {
            new LuggageRemoveTask(this, z16 || q0()).d();
            AppBrandInitConfigWC appBrandInitConfigWCA0 = a0();
            if (appBrandInitConfigWCA0 == null) {
                return;
            }
            AppBrandLaunchReferrer appBrandLaunchReferrer = appBrandInitConfigWCA0.D;
            if (appBrandLaunchReferrer.f72894d == 1) {
                String str = appBrandLaunchReferrer.f72895e;
                if (str == null || str.length() == 0) {
                    return;
                }
                String appId = appBrandLaunchReferrer.f72895e;
                kotlin.jvm.internal.o.f(appId, "appId");
                df0.a.b(new IPCString(appId), new hc1.r(), null);
            }
        }
    }

    @Override // ge.n
    public com.tencent.mm.plugin.appbrand.ui.fa z1() {
        List list = ((AppStartupPerformanceReportBundle) b(AppStartupPerformanceReportBundle.class)).f79535f;
        if (!com.tencent.mm.sdk.platformtools.x8.L0(list)) {
            Iterator it = list.iterator();
            long jMax = 0;
            while (it.hasNext()) {
                jMax = Math.max(jMax, ((kv_14609) it.next()).f82940o);
            }
            com.tencent.mm.plugin.appbrand.performance.h.d(this, 201, jMax);
        }
        if (DebuggerShell.f73159d) {
            return null;
        }
        return super.z1();
    }

    public void z2() {
        if (com.tencent.mm.plugin.appbrand.appcache.g0.b(this.f70472o.f72851g)) {
            j6 j6Var = (j6) this.D2.b();
            if (j6Var.f74051a.getAndSet(true) || !j6Var.f74052b.get()) {
                return;
            }
            ((j6$$a) j6Var.f74054d).run();
        }
    }

    public k6(j5 j5Var) {
        super((xb) j5Var);
        this.Z1 = new v55.n0(new k6$$a());
        this.f79153a2 = "";
        this.f79154b2 = new r61.b();
        this.f79157e2 = 0;
        this.f79159g2 = new LinkedList();
        this.f79160h2 = null;
        this.f79169q2 = new v55.p0(new v55.o0() { // from class: com.tencent.mm.plugin.appbrand.k6$$i
            @Override // v55.o0
            public final boolean a() {
                return k6.U1(this.f79193a);
            }
        });
        this.f79170r2 = 0;
        this.f79174v2 = new com.tencent.mm.plugin.appbrand.report.e2(this);
        this.f79175w2 = new com.tencent.mm.plugin.appbrand.widget.halfscreen.j0(this);
        this.f79176x2 = new com.tencent.mm.plugin.appbrand.widget.h(this);
        this.f79177y2 = new da(this);
        this.f79178z2 = null;
        this.D2 = new v55.x0(new v55.w0() { // from class: com.tencent.mm.plugin.appbrand.k6$$j
            @Override // v55.w0
            public final Object a() {
                boolean z16 = k6.W2;
                k6 k6Var = this.f79194a;
                k6Var.getClass();
                return new j6(k6Var);
            }
        }, null);
        this.G2 = new byte[0];
        this.I2 = new com.tencent.mm.plugin.appbrand.game.preload.i[]{null};
        this.J2 = new com.tencent.mm.plugin.appbrand.page.ve[]{null};
        this.K2 = new com.tencent.mm.plugin.appbrand.magicbrush_frame.appbrand_host.a[]{null};
        this.M2 = null;
        this.N2 = false;
        this.O2 = false;
        this.P2 = new v55.n0(new v55.m0() { // from class: com.tencent.mm.plugin.appbrand.k6$$k
            @Override // v55.m0
            public final Object a() {
                boolean z16 = k6.W2;
                k6 k6Var = this.f79195a;
                k6Var.getClass();
                return new y6(k6Var);
            }
        });
        nh5.a.g("AppBrandRuntimeWC's initial context should be AppBrandRuntimePersistentContextWrapper", this.f70463d instanceof com.tencent.mm.plugin.appbrand.ui.y6);
        this.f79173u2 = new com.tencent.mm.plugin.appbrand.report.f2();
        this.f70497z1 = W2;
        this.R2 = new l7(this);
        this.S2 = new LinkedBlockingQueue();
        this.U2 = new v55.x0(new v55.w0() { // from class: com.tencent.mm.plugin.appbrand.k6$$l
            @Override // v55.w0
            public final Object a() {
                boolean z16 = k6.W2;
                k6 k6Var = this.f79196a;
                k6Var.getClass();
                return new com.tencent.mm.plugin.appbrand.trade.d(k6Var);
            }
        }, null);
        this.V2 = new t7(this, true);
        m1(j5Var);
    }

    public k6(nb1.g gVar) {
        super(gVar);
        this.Z1 = new v55.n0(new k6$$a());
        this.f79153a2 = "";
        this.f79154b2 = new r61.b();
        this.f79157e2 = 0;
        this.f79159g2 = new LinkedList();
        this.f79160h2 = null;
        this.f79169q2 = new v55.p0(new v55.o0() { // from class: com.tencent.mm.plugin.appbrand.k6$$i
            @Override // v55.o0
            public final boolean a() {
                return k6.U1(this.f79193a);
            }
        });
        this.f79170r2 = 0;
        this.f79174v2 = new com.tencent.mm.plugin.appbrand.report.e2(this);
        this.f79175w2 = new com.tencent.mm.plugin.appbrand.widget.halfscreen.j0(this);
        this.f79176x2 = new com.tencent.mm.plugin.appbrand.widget.h(this);
        this.f79177y2 = new da(this);
        this.f79178z2 = null;
        this.D2 = new v55.x0(new v55.w0() { // from class: com.tencent.mm.plugin.appbrand.k6$$j
            @Override // v55.w0
            public final Object a() {
                boolean z16 = k6.W2;
                k6 k6Var = this.f79194a;
                k6Var.getClass();
                return new j6(k6Var);
            }
        }, null);
        this.G2 = new byte[0];
        this.I2 = new com.tencent.mm.plugin.appbrand.game.preload.i[]{null};
        this.J2 = new com.tencent.mm.plugin.appbrand.page.ve[]{null};
        this.K2 = new com.tencent.mm.plugin.appbrand.magicbrush_frame.appbrand_host.a[]{null};
        this.M2 = null;
        this.N2 = false;
        this.O2 = false;
        this.P2 = new v55.n0(new v55.m0() { // from class: com.tencent.mm.plugin.appbrand.k6$$k
            @Override // v55.m0
            public final Object a() {
                boolean z16 = k6.W2;
                k6 k6Var = this.f79195a;
                k6Var.getClass();
                return new y6(k6Var);
            }
        });
        nh5.a.g("AppBrandRuntimeWC's initial context should be AppBrandRuntimePersistentContextWrapper", this.f70463d instanceof com.tencent.mm.plugin.appbrand.ui.y6);
        this.f79173u2 = new com.tencent.mm.plugin.appbrand.report.f2();
        this.f70497z1 = W2;
        this.R2 = new l7(this);
        this.S2 = new LinkedBlockingQueue();
        this.U2 = new v55.x0(new v55.w0() { // from class: com.tencent.mm.plugin.appbrand.k6$$l
            @Override // v55.w0
            public final Object a() {
                boolean z16 = k6.W2;
                k6 k6Var = this.f79196a;
                k6Var.getClass();
                return new com.tencent.mm.plugin.appbrand.trade.d(k6Var);
            }
        }, null);
        this.V2 = new t7(this, true);
        m1(null);
    }
}
