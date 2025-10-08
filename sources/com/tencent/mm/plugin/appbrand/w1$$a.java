package com.tencent.mm.plugin.appbrand;

import android.os.SystemClock;
import android.system.ErrnoException;
import com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig;

/* loaded from: classes8.dex */
public final /* synthetic */ class w1$$a implements Runnable {
    @Override // java.lang.Runnable
    public final void run() throws Exception {
        if (rg0.j1.b().f345558p) {
            try {
                boolean z16 = com.tencent.mm.plugin.appbrand.ui.d4.g() && com.tencent.mm.plugin.appbrand.ui.d4.c();
                long j16 = AppBrandGlobalSystemConfig.b().N.f72829d;
                com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
                com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_APP_BRAND_PRUNE_PKG_NEXT_TIME_SEC_LONG;
                long jLongValue = ((Long) r2VarD.m(y2Var, 0L)).longValue();
                long jI1 = com.tencent.mm.sdk.platformtools.x8.i1();
                if (jI1 < jLongValue && !z16) {
                    long j17 = jI1 + j16;
                    if (j17 < jLongValue) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandPruner", "AccountScopedRunnable.run() invalid freq control mark, next:%d, now:%d, interval:%d", Long.valueOf(jLongValue), Long.valueOf(jI1), Long.valueOf(j16));
                        rg0.j1.u().d().x(y2Var, Long.valueOf(j17));
                        return;
                    }
                    return;
                }
                rg0.j1.u().d().x(y2Var, Long.valueOf(jI1 + j16));
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    com.tencent.mm.plugin.appbrand.appcache.l3.f71249a.run();
                    com.tencent.mm.plugin.appbrand.jsruntime.r1.d();
                    com.tencent.mm.plugin.appbrand.jsruntime.c2.b();
                    com.tencent.mm.plugin.appbrand.jsruntime.k1.b();
                    com.tencent.mm.plugin.appbrand.appcache.s3.c(SystemClock.elapsedRealtime() - jElapsedRealtime);
                    com.tencent.mm.plugin.appbrand.appcache.i3.f71199a.run();
                    ((com.tencent.mm.plugin.appbrand.appcache.c4) ((com.tencent.mm.plugin.appbrand.appcache.lb) bv4.n0.c(com.tencent.mm.plugin.appbrand.appcache.lb.class))).sa();
                    p11.b bVar = (p11.b) com.tencent.mm.plugin.appbrand.app.h9.Ma(p11.b.class);
                    if (bVar != null) {
                        bVar.G0();
                    }
                    hb1.g.b();
                    com.tencent.mm.plugin.appbrand.appstorage.r0.a();
                    com.tencent.mm.plugin.appbrand.appcache.g3.f71159a.run();
                    if (z16 && ((com.tencent.mm.plugin.appbrand.debugger.j0) bv4.n0.c(com.tencent.mm.plugin.appbrand.debugger.j0.class)) != null && com.tencent.mm.plugin.appbrand.appcache.o6.f71309b == null) {
                        com.tencent.mm.plugin.appbrand.appcache.o6.f71309b = kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), kotlinx.coroutines.p1.f293216c, null, new com.tencent.mm.plugin.appbrand.appcache.n6(false, null), 2, null);
                    }
                } catch (Throwable th6) {
                    com.tencent.mm.plugin.appbrand.appcache.s3.c(SystemClock.elapsedRealtime() - jElapsedRealtime);
                    throw th6;
                }
            } catch (Exception e16) {
                if (!(e16 instanceof ErrnoException)) {
                    throw e16;
                }
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandPruner", "runNow() get ErrnoException:%s", e16);
            }
        }
    }
}
