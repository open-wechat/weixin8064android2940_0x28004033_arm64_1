package com.tencent.mm.plugin.appbrand.task;

import android.os.SystemClock;
import android.util.Log;
import com.tencent.mm.plugin.appbrand.appcache.p7;
import com.tencent.mm.plugin.appbrand.service.r5;
import com.tencent.mm.plugin.appbrand.t9;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes8.dex */
public class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f83996d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r5 f83997e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.luggage.sdk.jsapi.component.service.u1 f83998f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f83999g;

    public w(v0 v0Var, r5 r5Var, com.tencent.luggage.sdk.jsapi.component.service.u1 u1Var, int i16) {
        this.f83996d = v0Var;
        this.f83997e = r5Var;
        this.f83998f = u1Var;
        this.f83999g = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16;
        try {
            m2.j("MicroMsg.AppBrandProcessPreloader[applaunch][preload]", "preInit start", null);
            AppBrandPreloadProfiler appBrandPreloadProfiler = (AppBrandPreloadProfiler) q.f83955e.get(this.f83996d);
            appBrandPreloadProfiler.getClass();
            appBrandPreloadProfiler.f83786i = SystemClock.elapsedRealtime();
            ((kz.a) ((lz.h) bv4.n0.c(lz.h.class))).getClass();
            com.tencent.mm.plugin.expansions.i0.f(true);
            x3.m(-2);
            try {
                p7.c(true);
                com.tencent.mm.plugin.appbrand.jsruntime.u1.a();
                com.tencent.mm.plugin.appbrand.jsruntime.u1.c();
                if (this.f83996d == v0.WAGAME) {
                    q.a(this.f83997e, this.f83998f);
                    m2.j("MicroMsg.AppBrandProcessPreloader[applaunch][preload]", "[wagame] misc preload done", null);
                } else {
                    je.c cVar = new je.c(new r(this), 2);
                    if (this.f83999g >= 2) {
                        s sVar = new s(this, cVar);
                        boolean z17 = t9.f83776a;
                        synchronized (t9.class) {
                            z16 = t9.f83777b;
                        }
                        if (z16) {
                            m2.j("MicroMsg.AppBrandProcessPreloader[applaunch][preload]", "XWebPreloader preloaded, trigger preloadAppBrandRuntime", null);
                            x3.h(sVar);
                        } else {
                            t9.c(new t(this, System.currentTimeMillis(), sVar));
                        }
                    } else {
                        m2.j("MicroMsg.AppBrandProcessPreloader[applaunch][preload]", "run: skip preload webView", null);
                        cVar.a();
                    }
                    u uVar = new u(this, cVar);
                    if (this.f83999g < 2) {
                        uVar.run();
                    } else {
                        ((rd5.t0) rd5.t0.f344539d).h(uVar, "MicroMsg.AppBrandProcessPreloader[applaunch][preload]_AppBrandServicePreloadWorker");
                    }
                }
            } catch (Throwable th6) {
                m2.e("MicroMsg.AppBrandProcessPreloader[applaunch][preload]", "skip preload runtime, load CommLib get exception %s", Log.getStackTraceString(th6));
                q.n(this.f83996d);
            }
        } finally {
            try {
            } finally {
            }
        }
    }
}
