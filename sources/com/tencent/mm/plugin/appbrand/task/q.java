package com.tencent.mm.plugin.appbrand.task;

import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import com.tencent.mm.plugin.appbrand.appcache.p7;
import com.tencent.mm.plugin.appbrand.debugger.y1;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.service.r5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wcdb.core.Database;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes8.dex */
public abstract class q {

    /* renamed from: a */
    public static final z f83951a = new z();

    /* renamed from: b */
    public static final ConcurrentHashMap f83952b;

    /* renamed from: c */
    public static final ConcurrentHashMap f83953c;

    /* renamed from: d */
    public static final ConcurrentHashMap f83954d;

    /* renamed from: e */
    public static final ConcurrentHashMap f83955e;

    /* renamed from: f */
    public static boolean f83956f;

    /* renamed from: g */
    public static final r4 f83957g;

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        f83952b = concurrentHashMap;
        ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
        f83953c = concurrentHashMap2;
        ConcurrentHashMap concurrentHashMap3 = new ConcurrentHashMap();
        f83954d = concurrentHashMap3;
        f83955e = new ConcurrentHashMap();
        f83956f = false;
        v0 v0Var = v0.WAGAME;
        concurrentHashMap2.put(v0Var, new ConcurrentLinkedQueue());
        v0 v0Var2 = v0.WASERVICE;
        concurrentHashMap2.put(v0Var2, new ConcurrentLinkedQueue());
        concurrentHashMap3.put(v0Var, new ConcurrentLinkedQueue());
        concurrentHashMap3.put(v0Var2, new ConcurrentLinkedQueue());
        concurrentHashMap.put(v0Var, new HashSet());
        concurrentHashMap.put(v0Var2, new HashSet());
        f83957g = r4.H("MicroMsg.AppBrandProcessPreloader[applaunch][preload]");
    }

    public static void a(r5 r5Var, com.tencent.luggage.sdk.jsapi.component.service.u1 u1Var) {
        boolean z16;
        boolean z17;
        if (y1.d()) {
            if (d.a()) {
                m2.j("MicroMsg.AppBrandProcessPreloader[applaunch][preload]", "[PreloadWAGameABTest] forcePreload", null);
            }
            z16 = true;
        } else {
            m2.j("MicroMsg.AppBrandProcessPreloader[applaunch][preload]", "[PreloadWAGameABTest] hardcode disable preload for remote debug", null);
            z16 = false;
        }
        if (!z16) {
            m2.j("MicroMsg.AppBrandProcessPreloader[applaunch][preload]", "preloadNextRuntimeForWAGame disable preload", null);
            c(2, r5Var, v0.WAGAME);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(915, 32);
            return;
        }
        if (!d31.m.a()) {
            LinkedHashMap linkedHashMap = com.tencent.mm.plugin.appbrand.l.f79340b;
            synchronized (linkedHashMap) {
                Iterator it = linkedHashMap.values().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z17 = false;
                        break;
                    }
                    k6 k6Var = (k6) it.next();
                    if (k6Var != null && k6Var.L1()) {
                        z17 = true;
                        break;
                    }
                }
            }
            if (z17) {
                m2.e("MicroMsg.AppBrandProcessPreloader[applaunch][preload]", "preloadNextRuntimeForWAGame skip by hasRunningGames[TRUE]", null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(915, 31);
                c(2, r5Var, v0.WAGAME);
                return;
            }
        }
        try {
            i(v0.WAGAME, r5Var, u1Var);
        } catch (Exception e16) {
            m2.n("MicroMsg.AppBrandProcessPreloader[applaunch][preload]", e16, "preloadNextRuntimeOnUiThreadForWAGame exception.", new Object[0]);
        }
        c(r5.Q != r5Var ? 2 : 1, r5Var, v0.WAGAME);
    }

    public static synchronized boolean b(v0 v0Var) {
        if (!m(v0Var)) {
            return true;
        }
        com.tencent.mm.plugin.appbrand.service.c0 c0VarH = h(v0Var);
        h7 h7VarG = g(v0Var);
        if (v0Var == v0.WAGAME) {
            return c0VarH == null;
        }
        if (v0Var != v0.WASERVICE) {
            throw new IllegalStateException("not supported type: " + v0Var.name());
        }
        if (c0VarH != null && h7VarG != null) {
            z = false;
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0051 A[Catch: all -> 0x009b, TryCatch #0 {, blocks: (B:55:0x003f, B:57:0x0043, B:59:0x0049, B:61:0x0058, B:62:0x006e, B:60:0x0051), top: B:77:0x003f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void c(int r4, com.tencent.mm.plugin.appbrand.service.r5 r5, final com.tencent.mm.plugin.appbrand.task.v0 r6) {
        /*
            java.lang.String r0 = "MicroMsg.AppBrandProcessPreloader[applaunch][preload]"
            java.lang.String r1 = "preInit finished level:%d scene:%s, type:%s"
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r5, r6}
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)
            java.util.concurrent.ConcurrentHashMap r0 = com.tencent.mm.plugin.appbrand.task.q.f83955e
            java.lang.Object r0 = r0.get(r6)
            com.tencent.mm.plugin.appbrand.task.AppBrandPreloadProfiler r0 = (com.tencent.mm.plugin.appbrand.task.AppBrandPreloadProfiler) r0
            if (r0 == 0) goto L2a
            r0.getClass()
            long r1 = android.os.SystemClock.elapsedRealtime()
            r0.f83787m = r1
            com.tencent.mm.plugin.appbrand.task.q$$b r1 = new com.tencent.mm.plugin.appbrand.task.q$$b
            r1.<init>()
            r1.run()
        L2a:
            com.tencent.mm.plugin.report.service.g0 r0 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            com.tencent.mm.plugin.appbrand.task.v0 r1 = com.tencent.mm.plugin.appbrand.task.v0.WAGAME
            r2 = 1
            if (r6 != r1) goto L33
            r1 = 6
            goto L34
        L33:
            r1 = r2
        L34:
            r3 = 915(0x393, float:1.282E-42)
            r0.y(r3, r1)
            java.lang.Class<com.tencent.mm.plugin.appbrand.task.q> r0 = com.tencent.mm.plugin.appbrand.task.q.class
            monitor-enter(r0)
            r1 = 2
            if (r4 != r1) goto L51
            com.tencent.mm.plugin.appbrand.task.v0 r1 = com.tencent.mm.plugin.appbrand.task.v0.WASERVICE     // Catch: java.lang.Throwable -> L9b
            if (r6 != r1) goto L51
            com.tencent.mm.plugin.appbrand.page.h7 r3 = g(r6)     // Catch: java.lang.Throwable -> L9b
            if (r3 != 0) goto L51
            com.tencent.mm.plugin.appbrand.task.z r4 = com.tencent.mm.plugin.appbrand.task.q.f83951a     // Catch: java.lang.Throwable -> L9b
            com.tencent.mm.plugin.appbrand.task.c0 r3 = com.tencent.mm.plugin.appbrand.task.c0.PRELOADED     // Catch: java.lang.Throwable -> L9b
            r4.b(r1, r2, r3)     // Catch: java.lang.Throwable -> L9b
            goto L58
        L51:
            com.tencent.mm.plugin.appbrand.task.z r1 = com.tencent.mm.plugin.appbrand.task.q.f83951a     // Catch: java.lang.Throwable -> L9b
            com.tencent.mm.plugin.appbrand.task.c0 r2 = com.tencent.mm.plugin.appbrand.task.c0.PRELOADED     // Catch: java.lang.Throwable -> L9b
            r1.b(r6, r4, r2)     // Catch: java.lang.Throwable -> L9b
        L58:
            java.util.LinkedList r4 = new java.util.LinkedList     // Catch: java.lang.Throwable -> L9b
            java.util.concurrent.ConcurrentHashMap r1 = com.tencent.mm.plugin.appbrand.task.q.f83952b     // Catch: java.lang.Throwable -> L9b
            java.lang.Object r2 = r1.get(r6)     // Catch: java.lang.Throwable -> L9b
            java.util.Collection r2 = (java.util.Collection) r2     // Catch: java.lang.Throwable -> L9b
            r4.<init>(r2)     // Catch: java.lang.Throwable -> L9b
            java.lang.Object r1 = r1.get(r6)     // Catch: java.lang.Throwable -> L9b
            java.util.HashSet r1 = (java.util.HashSet) r1     // Catch: java.lang.Throwable -> L9b
            r1.clear()     // Catch: java.lang.Throwable -> L9b
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L9b
            java.util.Iterator r4 = r4.iterator()
        L73:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L85
            java.lang.Object r0 = r4.next()
            com.tencent.mm.plugin.appbrand.task.b0 r0 = (com.tencent.mm.plugin.appbrand.task.b0) r0
            if (r0 == 0) goto L73
            r0.onReady()
            goto L73
        L85:
            com.tencent.mm.plugin.appbrand.service.r5 r4 = com.tencent.mm.plugin.appbrand.service.r5.Q
            if (r4 != r5) goto L8a
            return
        L8a:
            com.tencent.mm.plugin.appbrand.task.q$$c r4 = new com.tencent.mm.plugin.appbrand.task.q$$c
            r4.<init>()
            android.os.Looper r5 = android.os.Looper.getMainLooper()
            android.os.MessageQueue r5 = r5.getQueue()
            r5.addIdleHandler(r4)
            return
        L9b:
            r4 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L9b
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.task.q.c(int, com.tencent.mm.plugin.appbrand.service.r5, com.tencent.mm.plugin.appbrand.task.v0):void");
    }

    public static String d(long j16, String str, long j17, String str2) {
        if (j16 != Database.DictDefaultMatchValue && j17 != Database.DictDefaultMatchValue) {
            return String.valueOf(j17 - j16);
        }
        Object[] objArr = new Object[4];
        objArr[0] = str;
        objArr[1] = j16 == Database.DictDefaultMatchValue ? "?" : "ok";
        objArr[2] = str2;
        objArr[3] = j17 != Database.DictDefaultMatchValue ? "ok" : "?";
        return x8.z1("Unknown(%s=%s,%s=%s)", objArr);
    }

    public static synchronized v0[] e() {
        ArrayList arrayList;
        ConcurrentHashMap concurrentHashMap = f83954d;
        v0 v0Var = v0.WASERVICE;
        boolean z16 = true;
        boolean z17 = concurrentHashMap.contains(v0Var) && !((Queue) concurrentHashMap.get(v0Var)).isEmpty();
        v0 v0Var2 = v0.WAGAME;
        boolean z18 = concurrentHashMap.contains(v0Var2) && !((Queue) concurrentHashMap.get(v0Var2)).isEmpty();
        arrayList = new ArrayList();
        if (z17) {
            arrayList.add(v0Var);
        }
        if (z18) {
            arrayList.add(v0Var2);
        }
        if (arrayList.size() > 2) {
            z16 = false;
        }
        nh5.a.g(null, z16);
        return (v0[]) arrayList.toArray(new v0[0]);
    }

    public static com.tencent.mm.plugin.appbrand.service.c0 f(v0 v0Var) {
        nh5.a.e(v0Var, v0.NIL);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        v0 v0Var2 = v0.WAGAME;
        g0Var.y(915, v0Var == v0Var2 ? 12 : 10);
        Queue queue = (Queue) f83954d.get(v0Var);
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (queue == null || queue.isEmpty()) ? null : (com.tencent.mm.plugin.appbrand.service.c0) queue.poll();
        if (c0Var != null) {
            g0Var.y(915, v0Var == v0Var2 ? 7 : 2);
        }
        return c0Var;
    }

    public static h7 g(v0 v0Var) {
        nh5.a.e(v0Var, v0.NIL);
        Queue queue = (Queue) f83953c.get(v0Var);
        if (queue == null || queue.isEmpty()) {
            return null;
        }
        return (h7) queue.peek();
    }

    public static com.tencent.mm.plugin.appbrand.service.c0 h(v0 v0Var) {
        nh5.a.e(v0Var, v0.NIL);
        Queue queue = (Queue) f83954d.get(v0Var);
        if (queue == null || queue.isEmpty()) {
            return null;
        }
        return (com.tencent.mm.plugin.appbrand.service.c0) queue.peek();
    }

    public static void i(v0 v0Var, r5 r5Var, com.tencent.luggage.sdk.jsapi.component.service.u1 u1Var) {
        Queue queue = (Queue) f83954d.get(v0Var);
        Objects.requireNonNull(queue);
        if (!queue.isEmpty()) {
            m2.j("MicroMsg.AppBrandProcessPreloader[applaunch][preload]", "preload services skipped cause already cached", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(915, 34);
            return;
        }
        String.format(Locale.ENGLISH, "AppBrandProcessPreloader.preloadService(%s %s)", v0Var, r5Var);
        Class cls = v0Var.f83992d;
        final com.tencent.luggage.sdk.jsapi.component.service.x xVar = (com.tencent.luggage.sdk.jsapi.component.service.x) new hn5.b(cls, cls).c().f263458b;
        xVar.c0(p7.b());
        if (r5.Q == r5Var) {
            com.tencent.mm.plugin.appbrand.report.quality.m0 m0Var = com.tencent.mm.plugin.appbrand.report.quality.m0.PreloadBeforeRuntimeInit;
            xVar.N = u1Var;
            xVar.K0(m0Var);
        } else {
            xVar.K0(com.tencent.mm.plugin.appbrand.report.quality.m0.PreloadOnProcessCreated);
        }
        if (xVar instanceof com.tencent.mm.plugin.appbrand.service.c0) {
            ((com.tencent.mm.plugin.appbrand.service.c0) xVar).S = r5Var;
        }
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_android_appbrand_pause_js_thread_for_preload_enable, 0) == 1) {
            long jSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_android_appbrand_pause_js_thread_for_preload_delay_ms, 0);
            if (jSa > 0) {
                Object[] objArr = new Object[4];
                String appId = xVar.getAppId();
                boolean z16 = x8.f182599a;
                if (appId == null) {
                    appId = "";
                }
                objArr[0] = appId;
                objArr[1] = Integer.valueOf(xVar.hashCode());
                objArr[2] = Long.valueOf(jSa);
                objArr[3] = Log.getStackTraceString(new Throwable());
                m2.j("MicroMsg.AppBrandService", "schedulePauseJsThreads appId:%s, serviceId:%d, delayMillis:%d, stack:%s", objArr);
                if (jSa <= 0) {
                    xVar.D0();
                } else {
                    q3 q3Var = (q3) xVar.I.b();
                    q3Var.removeCallbacksAndMessages(null);
                    q3Var.postDelayed(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.t8$$b
                        @Override // java.lang.Runnable
                        public final void run() {
                            xVar.D0();
                        }
                    }, jSa);
                }
            }
        }
        if (v0Var == v0.WAGAME) {
            f83957g.putLong("KEY_PRELOAD_WAGAME", xVar.f76012v.f76026a);
        }
        queue.add(xVar);
        m2.j("MicroMsg.AppBrandProcessPreloader[applaunch][preload]", "preloadService done in request[%s], scene[%s]", v0Var, r5Var);
    }

    public static void j(v0 v0Var, b0 b0Var, boolean z16, AppBrandPreloadProfiler appBrandPreloadProfiler, r5 r5Var, int i16) {
        k(v0Var, b0Var, z16, appBrandPreloadProfiler, r5Var, i16, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x008f A[Catch: all -> 0x00dc, TryCatch #0 {, blocks: (B:60:0x0027, B:62:0x0039, B:64:0x003f, B:66:0x004e, B:68:0x005c, B:71:0x0063, B:72:0x0065, B:88:0x008f, B:89:0x009a, B:76:0x006d, B:77:0x0073, B:79:0x0077, B:80:0x007d, B:83:0x0083, B:69:0x005f), top: B:104:0x0027 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void k(com.tencent.mm.plugin.appbrand.task.v0 r17, com.tencent.mm.plugin.appbrand.task.b0 r18, boolean r19, com.tencent.mm.plugin.appbrand.task.AppBrandPreloadProfiler r20, com.tencent.mm.plugin.appbrand.service.r5 r21, int r22, com.tencent.luggage.sdk.jsapi.component.service.u1 r23) {
        /*
            Method dump skipped, instructions count: 231
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.task.q.k(com.tencent.mm.plugin.appbrand.task.v0, com.tencent.mm.plugin.appbrand.task.b0, boolean, com.tencent.mm.plugin.appbrand.task.AppBrandPreloadProfiler, com.tencent.mm.plugin.appbrand.service.r5, int, com.tencent.luggage.sdk.jsapi.component.service.u1):void");
    }

    public static void l(v0 v0Var, AppBrandPreloadProfiler appBrandPreloadProfiler, r5 r5Var, int i16, com.tencent.luggage.sdk.jsapi.component.service.u1 u1Var) {
        if (appBrandPreloadProfiler == null) {
            appBrandPreloadProfiler = new AppBrandPreloadProfiler();
        }
        appBrandPreloadProfiler.f83782e = i16;
        f83955e.put(v0Var, appBrandPreloadProfiler);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(915, v0Var == v0.WAGAME ? 5 : 0);
        m2.j("MicroMsg.AppBrandProcessPreloader[applaunch][preload]", "TRACE_ORDER:AppBrandProcessPreloader.java", null);
        if (i16 == 0) {
            c(i16, r5Var, v0Var);
            return;
        }
        w wVar = new w(v0Var, r5Var, u1Var, i16);
        if (r5.Q != r5Var) {
            ((rd5.t0) rd5.t0.f344539d).b(wVar, "MicroMsg.AppBrandProcessPreloader[applaunch][preload]_ComponentsPreloadWorker");
            je.g.b("preload AppBrandUI classes", new x(appBrandPreloadProfiler));
            je.g.b("preload UIUtils.isFoldableDevice", new q$$a());
        } else if (Looper.getMainLooper() != Looper.myLooper()) {
            wVar.run();
        } else {
            ((rd5.t0) rd5.t0.f344539d).b(wVar, "MicroMsg.AppBrandProcessPreloader[applaunch][preload]_ComponentsPreloadWorker");
        }
    }

    public static synchronized boolean m(v0 v0Var) {
        return f83951a.a(v0Var) == c0.PRELOADED;
    }

    public static synchronized void n(v0 v0Var) {
        m2.j("MicroMsg.AppBrandProcessPreloader[applaunch][preload]", "reset() %s", Log.getStackTraceString(new Throwable()));
        f83951a.c(v0Var, c0.NOT_PRELOAD);
    }

    public static boolean o(v0 v0Var, int i16, b0 b0Var, String str) {
        boolean z16;
        synchronized (q.class) {
            z zVar = f83951a;
            a0 a0Var = (a0) ((EnumMap) zVar.f84007a).get(v0Var);
            c0 c0Var = a0Var != null ? a0Var.f83794b : c0.NOT_PRELOAD;
            int i17 = a0Var != null ? a0Var.f83793a : 2;
            Object[] objArr = new Object[4];
            objArr[0] = a0Var;
            objArr[1] = Integer.valueOf(((Queue) f83954d.get(v0Var)).size());
            objArr[2] = Integer.valueOf(((Queue) f83953c.get(v0Var)).size());
            if (str == null) {
                str = "";
            }
            objArr[3] = str;
            m2.j("MicroMsg.AppBrandProcessPreloader[applaunch][preload]", "Checking shouldWaitPreloading.. mCurrentPreloadState is [%s], sCacheServices.size[%d], sCachePageView.size[%d], message[%s]", objArr);
            c0 c0Var2 = c0.PRELOADING;
            if (c0Var == c0Var2 && i16 <= i17) {
                if (i16 < 2 && h(v0Var) != null) {
                    return false;
                }
                ((HashSet) f83952b.get(v0Var)).add(b0Var);
                AppBrandPreloadProfiler appBrandPreloadProfiler = (AppBrandPreloadProfiler) f83955e.get(v0Var);
                appBrandPreloadProfiler.getClass();
                appBrandPreloadProfiler.f83788n = SystemClock.elapsedRealtime();
                return true;
            }
            if (d.a()) {
                if (c0Var == c0.NOT_PRELOAD) {
                    m2.j("MicroMsg.AppBrandProcessPreloader[applaunch][preload]", "[ForcePreload] wait preload (not preload currently)", null);
                    ((HashSet) f83952b.get(v0Var)).add(b0Var);
                    zVar.c(v0Var, c0Var2);
                } else {
                    if (b(v0Var)) {
                        m2.j("MicroMsg.AppBrandProcessPreloader[applaunch][preload]", "[ForcePreload] wait preload (preloaded)", null);
                        n(v0Var);
                        ((HashSet) f83952b.get(v0Var)).add(b0Var);
                        zVar.c(v0Var, c0Var2);
                    }
                    z16 = false;
                }
                z16 = true;
            } else {
                z16 = false;
            }
            if (!z16) {
                return false;
            }
            l(v0Var, null, r5.f83586g, 2, null);
            return true;
        }
    }

    public static e65.d p(v0 v0Var) {
        synchronized (q.class) {
            if (f83951a.a(v0Var) != c0.PRELOADING) {
                return ma5.h.a();
            }
            ma5.g gVarA = ma5.h.a();
            e65.n nVar = (e65.n) gVarA.f219451r;
            nVar.b();
            ((HashSet) f83952b.get(v0Var)).add(new y(nVar));
            return gVarA;
        }
    }
}
