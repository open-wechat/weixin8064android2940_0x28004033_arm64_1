package com.tencent.mm.plugin.appbrand.page;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import com.tencent.luggage.skyline.wxa.AppServiceSkylineExtensionImpl;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.ReportStorageSizeTask;
import com.tencent.mm.plugin.appbrand.cf;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchFromNotifyReferrer;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.plugin.appbrand.config.WeAppHalfScreenStatusChangeListener;
import com.tencent.mm.plugin.appbrand.jsapi.video.event.AppBrandVideoPlayEvent;
import com.tencent.mm.plugin.appbrand.page.capsulebar.BaseAppBrandSingleCloseCapsuleBar;
import com.tencent.mm.plugin.appbrand.report.AppBrandRecommendStatObj;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public class l5 extends de.a implements o4 {

    /* renamed from: l1 */
    public static final /* synthetic */ int f81732l1 = 0;
    public FrameLayout K;
    public w1 L;
    public boolean M;
    public boolean N;
    public boolean P;
    public long Q;
    public long R;
    public long S;
    public String T;
    public String U;
    public final yd.n V;
    public final Deque W;

    /* renamed from: p0 */
    public String f81733p0;

    /* renamed from: x0 */
    public final IListener f81734x0;

    /* renamed from: y0 */
    public final qd[] f81735y0;

    static {
        int i16 = com.tencent.mm.plugin.appbrand.launching.ga.f79755a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.ModularizingPkgRetrieverContract", "<clinit>", null);
    }

    public l5(Context context, com.tencent.mm.plugin.appbrand.k6 k6Var) {
        super(context, k6Var);
        this.M = false;
        this.N = false;
        this.P = false;
        this.W = new LinkedList();
        if (getRuntime().L1()) {
            this.V = null;
        } else {
            yd.n nVar = new yd.n(this);
            this.V = nVar;
            xe1.n nVar2 = xe1.n.f422849a;
            nVar.f434811c = 2;
            nVar.f434812d = true;
            nVar.f434813e = true;
            if (com.tencent.mm.plugin.appbrand.ui.d4.g()) {
                setPageNavigationPushTimeout(com.tencent.mm.plugin.appbrand.ui.d4.d());
            }
        }
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f81734x0 = new IListener<AppBrandVideoPlayEvent>(b0Var) { // from class: com.tencent.mm.plugin.appbrand.page.AppBrandPageContainerWC$1
            {
                this.__eventId = 839890650;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                if (((AppBrandVideoPlayEvent) iEvent) == null) {
                    return false;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageContainerWC", "[weishi] receive weishi play event", null);
                int i16 = l5.f81732l1;
                l5 l5Var = this.f81316d;
                if (l5Var.K != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageContainerWC", "[weishi] hideWeishiCoverImageIfNeed", null);
                    FrameLayout frameLayout = l5Var.K;
                    com.tencent.mm.plugin.appbrand.k6 runtime = l5Var.getRuntime();
                    runtime.h1(new y4(l5Var, frameLayout), 300L);
                    l5Var.K = null;
                    com.tencent.mm.plugin.appbrand.ui.tc tcVar = runtime.f70480s;
                    if (tcVar instanceof com.tencent.mm.plugin.appbrand.ui.xc) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageContainerWC", "[weishi] hideWeishiCoverImageIfNeed, hide", null);
                        ((com.tencent.mm.plugin.appbrand.ui.xc) tcVar).h(true, "", null);
                    }
                }
                com.tencent.mm.plugin.appbrand.weishi.c.b();
                return false;
            }
        };
        this.f81735y0 = new qd[]{qd.APP_LAUNCH, qd.SWITCH_TAB, qd.RE_LAUNCH, qd.AUTO_RE_LAUNCH, qd.REDIRECT_TO};
        setDelegate(this);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.g3
    public void B() {
        w1 w1Var = this.L;
        if (w1Var == null) {
            super.B();
        } else {
            w1Var.dismiss();
            this.L = null;
        }
    }

    @Override // de.a, com.tencent.mm.plugin.appbrand.page.g3
    public void C() {
        View rootView;
        super.C();
        if (getCurrentPage() != null && getCurrentPage().getCurrentPageView() != null) {
            if (getRuntime().D1() == 1118) {
                if (this.M && !this.N) {
                    String strF1 = getCurrentPage().getCurrentPageView().f1();
                    String str = this.T;
                    if (str != null && str.equals(strF1)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageContainerWC", "statPageTime onBackground", null);
                        com.tencent.mm.plugin.appbrand.report.model.h hVar = ((h7) getCurrentPage().getCurrentPageView()).B1;
                        this.Q = hVar == null ? 0L : hVar.a();
                        this.N = true;
                    }
                }
                this.S = System.currentTimeMillis() - this.R;
                if (this.M && this.N && getRuntime().H1() != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageContainerWC", "report pageStayTime:%d, appStayTime:%d", Long.valueOf(this.Q), Long.valueOf(this.S));
                    long j16 = this.Q;
                    long j17 = this.S;
                    AppBrandRecommendStatObj appBrandRecommendStatObj = getRuntime().H1().f82719o;
                    if (appBrandRecommendStatObj != null) {
                        Set set = com.tencent.mm.plugin.appbrand.utils.s0.f85295a;
                        zc1.k0.a().postToWorker(new u11.e(1, j16, j17, appBrandRecommendStatObj));
                    }
                }
            }
            if (this.P && getRuntime().D1() == 1162 && System.currentTimeMillis() - this.R >= 3000) {
                AppBrandLaunchFromNotifyReferrer appBrandLaunchFromNotifyReferrer = getRuntime().a0().f72867f2;
                String str2 = appBrandLaunchFromNotifyReferrer.f72886d;
                int i16 = appBrandLaunchFromNotifyReferrer.f72888f;
                String str3 = appBrandLaunchFromNotifyReferrer.f72889g;
                String str4 = appBrandLaunchFromNotifyReferrer.f72890h;
                int i17 = appBrandLaunchFromNotifyReferrer.f72891i;
                String str5 = appBrandLaunchFromNotifyReferrer.f72892m;
                String str6 = this.U;
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                if (str6 == null) {
                    str6 = "";
                }
                if (!str6.equals(str3)) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19724, 4, 0, 0, Integer.valueOf(i17), 0, null, 0, 0, 0, str2, null, null, str3, 0, null, str4, Integer.valueOf(i16), null, null, str5);
                    this.U = str3;
                }
            }
        }
        com.tencent.mm.plugin.appbrand.widget.halfscreen.j0 j0Var = getRuntime().f79175w2;
        j0Var.f85929e.c();
        if (j0Var.e().c()) {
            com.tencent.mm.plugin.appbrand.k6 k6Var = j0Var.f85925a;
            com.tencent.mm.plugin.appbrand.xb xbVar = k6Var.f70464e;
            if (!kotlin.jvm.internal.o.b(xbVar != null ? xbVar.getActiveRuntime() : null, k6Var)) {
                l5 l5VarD0 = k6Var.d0();
                View viewFindViewById = (l5VarD0 == null || (rootView = l5VarD0.getRootView()) == null) ? null : rootView.findViewById(R.id.w_);
                yc1.e eVar = viewFindViewById instanceof yc1.e ? (yc1.e) viewFindViewById : null;
                if (eVar != null) {
                    eVar.setExternalHeaderVisibility(8);
                }
            }
            WeAppHalfScreenStatusChangeListener weAppHalfScreenStatusChangeListener = j0Var.e().f72945p;
            if (weAppHalfScreenStatusChangeListener != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeAppHalfScreenStatusChangeListener", "notifyHalfScreenPause", null);
                ResultReceiver resultReceiver = weAppHalfScreenStatusChangeListener.f72976e;
                if (resultReceiver != null) {
                    Bundle bundle = new Bundle();
                    h21.w2[] w2VarArr = h21.w2.f258406d;
                    bundle.putInt("action", 6);
                    resultReceiver.send(0, bundle);
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.g3
    public void D() {
        if (getPageCount() > 0) {
            getReporter().a((com.tencent.luggage.sdk.jsapi.component.b) getCurrentPage().getCurrentPageView());
        }
        w1 w1Var = this.L;
        if (w1Var != null) {
            w1Var.j();
            this.L = null;
        }
        IListener iListener = this.f81734x0;
        if (iListener != null) {
            iListener.dead();
        }
    }

    @Override // de.a, com.tencent.mm.plugin.appbrand.page.g3
    public void E() {
        View rootView;
        super.E();
        cb1.v vVar = getRuntime().f70493y;
        if (vVar.f21684b != null) {
            vVar.c().setBackgroundColor(0);
        }
        m0();
        com.tencent.mm.plugin.appbrand.widget.halfscreen.j0 j0Var = getRuntime().f79175w2;
        j0Var.k();
        j0Var.j();
        if (j0Var.e().c()) {
            com.tencent.mm.plugin.appbrand.k6 runtime = j0Var.f85925a;
            kotlin.jvm.internal.o.g(runtime, "runtime");
            l5 l5VarD0 = runtime.d0();
            View viewFindViewById = (l5VarD0 == null || (rootView = l5VarD0.getRootView()) == null) ? null : rootView.findViewById(R.id.w_);
            yc1.e eVar = viewFindViewById instanceof yc1.e ? (yc1.e) viewFindViewById : null;
            if (eVar != null) {
                eVar.setExternalHeaderVisibility(0);
            }
            WeAppHalfScreenStatusChangeListener weAppHalfScreenStatusChangeListener = j0Var.e().f72945p;
            if (weAppHalfScreenStatusChangeListener != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeAppHalfScreenStatusChangeListener", "notifyHalfScreenResume", null);
                ResultReceiver resultReceiver = weAppHalfScreenStatusChangeListener.f72976e;
                if (resultReceiver != null) {
                    Bundle bundle = new Bundle();
                    h21.w2[] w2VarArr = h21.w2.f258406d;
                    bundle.putInt("action", 5);
                    resultReceiver.send(0, bundle);
                }
            }
        }
    }

    @Override // de.a, com.tencent.mm.plugin.appbrand.page.g3
    public w4 F(u2 u2Var, u2 u2Var2) {
        db1.f fVar;
        w4 w4VarF = super.F(u2Var, u2Var2);
        getRuntime().j2().b(u2Var2.getCurrentUrl());
        yd.n nVar = this.V;
        if (nVar != null) {
            nVar.getClass();
            nVar.f434809a.post(new yd.k(nVar));
            p5 currentPageView = u2Var2.getCurrentPageView();
            if (currentPageView != null && (fVar = (db1.f) currentPageView.P0(db1.f.class)) != null) {
                fVar.V();
            }
        }
        return w4VarF;
    }

    @Override // de.a, com.tencent.mm.plugin.appbrand.page.g3
    public void G(u2 u2Var, u2 u2Var2, qd type) {
        p5 currentPageView;
        p5 currentPageView2;
        db1.f fVar;
        super.G(u2Var, u2Var2, type);
        w1 w1Var = this.L;
        if (w1Var != null) {
            w1Var.setVisibility(8);
            w1Var.j();
            this.L = null;
        }
        getRuntime().j2().b(u2Var2.getCurrentUrl());
        qd qdVar = qd.NAVIGATE_TO;
        yd.n nVar = this.V;
        if (nVar != null) {
            kotlin.jvm.internal.o.g(type, "type");
            qd qdVar2 = qd.SWITCH_TAB;
            String str = nVar.f434810b;
            g3 g3Var = nVar.f434809a;
            if (qdVar == type) {
                nVar.d(type);
                try {
                    if (g3Var.getPageCount() > nVar.f434811c) {
                        final yd.m mVar = new yd.m(nVar);
                        try {
                            u2Var2.M(new Runnable(mVar) { // from class: yd.o

                                /* renamed from: d, reason: collision with root package name */
                                public final /* synthetic */ di5.a f434817d;

                                {
                                    kotlin.jvm.internal.o.g(mVar, "function");
                                    this.f434817d = mVar;
                                }

                                @Override // java.lang.Runnable
                                public final /* synthetic */ void run() {
                                    this.f434817d.invoke();
                                }
                            });
                        } catch (Throwable th6) {
                            th = th6;
                            com.tencent.mm.sdk.platformtools.m2.n("Luggage.WXA.AppBrandPageViewMemoryRecycleStrategy", th, "[wxa_reload]tryPauseRenderingOfInvisiblePages appId[" + str + "] type[" + type + "] maxKeepPageCount[" + nVar.f434811c + "] keepInvisbileTabbarPagesActive[" + nVar.f434812d + ']', new Object[0]);
                            currentPageView2 = u2Var2.getCurrentPageView();
                            if (currentPageView2 != null) {
                                fVar.V();
                            }
                            if (qdVar2 != type) {
                                g3Var.post(new yd.l(nVar, type));
                            }
                            if (u2Var == null) {
                                return;
                            } else {
                                return;
                            }
                        }
                    }
                } catch (Throwable th7) {
                    th = th7;
                }
            } else if (qdVar2 == type) {
                try {
                    if (!nVar.f434812d) {
                        u2 currentPage = g3Var.getCurrentPage();
                        if ((currentPage instanceof x1) && (currentPageView = ((x1) currentPage).getCurrentPageView()) != null) {
                            x1 x1Var = (x1) currentPage;
                            x1Var.getClass();
                            for (p5 p5Var : ((HashMap) x1Var.f82135q1).values()) {
                                if (kotlin.jvm.internal.o.b(currentPageView, p5Var)) {
                                    break;
                                }
                                kotlin.jvm.internal.o.d(p5Var);
                                db1.f fVar2 = (db1.f) p5Var.P0(db1.f.class);
                                if (fVar2 != null) {
                                    fVar2.b0();
                                }
                            }
                        }
                    }
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("Luggage.WXA.AppBrandPageViewMemoryRecycleStrategy", th8, "[wxa_reload]tryPauseRenderingOfInvisibleTabbarPages appId[" + str + "], switch[" + nVar.f434812d + ']', new Object[0]);
                }
            }
            currentPageView2 = u2Var2.getCurrentPageView();
            if (currentPageView2 != null && (fVar = (db1.f) currentPageView2.P0(db1.f.class)) != null) {
                fVar.V();
            }
            if (qdVar2 != type && qdVar != type) {
                g3Var.post(new yd.l(nVar, type));
            }
        }
        if (u2Var == null && type == qdVar && getRuntime().D1() == 1118 && this.M && !this.N) {
            String strF1 = u2Var.getCurrentPageView() == null ? "" : u2Var.getCurrentPageView().f1();
            String str2 = this.T;
            if (str2 == null || !str2.equals(strF1)) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageContainerWC", "statPageTime", null);
            this.Q = ((h7) u2Var.getCurrentPageView()).B1.a();
            this.N = true;
        }
    }

    @Override // de.a, com.tencent.mm.plugin.appbrand.page.g3
    public w4 H(u2 u2Var, u2 in6, qd type, String str, boolean z16) {
        w4 w4VarH = super.H(u2Var, in6, type, str, z16);
        if ((in6 instanceof x1) && cf.a(getRuntime())) {
            qe1.t tabBar = ((x1) in6).getTabBar();
            if (tabBar == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageContainerWC", "checkSinglePageModeLogic tab null", null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageContainerWC", "checkSinglePageModeLogic set tab gone", null);
                if (tabBar.getVisibility() == 0) {
                    tabBar.setVisibility(8);
                }
            }
        }
        com.tencent.mm.plugin.appbrand.weishi.c.a(getRuntime());
        yd.n nVar = this.V;
        if (nVar != null) {
            nVar.getClass();
            kotlin.jvm.internal.o.g(in6, "in");
            kotlin.jvm.internal.o.g(type, "type");
            nVar.c(in6);
        }
        return w4VarH;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.g3
    public void I(u2 u2Var, qd type) {
        com.tencent.mm.plugin.appbrand.widget.halfscreen.j0 j0Var = getRuntime().f79175w2;
        h7 pageView = (h7) u2Var.getCurrentPageView();
        j0Var.getClass();
        kotlin.jvm.internal.o.g(pageView, "pageView");
        kotlin.jvm.internal.o.g(type, "type");
        pageView.T1();
        com.tencent.mm.plugin.appbrand.report.quality.f1 f1Var = getRuntime().F2;
        com.tencent.mm.plugin.appbrand.report.quality.b1 b1Var = f1Var == null ? null : f1Var.f83107d;
        if (b1Var != null) {
            h7 page = (h7) u2Var.getCurrentPageView();
            kotlin.jvm.internal.o.g(page, "page");
            if (!b1Var.f83068b || b1Var.c(page)) {
                return;
            }
            b1Var.b(page, com.tencent.mm.plugin.appbrand.report.quality.h0.f83114d, b1Var.f83070d);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.g3
    public void K(qd type, u2 u2Var, u2 u2Var2) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageContainerWC", "[onPageSwitchCancel]", null);
        com.tencent.mm.plugin.appbrand.widget.halfscreen.j0 j0Var = getRuntime().f79175w2;
        j0Var.getClass();
        kotlin.jvm.internal.o.g(type, "type");
        com.tencent.mm.plugin.appbrand.k6 k6Var = j0Var.f85925a;
        if (j0Var.a(k6Var, type)) {
            AppBrandInitConfigWC appBrandInitConfigWCA0 = k6Var.a0();
            kotlin.jvm.internal.o.f(appBrandInitConfigWCA0, "getInitConfig(...)");
            if (((Boolean) j0Var.y(u2Var, u2Var2, appBrandInitConfigWCA0).f319907d).booleanValue()) {
                j0Var.r(!((Boolean) r4.f319908e).booleanValue(), false);
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.g3
    public void L(qd type, u2 u2Var, u2 u2Var2) {
        com.tencent.mm.plugin.appbrand.k6 k6Var;
        z zVar;
        super.L(type, u2Var, u2Var2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageContainerWC", "[onPageSwitchEnd]", null);
        if (getRuntime() == null) {
            return;
        }
        com.tencent.mm.plugin.appbrand.k6 runtime = getRuntime();
        boolean z16 = false;
        if (type == qd.AUTO_RE_LAUNCH) {
            v55.n0 n0Var = runtime.P2;
            Runnable runnable = (Runnable) n0Var.d();
            if (runnable != null) {
                runtime.f70478r.removeCallbacks(runnable);
                n0Var.reset();
            }
            runtime.c("onPageSwitchEnd getPageContainer().setTranslationY(0)", new Object[0]);
            runtime.d0().setTranslationY(0.0f);
        }
        com.tencent.mm.plugin.appbrand.widget.halfscreen.j0 j0Var = runtime.f79175w2;
        j0Var.getClass();
        kotlin.jvm.internal.o.g(type, "type");
        com.tencent.mm.plugin.appbrand.k6 k6Var2 = j0Var.f85925a;
        if (j0Var.a(k6Var2, type)) {
            AppBrandInitConfigWC appBrandInitConfigWCA0 = k6Var2.a0();
            kotlin.jvm.internal.o.f(appBrandInitConfigWCA0, "getInitConfig(...)");
            oh5.l lVarY = j0Var.y(u2Var, u2Var2, appBrandInitConfigWCA0);
            if (((Boolean) lVarY.f319907d).booleanValue()) {
                j0Var.r(((Boolean) lVarY.f319908e).booleanValue(), false);
            }
        }
        j0Var.k();
        if (!TextUtils.isEmpty(k6Var2.a0().f72880s2) && !j0Var.h(u2Var) && j0Var.f(u2Var2)) {
            z16 = true;
        }
        com.tencent.mm.plugin.appbrand.widget.h hVar = k6Var2.f79176x2;
        if (z16) {
            if (hVar != null) {
                AppBrandInitConfigWC appBrandInitConfigWCA02 = hVar.f85883a.a0();
                kotlin.jvm.internal.o.f(appBrandInitConfigWCA02, "getInitConfig(...)");
                hVar.b(appBrandInitConfigWCA02);
                return;
            }
            return;
        }
        if (hVar == null || (k6Var = hVar.f85883a) == null || (zVar = k6Var.f70485u1) == null) {
            return;
        }
        zVar.C();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.g3
    public void M(qd type, u2 u2Var, u2 u2Var2, float f16) throws Resources.NotFoundException {
        BaseAppBrandSingleCloseCapsuleBar baseAppBrandSingleCloseCapsuleBarC;
        if (getRuntime() == null) {
            return;
        }
        com.tencent.mm.plugin.appbrand.widget.halfscreen.j0 j0Var = getRuntime().f79175w2;
        j0Var.getClass();
        kotlin.jvm.internal.o.g(type, "type");
        com.tencent.mm.plugin.appbrand.k6 k6Var = j0Var.f85925a;
        if (j0Var.a(k6Var, type)) {
            AppBrandInitConfigWC appBrandInitConfigWCA0 = k6Var.a0();
            kotlin.jvm.internal.o.f(appBrandInitConfigWCA0, "getInitConfig(...)");
            oh5.l lVarY = j0Var.y(u2Var, u2Var2, appBrandInitConfigWCA0);
            if (((Boolean) lVarY.f319907d).booleanValue() && (baseAppBrandSingleCloseCapsuleBarC = j0Var.c()) != null) {
                Boolean bool = (Boolean) lVarY.f319908e;
                baseAppBrandSingleCloseCapsuleBarC.setHeaderAlpha(bool.booleanValue() ? f16 : 100 - f16);
                int color = baseAppBrandSingleCloseCapsuleBarC.getContext().getResources().getColor(baseAppBrandSingleCloseCapsuleBarC.h(R.color.aaw));
                if (!bool.booleanValue()) {
                    f16 = 100 - f16;
                }
                int iArgb = Color.argb((int) ((f16 * 255.0f) / 100), Color.red(color), Color.green(color), Color.blue(color));
                cb1.v vVar = k6Var.f70493y;
                if (vVar.f21684b != null) {
                    vVar.c().setBackgroundColor(iArgb);
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.g3
    public void N(qd type, u2 u2Var, u2 u2Var2) {
        super.N(type, u2Var, u2Var2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageContainerWC", "[onPageSwitchStart]", null);
        com.tencent.mm.plugin.appbrand.widget.halfscreen.j0 j0Var = getRuntime().f79175w2;
        j0Var.getClass();
        kotlin.jvm.internal.o.g(type, "type");
        HalfScreenConfig halfScreenConfigE = j0Var.e();
        if (!(halfScreenConfigE.c() && halfScreenConfigE.f72943n) || u2Var2 == null) {
            return;
        }
        u2Var2.setForceDisableMeasureCache(true);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.g3
    public void O() {
        new ReportStorageSizeTask().y(getRuntime().f70470m);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.g3
    public boolean Q(boolean z16) {
        if (!n0()) {
            return false;
        }
        q0();
        super.Q(z16);
        w6 w6VarY0 = this.f81561u.Y0();
        if (!z16 || !(w6VarY0 instanceof ne.w)) {
            return true;
        }
        ke.z1 z1Var = ((ne.w) w6VarY0).i0().f310641i;
        kotlin.jvm.internal.o.d(z1Var);
        z1Var.s();
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.g3
    public int S() {
        Resources resources;
        DisplayMetrics displayMetrics;
        Activity activityU = getRuntime().U();
        float f16 = (activityU == null || (resources = activityU.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) ? 0.0f : displayMetrics.density;
        float f17 = 20 * f16;
        float fB = (is4.a.B(com.tencent.mm.sdk.platformtools.a3.f181960a) / 5) - f17;
        float f18 = (100 * f16) + 0.5f;
        if (fB > 0.0f) {
            f17 = fB;
        }
        return (int) Math.min(f18, f17);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.g3
    public int T() {
        if (fa1.b.f227592a) {
            return (int) ((getContext().getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        }
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.g3
    public Object U(u2 u2Var) {
        return AnimationUtils.loadAnimation(getContext(), R.anim.e4);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.g3
    public Object V(u2 u2Var) {
        return AnimationUtils.loadAnimation(getContext(), R.anim.ed);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.g3
    public Object W(u2 u2Var) {
        return AnimationUtils.loadAnimation(getContext(), R.anim.ea);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.g3
    public Object X(u2 u2Var) {
        return AnimationUtils.loadAnimation(getContext(), R.anim.e6);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.g3
    public int Y(u2 u2Var) {
        return (cf.a(getRuntime()) || getRuntime().w2() || t(u2Var) != null || (Build.VERSION.SDK_INT >= 34 && !getRuntime().t0())) ? 0 : 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0058  */
    @Override // com.tencent.mm.plugin.appbrand.page.o4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean b(java.lang.String r3, com.tencent.mm.plugin.appbrand.page.qd r4, com.tencent.mm.plugin.appbrand.page.g3 r5, com.tencent.mm.plugin.appbrand.page.r4 r6) {
        /*
            r2 = this;
            nh5.a.f(r2, r5)
            com.tencent.mm.plugin.appbrand.k6 r5 = r2.getRuntime()
            com.tencent.mm.plugin.appbrand.page.qd[] r0 = r2.f81735y0
            boolean r0 = ym5.a.b(r0, r4)
            boolean r5 = ne.d1.b(r5, r3, r0)
            if (r5 == 0) goto L21
            ne.y0 r5 = new ne.y0
            com.tencent.mm.plugin.appbrand.k6 r0 = r2.getRuntime()
            r5.<init>(r6, r0)
            r2.q0()
        L1f:
            r6 = r5
            goto L35
        L21:
            boolean r5 = com.tencent.mm.plugin.appbrand.t9.f83776a
            java.lang.Class<com.tencent.mm.plugin.appbrand.t9> r5 = com.tencent.mm.plugin.appbrand.t9.class
            monitor-enter(r5)
            boolean r0 = com.tencent.mm.plugin.appbrand.t9.f83777b     // Catch: java.lang.Throwable -> L5d
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L5d
            if (r0 != 0) goto L35
            com.tencent.mm.plugin.appbrand.page.ye r5 = new com.tencent.mm.plugin.appbrand.page.ye
            com.tencent.mm.plugin.appbrand.k6 r0 = r2.getRuntime()
            r5.<init>(r6, r0)
            goto L1f
        L35:
            com.tencent.mm.plugin.appbrand.k6 r5 = r2.getRuntime()
            boolean r5 = r5.x1()
            r0 = 0
            if (r5 == 0) goto L43
            r6.setAnimationEnabled(r0)
        L43:
            com.tencent.mm.plugin.appbrand.k6 r5 = r2.getRuntime()
            da1.g r5 = r5.Q
            boolean r1 = r5.e()
            if (r1 != 0) goto L58
            com.tencent.mm.plugin.appbrand.page.c5 r4 = new com.tencent.mm.plugin.appbrand.page.c5
            r4.<init>(r2, r6)
            r5.c(r3, r4)
            goto L5b
        L58:
            r2.o0(r3, r4, r6, r0)
        L5b:
            r3 = 1
            return r3
        L5d:
            r3 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L5d
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.page.l5.b(java.lang.String, com.tencent.mm.plugin.appbrand.page.qd, com.tencent.mm.plugin.appbrand.page.g3, com.tencent.mm.plugin.appbrand.page.r4):boolean");
    }

    @Override // com.tencent.mm.plugin.appbrand.page.o4
    public boolean c(p5 p5Var, String str) {
        if (p5Var == null) {
            return false;
        }
        boolean zA = ne.d1.a(getRuntime(), str);
        if (!p5Var.m1() && !zA) {
            return true;
        }
        if (!p5Var.m1() || !zA) {
            return false;
        }
        ((LinkedList) this.W).pollFirst();
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.o4
    public u2 d(String str, qd qdVar, g3 g3Var, Callable callable) {
        if (qd.APP_LAUNCH == qdVar && getRuntime().w1()) {
            return new com.tencent.mm.plugin.appbrand.headless.m(getContext(), this);
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.o4
    public boolean e(String str) {
        boolean z16;
        if (!getRuntime().L1()) {
            AppServiceSkylineExtensionImpl appServiceSkylineExtensionImpl = (AppServiceSkylineExtensionImpl) ((com.tencent.mm.plugin.appbrand.service.c0) getRuntime().f70473p).H0(AppServiceSkylineExtensionImpl.class);
            if (((appServiceSkylineExtensionImpl == null || appServiceSkylineExtensionImpl.f29229k) ? false : true) && n0()) {
                ((com.tencent.mm.plugin.appbrand.service.c0) getRuntime().f70473p).Q0();
            }
            h21.h hVar = getRuntime().P().f258363y;
            String[] strArr = hVar.f258204b;
            if (((strArr.length == 1 && ym5.a.b(strArr, "skyline")) || ym5.l.c(hVar.f258203a, "skyline")) && !j61.h0.NAME.equals(str) && n0()) {
                return true;
            }
        }
        boolean z17 = com.tencent.mm.plugin.appbrand.t9.f83776a;
        synchronized (com.tencent.mm.plugin.appbrand.t9.class) {
            z16 = com.tencent.mm.plugin.appbrand.t9.f83777b;
        }
        if (z16) {
            return false;
        }
        com.tencent.mm.plugin.appbrand.t9.c(new e5(this, str));
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.g3
    public boolean f0(qd qdVar) {
        return qd.APP_LAUNCH == qdVar && ((Boolean) ((oh5.n) getRuntime().f79162j2.f83444c).getValue()).booleanValue();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.g3
    public boolean g0(u2 u2Var) {
        com.tencent.mm.plugin.appbrand.weishi.c.a(getRuntime());
        boolean[] zArr = {super.g0(u2Var), !getRuntime().w2(), !getRuntime().L1(), true, !cf.a(getRuntime())};
        for (int i16 = 0; i16 < 5; i16++) {
            if (!zArr[i16]) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageContainerWC", "[%s,%s]->shouldShowActionBarHomeButton: test fail cause #[%d] condition", u2Var.getAppId(), u2Var.getCurrentUrl(), Integer.valueOf(i16));
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m0() {
        /*
            r5 = this;
            com.tencent.mm.plugin.appbrand.page.u2 r0 = r5.getCurrentPage()
            if (r0 == 0) goto L93
            com.tencent.mm.plugin.appbrand.page.u2 r0 = r5.getCurrentPage()
            com.tencent.mm.plugin.appbrand.page.p5 r0 = r0.getCurrentPageView()
            if (r0 == 0) goto L93
            com.tencent.mm.plugin.appbrand.k6 r0 = r5.getRuntime()
            int r0 = r0.D1()
            r1 = 1118(0x45e, float:1.567E-42)
            r2 = 1
            if (r0 != r1) goto L7f
            com.tencent.mm.plugin.appbrand.k6 r0 = r5.getRuntime()
            com.tencent.mm.plugin.appbrand.report.AppBrandStatObject r0 = r0.H1()
            r1 = 0
            if (r0 != 0) goto L2a
            r0 = r1
            goto L34
        L2a:
            com.tencent.mm.plugin.appbrand.k6 r0 = r5.getRuntime()
            com.tencent.mm.plugin.appbrand.report.AppBrandStatObject r0 = r0.H1()
            com.tencent.mm.plugin.appbrand.report.AppBrandRecommendStatObj r0 = r0.f82719o
        L34:
            if (r0 == 0) goto L7f
            java.lang.String r3 = "MicroMsg.AppBrandPageContainerWC"
            java.lang.String r4 = "recommendStatObj is got"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r4, r1)
            java.lang.String r1 = r0.f82703h
            boolean r3 = android.text.TextUtils.isEmpty(r1)
            if (r3 != 0) goto L64
            java.lang.String r0 = r0.f82704i
            boolean r3 = android.text.TextUtils.isEmpty(r0)
            if (r3 != 0) goto L64
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r1)
            java.lang.String r1 = "?"
            r3.append(r1)
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r5.T = r0
            goto L77
        L64:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L6d
            r5.T = r1
            goto L77
        L6d:
            com.tencent.mm.plugin.appbrand.k6 r0 = r5.getRuntime()
            java.lang.String r0 = r0.X()
            r5.T = r0
        L77:
            r5.M = r2
            long r0 = java.lang.System.currentTimeMillis()
            r5.R = r0
        L7f:
            com.tencent.mm.plugin.appbrand.k6 r0 = r5.getRuntime()
            int r0 = r0.D1()
            r1 = 1162(0x48a, float:1.628E-42)
            if (r0 != r1) goto L93
            r5.P = r2
            long r0 = java.lang.System.currentTimeMillis()
            r5.R = r0
        L93:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.page.l5.m0():void");
    }

    public final boolean n0() {
        p5 currentPageView;
        u2 currentPage = getCurrentPage();
        if (currentPage != null && (currentPageView = currentPage.getCurrentPageView()) != null && currentPageView.m1()) {
            return true;
        }
        ne.f2 f2Var = (ne.f2) getRuntime().T(ne.f2.class, false);
        return f2Var != null && f2Var.b();
    }

    public final void o0(String str, qd qdVar, r4 r4Var, boolean z16) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(937, z16 ? 5 : 1);
        getRuntime().Q.c(str, new k5(this, r4Var, qdVar, str, z16));
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof u2) {
            se.a((u2) view);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.o4
    /* renamed from: p0 */
    public h7 a(g3 g3Var, String str) {
        boolean zA = ne.d1.a(getRuntime(), str);
        h7 h7Var = null;
        if (!TextUtils.isEmpty(this.f81733p0) && !zA) {
            synchronized (this.W) {
                Iterator it = this.W.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    h7 h7Var2 = (h7) it.next();
                    if (h7Var2 instanceof fd) {
                        it.remove();
                        h7Var = h7Var2;
                        break;
                    }
                }
            }
            return h7Var != null ? h7Var : new fd(this.f81733p0);
        }
        if (zA) {
            ((com.tencent.mm.plugin.appbrand.service.c0) getRuntime().f70473p).Q0();
        }
        synchronized (this.W) {
            Iterator it5 = this.W.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                h7 h7Var3 = (h7) it5.next();
                if (!(zA || h7Var3.m1()) || (zA && h7Var3.m1())) {
                    it5.remove();
                    h7Var = h7Var3;
                    break;
                }
            }
        }
        return h7Var != null ? h7Var : zA ? h7.e2((com.tencent.mm.plugin.appbrand.service.c0) getRuntime().f70473p) : new h7();
    }

    public final void q0() {
        t91.s0 s0Var = t91.x0.I;
        ConcurrentHashMap concurrentHashMap = ne.f1.f310563a;
        t91.p0 p0Var = new t91.p0();
        h7 h7VarE2 = null;
        com.tencent.mm.sdk.platformtools.m2.j("SkylineTextureManager", "registerHandler type:".concat("magic-brush-frame"), null);
        ne.f1.f310563a.put("magic-brush-frame", p0Var);
        AppServiceSkylineExtensionImpl appServiceSkylineExtensionImpl = (AppServiceSkylineExtensionImpl) ((com.tencent.mm.plugin.appbrand.service.c0) getRuntime().f70473p).H0(AppServiceSkylineExtensionImpl.class);
        com.tencent.mm.plugin.appbrand.service.c0 service = (com.tencent.mm.plugin.appbrand.service.c0) getRuntime().f70473p;
        appServiceSkylineExtensionImpl.getClass();
        kotlin.jvm.internal.o.g(service, "service");
        ne.j0.d(new ne.p(appServiceSkylineExtensionImpl, service));
        if (appServiceSkylineExtensionImpl.f29221c) {
            return;
        }
        synchronized (this.W) {
            Iterator it = this.W.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                h7 h7Var = (h7) it.next();
                if (h7Var.m1()) {
                    h7VarE2 = h7Var;
                    break;
                }
            }
        }
        if (h7VarE2 == null) {
            Iterator<p5> it5 = getPreloadedPageView().iterator();
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                p5 next = it5.next();
                if (next.m1()) {
                    h7VarE2 = (h7) next;
                    break;
                }
            }
        }
        if (h7VarE2 == null) {
            h7VarE2 = h7.e2((com.tencent.mm.plugin.appbrand.service.c0) getRuntime().f70473p);
            h7VarE2.X1(com.tencent.mm.plugin.appbrand.report.quality.m0.PreloadBeforeRuntimeInit);
            synchronized (this.W) {
                ((LinkedList) this.W).add(h7VarE2);
            }
        }
        h7VarE2.W1 = h7.d2(getRuntime()) ? 1 : 0;
        ne.s1 s1VarI0 = ((ne.w) h7VarE2.Y0()).i0();
        Objects.requireNonNull(s1VarI0);
        ne.j0.d(new d5(this, s1VarI0, appServiceSkylineExtensionImpl));
    }

    public void setWAAutoWebViewJs(String str) {
        this.f81733p0 = str;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.g3
    public final boolean u() {
        e4 e4Var;
        Iterator itH0 = h0(false);
        do {
            e4Var = (e4) itH0;
            if (!e4Var.hasNext()) {
                return false;
            }
        } while (!(((u2) e4Var.next()) instanceof com.tencent.mm.plugin.appbrand.headless.m));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0067  */
    @Override // com.tencent.mm.plugin.appbrand.page.g3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void v(java.lang.String r4) throws org.json.JSONException {
        /*
            r3 = this;
            java.lang.String r0 = r3.getAppId()
            y81.a r1 = com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch.stepPageInit
            com.tencent.mm.plugin.appbrand.keylogger.w.g(r0, r1)
            java.lang.String r0 = r3.getAppId()
            y81.a r1 = com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch.stepPageInitUIGroup
            com.tencent.mm.plugin.appbrand.keylogger.w.g(r0, r1)
            java.lang.String r0 = r3.getAppId()
            y81.a r1 = com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch.stepCreatePageUI
            com.tencent.mm.plugin.appbrand.keylogger.w.g(r0, r1)
            java.lang.String r0 = r3.getAppId()
            y81.a r1 = com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch.stepCreatePageUI_Game
            com.tencent.mm.plugin.appbrand.keylogger.w.g(r0, r1)
            java.lang.String r0 = r3.getAppId()
            y81.a r1 = com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch.stepPageInitUIGroup_Game
            com.tencent.mm.plugin.appbrand.keylogger.w.e(r0, r1)
            super.v(r4)
            java.lang.String r4 = r3.getAppId()
            y81.a r0 = com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch.stepCreatePageUI
            com.tencent.mm.plugin.appbrand.keylogger.w.e(r4, r0)
            java.lang.String r4 = r3.getAppId()
            y81.a r0 = com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch.stepPageInitUIGroup
            com.tencent.mm.plugin.appbrand.keylogger.w.e(r4, r0)
            java.lang.String r4 = r3.getAppId()
            y81.a r0 = com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch.stepCreatePageUI_Game
            com.tencent.mm.plugin.appbrand.keylogger.w.e(r4, r0)
            java.lang.String r4 = r3.getAppId()
            y81.a r0 = com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch.stepPageInitUIGroup_Game
            com.tencent.mm.plugin.appbrand.keylogger.w.e(r4, r0)
            com.tencent.mm.plugin.appbrand.k6 r4 = r3.getRuntime()
            com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC r4 = r4.i0()
            boolean r4 = r4.f28828w
            if (r4 != 0) goto L67
            r3.getRuntime()
            boolean r4 = com.tencent.mm.plugin.appbrand.k6.W2
            if (r4 == 0) goto L75
        L67:
            com.tencent.mm.plugin.appbrand.k6 r4 = r3.getRuntime()
            com.tencent.mm.plugin.appbrand.page.a5 r0 = new com.tencent.mm.plugin.appbrand.page.a5
            r0.<init>(r3)
            r1 = 10000(0x2710, double:4.9407E-320)
            r4.h1(r0, r1)
        L75:
            com.tencent.mm.plugin.appbrand.report.quality.h r4 = com.tencent.mm.plugin.appbrand.report.quality.c.f83077a     // Catch: java.lang.Throwable -> L7b
            r4.a(r3)     // Catch: java.lang.Throwable -> L7b
            goto L87
        L7b:
            r4 = move-exception
            java.lang.String r0 = "pagecontainerInitReport %s"
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            java.lang.String r1 = "MicroMsg.AppBrandPageContainerWC"
            com.tencent.mm.sdk.platformtools.m2.s(r1, r0, r4)
        L87:
            r3.m0()
            com.tencent.mm.plugin.appbrand.k6 r4 = r3.getRuntime()
            com.tencent.mm.plugin.appbrand.weishi.c.a(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.page.l5.v(java.lang.String):void");
    }

    @Override // com.tencent.mm.plugin.appbrand.page.g3
    public boolean w() {
        if (getRuntime().a0().Z) {
            return false;
        }
        return (getRuntime().L1() ^ true) || getRuntime().a0().D1.c() || cf.a(getRuntime());
    }

    @Override // de.a, com.tencent.mm.plugin.appbrand.page.g3
    public com.tencent.mm.plugin.appbrand.k6 getRuntime() {
        return (com.tencent.mm.plugin.appbrand.k6) super.getRuntime();
    }

    public l5(Context context, com.tencent.mm.plugin.appbrand.k6 k6Var, o4 o4Var) {
        super(context, k6Var);
        this.M = false;
        this.N = false;
        this.P = false;
        this.W = new LinkedList();
        if (getRuntime().L1()) {
            this.V = null;
        } else {
            yd.n nVar = new yd.n(this);
            this.V = nVar;
            xe1.n nVar2 = xe1.n.f422849a;
            nVar.f434811c = 2;
            nVar.f434812d = true;
            nVar.f434813e = true;
            if (com.tencent.mm.plugin.appbrand.ui.d4.g()) {
                setPageNavigationPushTimeout(com.tencent.mm.plugin.appbrand.ui.d4.d());
            }
        }
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f81734x0 = new IListener<AppBrandVideoPlayEvent>(b0Var) { // from class: com.tencent.mm.plugin.appbrand.page.AppBrandPageContainerWC$1
            {
                this.__eventId = 839890650;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                if (((AppBrandVideoPlayEvent) iEvent) == null) {
                    return false;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageContainerWC", "[weishi] receive weishi play event", null);
                int i16 = l5.f81732l1;
                l5 l5Var = this.f81316d;
                if (l5Var.K != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageContainerWC", "[weishi] hideWeishiCoverImageIfNeed", null);
                    FrameLayout frameLayout = l5Var.K;
                    com.tencent.mm.plugin.appbrand.k6 runtime = l5Var.getRuntime();
                    runtime.h1(new y4(l5Var, frameLayout), 300L);
                    l5Var.K = null;
                    com.tencent.mm.plugin.appbrand.ui.tc tcVar = runtime.f70480s;
                    if (tcVar instanceof com.tencent.mm.plugin.appbrand.ui.xc) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageContainerWC", "[weishi] hideWeishiCoverImageIfNeed, hide", null);
                        ((com.tencent.mm.plugin.appbrand.ui.xc) tcVar).h(true, "", null);
                    }
                }
                com.tencent.mm.plugin.appbrand.weishi.c.b();
                return false;
            }
        };
        this.f81735y0 = new qd[]{qd.APP_LAUNCH, qd.SWITCH_TAB, qd.RE_LAUNCH, qd.AUTO_RE_LAUNCH, qd.REDIRECT_TO};
        setDelegate(o4Var);
    }
}
