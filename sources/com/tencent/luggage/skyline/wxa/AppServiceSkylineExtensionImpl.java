package com.tencent.luggage.skyline.wxa;

import android.util.Log;
import android.util.SparseArray;
import com.tencent.luggage.sdk.jsapi.component.service.x;
import com.tencent.luggage.sdk.jsapi.component.service.y;
import com.tencent.mm.plugin.appbrand.jsruntime.f0;
import com.tencent.mm.plugin.appbrand.jsruntime.l0;
import com.tencent.mm.plugin.appbrand.jsruntime.t;
import com.tencent.mm.plugin.appbrand.jsruntime.u;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.skyline.SkylineRuntime;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.concurrent.CopyOnWriteArraySet;
import ke.d1;
import ke.f1;
import ke.h1;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ne.a;
import ne.b;
import ne.c;
import ne.c1;
import ne.d;
import ne.f;
import ne.h;
import ne.i;
import ne.j;
import ne.j0;
import ne.l;
import ne.m0;
import ne.q;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/luggage/skyline/wxa/AppServiceSkylineExtensionImpl;", "Lcom/tencent/luggage/sdk/jsapi/component/service/y;", "luggage-skyline-ext_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class AppServiceSkylineExtensionImpl implements y {

    /* renamed from: a */
    public final x f29219a;

    /* renamed from: b */
    public final LinkedList f29220b;

    /* renamed from: c */
    public boolean f29221c;

    /* renamed from: d */
    public SkylineRuntime f29222d;

    /* renamed from: e */
    public volatile boolean f29223e;

    /* renamed from: f */
    public volatile boolean f29224f;

    /* renamed from: g */
    public volatile boolean f29225g;

    /* renamed from: h */
    public final LinkedList f29226h;

    /* renamed from: i */
    public boolean f29227i;

    /* renamed from: j */
    public boolean f29228j;

    /* renamed from: k */
    public boolean f29229k;

    /* renamed from: l */
    public boolean f29230l;

    /* renamed from: m */
    public final ArrayList f29231m;

    /* renamed from: n */
    public final Object f29232n;

    public AppServiceSkylineExtensionImpl(x appService) {
        o.g(appService, "appService");
        this.f29219a = appService;
        this.f29220b = new LinkedList();
        this.f29226h = new LinkedList();
        this.f29231m = new ArrayList();
        this.f29232n = new Object();
    }

    public static final void a(AppServiceSkylineExtensionImpl appServiceSkylineExtensionImpl, boolean z16) {
        f1 f1Var;
        CopyOnWriteArraySet copyOnWriteArraySet;
        SkylineRuntime skylineRuntime = appServiceSkylineExtensionImpl.f29222d;
        if (skylineRuntime != null) {
            skylineRuntime.clearJSBindings();
            skylineRuntime.release();
            SparseArray sparseArray = f1.f288598e;
            int iHashCode = skylineRuntime.hashCode();
            SparseArray sparseArray2 = f1.f288598e;
            synchronized (sparseArray2) {
                int iIndexOfKey = sparseArray2.indexOfKey(iHashCode);
                if (iIndexOfKey >= 0) {
                    Object objValueAt = sparseArray2.valueAt(iIndexOfKey);
                    sparseArray2.removeAt(iIndexOfKey);
                    f1Var = (f1) objValueAt;
                } else {
                    f1Var = null;
                }
            }
            if (f1Var != null && (copyOnWriteArraySet = f1Var.f288602d) != null) {
                copyOnWriteArraySet.clear();
            }
        }
        appServiceSkylineExtensionImpl.f29222d = null;
    }

    public final synchronized void b(Runnable runnable) {
        o.g(runnable, "runnable");
        SkylineRuntime skylineRuntime = this.f29222d;
        if (skylineRuntime == null) {
            this.f29220b.add(runnable);
        } else {
            skylineRuntime.waitForBootstrap(new a(runnable));
        }
    }

    public final SkylineRuntime c() {
        h1 h1Var = h1.f288621a;
        x appService = this.f29219a;
        o.g(appService, "appService");
        SkylineRuntime skylineRuntime = null;
        m2.j("SkylinePreloader", "useForAppService appService:" + appService + " useForAppService:" + h1.f288624d + " appService.componentId:" + appService.hashCode(), null);
        if (!h1.f288624d) {
            h1.f288624d = true;
            h1.f288625e = appService.hashCode();
            if (h1.f288623c == null) {
                m2.j("SkylinePreloader", "preloadSkylineRuntime", null);
                h1.f288623c = h1Var.a();
            }
            skylineRuntime = h1.f288623c;
            o.d(skylineRuntime);
        }
        return skylineRuntime == null ? h1Var.a() : skylineRuntime;
    }

    public final void d(x xVar, boolean z16) {
        t f139120e;
        if (z16 && !this.f29228j) {
            synchronized (this) {
                if (!this.f29228j) {
                    int iHashCode = hashCode();
                    m2.j("AppServiceSkylineExtensionImpl", "injectSkylineBindings " + iHashCode + " stack:" + Log.getStackTraceString(new Throwable()), null);
                    if (xVar.z() != null && j0.f310591a.a(xVar.z()) && (f139120e = xVar.getF139120e()) != null) {
                        l0 l0Var = (l0) f139120e.r0(l0.class);
                        f0 f0Var = (f0) f139120e.r0(f0.class);
                        if (l0Var != null && f0Var != null) {
                            this.f29227i = true;
                            SkylineRuntime skylineRuntimeC = this.f29222d;
                            if (skylineRuntimeC == null) {
                                skylineRuntimeC = c();
                                this.f29222d = skylineRuntimeC;
                            }
                            d1.f288582a.a(skylineRuntimeC.getRuntimePtr());
                            skylineRuntimeC.initResourceLoader(new c1(xVar));
                            skylineRuntimeC.initFileSystem(new m0(xVar));
                            skylineRuntimeC.initNativeHandler(new b(f0Var));
                            skylineRuntimeC.initMapHandler(new c(xVar));
                            skylineRuntimeC.waitForWindowReady(new d(iHashCode, this, xVar));
                            skylineRuntimeC.waitForWindowDestroy(new f(iHashCode, this, skylineRuntimeC));
                            skylineRuntimeC.waitForBootstrap(new h(this, xVar, iHashCode, f0Var));
                            skylineRuntimeC.waitForBootstrap(new i(this));
                            f0Var.post(new j(iHashCode, f139120e, skylineRuntimeC, l0Var));
                            u uVarR0 = f139120e.r0(com.tencent.mm.plugin.appbrand.jsruntime.y.class);
                            o.f(uVarR0, "getAddon(...)");
                            ((com.tencent.mm.plugin.appbrand.jsruntime.y) uVarR0).r(new l(iHashCode, this, skylineRuntimeC));
                            this.f29228j = true;
                        }
                    }
                }
            }
        }
        if (this.f29229k) {
            return;
        }
        e(new q(xVar));
        this.f29229k = true;
    }

    public final void e(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (this.f29223e) {
            runnable.run();
            return;
        }
        synchronized (this.f29226h) {
            this.f29226h.addLast(runnable);
        }
    }
}
