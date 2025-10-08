package com.tencent.mm.plugin.appbrand.app;

import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import com.tencent.luggage.sdk.processes.LuggageServiceType;
import com.tencent.mm.plugin.appbrand.outerwidget.AppBrandOuterWidget;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

@cv4.b(dependencies = {n9.class})
/* loaded from: classes8.dex */
public final class h9 extends bv4.w implements j11.n0 {

    /* renamed from: d */
    public final v55.x0 f70775d = v55.x0.a(new v55.w0() { // from class: com.tencent.mm.plugin.appbrand.app.h9$$a
        @Override // v55.w0
        public final Object a() {
            h9 h9Var = this.f70779a;
            h9Var.requireAccountInitialized();
            String str = rg0.j1.u().h() + "AppBrandComm.db";
            int iHashCode = h9Var.hashCode();
            Map map = f.f70737a;
            HashMap map2 = (HashMap) f.f70737a;
            HashMap map3 = new HashMap(map2.size());
            for (final h hVar : map2.values()) {
                map3.put(Integer.valueOf(hVar.f70766a.hashCode()), new xu4.c0() { // from class: com.tencent.mm.plugin.appbrand.app.f$$w0
                    @Override // xu4.c0
                    public final String[] a() {
                        return hVar.f70767b;
                    }
                });
            }
            return yy0.l0.a(iHashCode, str, map3, true);
        }
    }, new v55.v0() { // from class: com.tencent.mm.plugin.appbrand.app.h9$$b
        @Override // v55.v0
        public final void a(Object obj) {
            ((yy0.k0) obj).A(this.f70780a.hashCode());
        }
    });

    /* renamed from: e */
    public final v55.x0 f70776e = new v55.x0(new h9$$c(), null);

    /* renamed from: f */
    public final v55.x0 f70777f = v55.x0.a(new h9$$d(), new h9$$e());

    /* renamed from: g */
    public final com.tencent.mm.plugin.appbrand.ui.a5 f70778g = com.tencent.mm.plugin.appbrand.ui.a5.INSTANCE;

    public static com.tencent.mm.plugin.appbrand.ui.a5 Ba() {
        if (aa() == null) {
            return null;
        }
        return aa().f70778g;
    }

    public static com.tencent.mm.plugin.appbrand.launching.e9 Ca() {
        return (com.tencent.mm.plugin.appbrand.launching.e9) Ma(com.tencent.mm.plugin.appbrand.launching.e9.class);
    }

    public static com.tencent.mm.plugin.appbrand.launching.m9 Fa() {
        return (com.tencent.mm.plugin.appbrand.launching.m9) Ma(com.tencent.mm.plugin.appbrand.launching.m9.class);
    }

    public static f21.e Ia() {
        Ra();
        return (f21.e) aa().f70776e.b();
    }

    public static com.tencent.mm.plugin.appbrand.appusage.w2 Ka() {
        return (com.tencent.mm.plugin.appbrand.appusage.w2) Ma(com.tencent.mm.plugin.appbrand.appusage.w2.class);
    }

    public static Object Ma(Class cls) {
        return (cls == h21.p3.class || cls == h21.s3.class) ? f.a(h21.s3.class) : f.a(cls);
    }

    public static com.tencent.mm.plugin.appbrand.appusage.f3 Na() {
        return (com.tencent.mm.plugin.appbrand.appusage.f3) Ma(com.tencent.mm.plugin.appbrand.appusage.f3.class);
    }

    public static h21.s3 Pa() {
        return (h21.s3) f.a(h21.s3.class);
    }

    public static boolean Ra() {
        if (!rg0.j1.a()) {
            return false;
        }
        aa().requireAccountInitialized();
        return true;
    }

    public static void Sa(String str, com.tencent.mm.plugin.appbrand.service.r5 r5Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SubCoreAppBrand", "AppBrandCompatCore tryPreloadNextTaskProcess (both waservice and wagame) reason[%s]", str);
        com.tencent.mm.plugin.appbrand.task.s0.B().O(LuggageServiceType.f29142e, r5Var);
        com.tencent.mm.plugin.appbrand.task.s0.B().O(LuggageServiceType.f29143f, r5Var);
    }

    public static h9 aa() {
        return (h9) bv4.n0.c(h9.class);
    }

    public static com.tencent.mm.plugin.appbrand.task.checkdemo.d da() {
        return (com.tencent.mm.plugin.appbrand.task.checkdemo.d) Ma(com.tencent.mm.plugin.appbrand.task.checkdemo.d.class);
    }

    public static com.tencent.mm.plugin.appbrand.appstorage.n fa() {
        return (com.tencent.mm.plugin.appbrand.appstorage.n) Ma(com.tencent.mm.plugin.appbrand.appstorage.n.class);
    }

    public static com.tencent.mm.plugin.appbrand.appcache.z9 ga() {
        return (com.tencent.mm.plugin.appbrand.appcache.z9) Ma(com.tencent.mm.plugin.appbrand.appcache.z9.class);
    }

    public static f21.d ma() {
        Ra();
        return (f21.d) aa().f70777f.b();
    }

    public static yy0.k0 sa() {
        if (Ra()) {
            return (yy0.k0) aa().f70775d.b();
        }
        return null;
    }

    public static h21.u ya() {
        return (h21.u) Ma(h21.u.class);
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        h21.q3.f();
        this.f70778g.getClass();
        SimpleDateFormat simpleDateFormat = com.tencent.mm.plugin.appbrand.keylogger.f0.f79281a;
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j16 = com.tencent.mm.sdk.platformtools.a3.d().getLong("MMTempKeyStepLogger-Last-Clean-Time", 0L);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DefaultKeyStepLogger", "cleanOldLogs now:%d lastCleanTime:%d", Long.valueOf(jCurrentTimeMillis), Long.valueOf(j16));
            if (jCurrentTimeMillis - j16 >= 604800000) {
                ((rd5.t0) rd5.t0.f344539d).h(new com.tencent.mm.plugin.appbrand.keylogger.d0(), "MMTempKeyStepLogger#cleanOldLogs");
            }
        }
        com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.u uVar = com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.u.f73532a;
        p21.a aVar = p21.a.f323746a;
        aVar.a("MicroMsg.AppBrandMonitoredBluetoothDeviceService", "enableMonitorAsync");
        if (com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.u.f73533b) {
            ((rd5.t0) rd5.t0.f344539d).q(new com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.m(), "MicroMsg.AppBrandMonitoredBluetoothDeviceService");
        } else {
            aVar.b("MicroMsg.AppBrandMonitoredBluetoothDeviceService", "enableMonitorAsync, not in main process");
        }
        com.tencent.mm.plugin.appbrand.report.quality.u1.a();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        ol.j.f320412g.a(new j9(this));
        ((rd5.t0) rd5.t0.f344539d).p(com.tencent.mm.plugin.appbrand.widget.recent.u.f86782d);
        com.tencent.mm.plugin.appbrand.launching.teenmode.k kVar = com.tencent.mm.plugin.appbrand.launching.teenmode.k.f80342a;
        com.tencent.mm.plugin.appbrand.appusage.w2 w2Var = (com.tencent.mm.plugin.appbrand.appusage.w2) Ma(com.tencent.mm.plugin.appbrand.appusage.w2.class);
        if (w2Var != null) {
            w2Var.add(com.tencent.mm.plugin.appbrand.launching.teenmode.e.f80336d);
        }
        com.tencent.mm.plugin.appbrand.appusage.y5 y5Var = (com.tencent.mm.plugin.appbrand.appusage.y5) bv4.n0.c(com.tencent.mm.plugin.appbrand.appusage.y5.class);
        if (y5Var != null) {
            y5Var.add(com.tencent.mm.plugin.appbrand.launching.teenmode.g.f80338d);
        }
        com.tencent.mm.plugin.appbrand.launching.teenmode.k kVar2 = com.tencent.mm.plugin.appbrand.launching.teenmode.k.f80342a;
        ((rd5.t0) rd5.t0.f344539d).b(com.tencent.mm.plugin.appbrand.launching.teenmode.h.f80339d, "AppBrandTeenModeReporter");
        com.tencent.mm.plugin.appbrand.appstorage.s.f71910a.b();
        com.tencent.mm.plugin.appbrand.appstorage.c.f71746a.a();
        ht4.o0 o0Var = AppBrandOuterWidget.f81251a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandOuterWidget", "onLogin", null);
        Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
        try {
            AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context2);
            int[] appWidgetIds = appWidgetManager.getAppWidgetIds(new ComponentName(context2, (Class<?>) AppBrandOuterWidget.class));
            if (appWidgetIds.length != 0) {
                com.tencent.mm.plugin.appbrand.appusage.w2 w2Var2 = (com.tencent.mm.plugin.appbrand.appusage.w2) Ma(com.tencent.mm.plugin.appbrand.appusage.w2.class);
                if (w2Var2 != null) {
                    w2Var2.add(ee5.b.a("AppBrandWidgetUpdateCollectionList"), AppBrandOuterWidget.f81251a);
                }
                AppBrandOuterWidget.c(context2, appWidgetManager, appWidgetIds);
            }
        } catch (IllegalStateException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandOuterWidget", e16, "Direct Boot Mode, Widget update exception", new Object[0]);
        }
        com.tencent.mm.plugin.appbrand.launching.v6.f80392a.getClass();
        com.tencent.mm.plugin.appbrand.launching.h6.f79771c.a();
        com.tencent.mm.plugin.appbrand.launching.h6.f79772d.a();
        com.tencent.mm.plugin.appbrand.launching.h6.f79773e.a();
        ((kz.a) ((lz.h) bv4.n0.c(lz.h.class))).da("appbrand");
        di5.r rVar = ((id1.m) bv4.n0.c(id1.m.class)).f269336d;
        if (rVar != null) {
            com.tencent.mm.plugin.appbrand.launching.h6.f79774f.add(rVar);
        }
        ((rd5.t0) rd5.t0.f344539d).p(new com.tencent.mm.plugin.appbrand.utils.m(new h9$$f()));
        ((rd5.t0) rd5.t0.f344539d).g(new i9(this));
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        Map map = f.f70737a;
        aa().getClass();
        Ra();
        ((HashMap) f.f70737a).clear();
        this.f70776e.c();
        this.f70777f.c();
        this.f70775d.c();
        com.tencent.mm.plugin.appbrand.appusage.c1.f71990m = null;
        h21.q3.f258340e.c();
        n11.z.i().h();
        Set set = com.tencent.mm.plugin.appbrand.utils.s0.f85295a;
        if (zc1.k0.f443507a != null) {
            synchronized (zc1.k0.class) {
                if (zc1.k0.f443507a != null) {
                    zc1.k0.f443507a.removeCallbacksAndMessages(null);
                }
            }
        }
        ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Db(512);
        ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Hb(7);
        ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).vb(144);
        ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).vb(4224);
        ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Db(8);
        ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Hb(10);
        ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).vb(208);
        ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).vb(4240);
        this.f70778g.f84275d = Integer.MAX_VALUE;
        com.tencent.mm.plugin.appbrand.appstorage.z zVar = com.tencent.mm.plugin.appbrand.appstorage.f0.f71774h;
        long jLongValue = new rj.v(rg0.j1.b().h()).longValue();
        Map map2 = com.tencent.mm.plugin.appbrand.appstorage.f0.f71775i;
        synchronized (map2) {
            map2.remove(Long.valueOf(jLongValue));
            com.tencent.mm.sdk.platformtools.m2.j("AppBrandMMKVStorage", "onAccountRelease remove cache uin:" + jLongValue, null);
        }
        com.tencent.mm.plugin.appbrand.appstorage.e eVar = com.tencent.mm.plugin.appbrand.appstorage.f.f71766i;
        long jLongValue2 = new rj.v(rg0.j1.b().h()).longValue();
        StringBuilder sb6 = new StringBuilder(" onAccountRelease before clear cache uin:");
        sb6.append(jLongValue2);
        sb6.append("   CACHE size=");
        Map map3 = com.tencent.mm.plugin.appbrand.appstorage.f.f71767m;
        sb6.append(map3.size());
        sb6.append("  MULTI_WRITE_MODE_CACHE size=");
        Map map4 = com.tencent.mm.plugin.appbrand.appstorage.f.f71768n;
        sb6.append(map4.size());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandEncryptMMKVStorage", sb6.toString(), null);
        eVar.a(jLongValue2, "");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandEncryptMMKVStorage", " onAccountRelease after clear cache uin:" + jLongValue2 + "   CACHE size=" + map3.size() + "  MULTI_WRITE_MODE_CACHE size=" + map4.size(), null);
        com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.u uVar = com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.u.f73532a;
        p21.a aVar = p21.a.f323746a;
        aVar.a("MicroMsg.AppBrandMonitoredBluetoothDeviceService", "disableMonitorAsync");
        if (com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.u.f73533b) {
            ((rd5.t0) rd5.t0.f344539d).q(new com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.l(), "MicroMsg.AppBrandMonitoredBluetoothDeviceService");
        } else {
            aVar.b("MicroMsg.AppBrandMonitoredBluetoothDeviceService", "disableMonitorAsync, not in main process");
        }
        AppBrandOuterWidget.b();
        ((HashMap) sb1.b.f354414a).clear();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandDesktopDataHelper", "onAccountRelease", null);
        com.tencent.mm.plugin.appbrand.widget.recent.v.f86787b = null;
        com.tencent.mm.plugin.appbrand.widget.recent.v.f86788c = null;
        com.tencent.mm.plugin.appbrand.widget.recent.v.f86789d = null;
        ac1.w wVar = ac1.w.f2353a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShortLinkInfoCache", "clearAll", null);
        ac1.w.f2354b.c(-1);
        com.tencent.mm.plugin.appbrand.launching.v6.f80392a.getClass();
        com.tencent.mm.plugin.appbrand.launching.h6.f79771c.a();
        com.tencent.mm.plugin.appbrand.launching.h6.f79772d.a();
        com.tencent.mm.plugin.appbrand.launching.h6.f79773e.a();
        ((kz.a) ((lz.h) bv4.n0.c(lz.h.class))).da("appbrand");
        di5.r rVar = ((id1.m) bv4.n0.c(id1.m.class)).f269336d;
        if (rVar != null) {
            com.tencent.mm.plugin.appbrand.launching.h6.f79774f.remove(rVar);
        }
        synchronized (com.tencent.mm.plugin.appbrand.widget.recent.k.f86730b) {
            com.tencent.mm.plugin.appbrand.widget.recent.k.f86729a = null;
        }
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        com.tencent.mm.sdk.platformtools.a3.q();
    }
}
