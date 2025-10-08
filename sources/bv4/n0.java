package bv4;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import com.tencent.mm.app.h5;
import com.tencent.mm.app.p0;
import com.tencent.mm.app.q0;
import com.tencent.mm.app.r0;
import com.tencent.mm.repairer.config.fundation.RepairerConfigForceDelayFSAsyncPreload;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ForkJoinPool;
import rg0.j1;

/* loaded from: classes11.dex */
public abstract class n0 {

    /* renamed from: a */
    public static Application f18398a;

    /* renamed from: b */
    public static y f18399b;

    /* renamed from: c */
    public static ForkJoinPool f18400c;

    /* renamed from: d */
    public static ForkJoinPool f18401d;

    /* renamed from: e */
    public static final dv4.a[] f18402e;

    /* renamed from: f */
    public static final boolean[] f18403f;

    /* renamed from: g */
    public static final Set f18404g;

    /* renamed from: h */
    public static boolean f18405h;

    /* renamed from: i */
    public static final boolean[] f18406i;

    /* renamed from: j */
    public static final boolean[] f18407j;

    /* renamed from: k */
    public static boolean f18408k;

    /* renamed from: l */
    public static final boolean[] f18409l;

    /* renamed from: m */
    public static final Handler f18410m;

    /* renamed from: n */
    public static final ThreadLocal f18411n;

    /* renamed from: o */
    public static final Runnable f18412o;

    /* renamed from: p */
    public static final Runnable f18413p;

    /* renamed from: q */
    public static final Runnable f18414q;

    /* renamed from: r */
    public static final Application.ActivityLifecycleCallbacks f18415r;

    /* renamed from: s */
    public static final Map f18416s;

    static {
        Runtime.getRuntime().availableProcessors();
        f18400c = null;
        f18401d = null;
        f18402e = new dv4.a[]{null};
        f18403f = new boolean[]{false};
        f18404g = new LinkedHashSet(64);
        f18405h = false;
        f18406i = new boolean[]{false};
        f18407j = new boolean[]{false};
        f18408k = false;
        f18409l = new boolean[]{false};
        f18410m = new Handler(Looper.getMainLooper());
        f18411n = new ThreadLocal();
        f18412o = new a0();
        f18413p = new b0();
        f18414q = new c0();
        f18415r = new e0();
        f18416s = new ConcurrentHashMap(64);
    }

    public static void a(Iterable iterable, r rVar, boolean z16, boolean z17) {
        m2.j("MicroMsg.ServiceManager", "[+] preload feature service: '%s', dest_status: %s, wait: %s, callAccountInitNowIfPossible: %s", iterable, rVar, Boolean.valueOf(z16), Boolean.valueOf(z17));
        Throwable th6 = new Throwable();
        ArrayList arrayList = new ArrayList(512);
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            g0 g0Var = new g0((zq.q) it.next(), th6, rVar, z17);
            if (z16) {
                arrayList.add(f18400c.submit((Runnable) g0Var));
            } else {
                f18401d.execute(g0Var);
            }
        }
        if (z16) {
            l(arrayList, true);
        }
    }

    public static void b(String str) {
        boolean[] zArr = f18403f;
        if (zArr[0]) {
            return;
        }
        synchronized (zArr) {
            if (!zArr[0]) {
                throw new IllegalStateException("please call initialize(...) first before " + str);
            }
        }
    }

    public static m c(Class cls) {
        b("calling getService(...)");
        return (m) f(new f0(cls, false));
    }

    public static void d(Application application, y yVar, dv4.a aVar) {
        boolean[] zArr = f18403f;
        synchronized (zArr) {
            if (zArr[0]) {
                m2.s("MicroMsg.ServiceManager", "Already initialized.", null);
            } else {
                f18398a = application;
                Objects.requireNonNull(yVar);
                f18399b = yVar;
                m0 m0Var = m0.INSTANCE;
                f18400c = new ForkJoinPool(6, m0Var, null, false);
                f18401d = new ForkJoinPool(6, m0Var, null, false);
                dv4.a[] aVarArr = f18402e;
                synchronized (aVarArr) {
                    aVarArr[0] = aVar;
                }
                if (h5.a(f18398a) == h5.f50836h) {
                    application.registerActivityLifecycleCallbacks(f18415r);
                    f18410m.post(f18412o);
                }
                zArr[0] = true;
            }
        }
    }

    public static void e(boolean z16, boolean z17) {
        boolean z18;
        boolean z19;
        boolean z26;
        b("calling initializeAccountForActivatedServices()");
        boolean[] zArr = f18407j;
        synchronized (zArr) {
            zArr[0] = false;
        }
        if (!z16) {
            b("isAccountInitialized");
            dv4.a[] aVarArr = f18402e;
            synchronized (aVarArr) {
                ((r0) aVarArr[0]).getClass();
                z19 = qy1.d.g().c(new RepairerConfigForceDelayFSAsyncPreload()) == 1;
            }
            if (!z19) {
                boolean[] zArr2 = f18409l;
                synchronized (zArr2) {
                    z26 = zArr2[0];
                }
                if (z26) {
                }
            }
            m2.j("MicroMsg.ServiceManager", "[+] initializeAccountForActivatedServices(%s,%s), delay actual works to stage after first screen or 5s later.", Boolean.valueOf(z16), Boolean.valueOf(z17));
            Handler handler = f18410m;
            Runnable runnable = f18414q;
            handler.removeCallbacks(runnable);
            handler.postDelayed(runnable, 5000L);
            m2.j("MicroMsg.ServiceManager", "[+] ASYNC preload onAccountInitialized() watchdog task posted.", null);
            return;
        }
        if (f18405h) {
            return;
        }
        Throwable th6 = new Throwable();
        ArrayList arrayList = new ArrayList(128);
        Set set = f18404g;
        synchronized (set) {
            try {
                if (f18405h) {
                    return;
                }
                f18405h = true;
                Iterator it = set.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    w wVar = (w) it.next();
                    boolean[] zArr3 = f18407j;
                    synchronized (zArr3) {
                        z18 = zArr3[0];
                    }
                    if (z18) {
                        m2.s("MicroMsg.ServiceManager", "[-] account release was notified, skip notifying account init for rest services.", null);
                        break;
                    } else if (!wVar.isTransitingToOrArrivedAt(r.INITIALIZED)) {
                        i0 i0Var = new i0(wVar, th6, z17);
                        if (z17) {
                            arrayList.add(f18401d.submit((Runnable) i0Var));
                        } else {
                            i0Var.run();
                        }
                    }
                }
                j0 j0Var = new j0(z17);
                if (z17) {
                    arrayList.add(f18401d.submit((Runnable) j0Var));
                } else {
                    j0Var.run();
                }
                if (z17) {
                    l(arrayList, true);
                }
                m2.j("MicroMsg.ServiceManager", "[+] initializeAccountForActivatedServices actually executed.", null);
            } finally {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0050 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object f(java.util.concurrent.Callable r6) {
        /*
            android.os.Looper r0 = android.os.Looper.myLooper()
            if (r0 == 0) goto Lb
            java.lang.Object r6 = r6.call()
            return r6
        Lb:
            bv4.m0 r0 = bv4.m0.INSTANCE
            java.lang.reflect.Field r0 = r0.f18396d
            java.lang.String r1 = "MicroMsg.ServiceManager"
            r2 = 0
            if (r0 != 0) goto L1e
            java.lang.String r0 = "[-] Fail to get Looper TLS field at last, invoke action without looper."
            com.tencent.mm.sdk.platformtools.m2.e(r1, r0, r2)
            java.lang.Object r6 = r6.call()
            return r6
        L1e:
            java.lang.Object r3 = r0.get(r2)     // Catch: java.lang.Throwable -> L3f
            java.lang.ThreadLocal r3 = (java.lang.ThreadLocal) r3     // Catch: java.lang.Throwable -> L3f
            if (r3 != 0) goto L33
            java.lang.ThreadLocal r4 = new java.lang.ThreadLocal     // Catch: java.lang.Throwable -> L3d
            r4.<init>()     // Catch: java.lang.Throwable -> L3d
            r0.set(r2, r4)     // Catch: java.lang.Throwable -> L30
            r3 = r4
            goto L33
        L30:
            r0 = move-exception
            r3 = r4
            goto L41
        L33:
            bv4.k0 r0 = bv4.k0.INSTANCE     // Catch: java.lang.Throwable -> L3d
            android.os.Looper r0 = r0.h()     // Catch: java.lang.Throwable -> L3d
            r3.set(r0)     // Catch: java.lang.Throwable -> L3d
            goto L4a
        L3d:
            r0 = move-exception
            goto L41
        L3f:
            r0 = move-exception
            r3 = r2
        L41:
            java.lang.String r4 = "[-] Fail to inject companion Looper."
            r5 = 0
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> L54
            com.tencent.mm.sdk.platformtools.m2.n(r1, r0, r4, r5)     // Catch: java.lang.Throwable -> L54
            r3 = r2
        L4a:
            java.lang.Object r6 = r6.call()     // Catch: java.lang.Throwable -> L54
            if (r3 == 0) goto L53
            r3.set(r2)
        L53:
            return r6
        L54:
            r6 = move-exception
            if (r3 == 0) goto L5a
            r3.set(r2)
        L5a:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: bv4.n0.f(java.util.concurrent.Callable):java.lang.Object");
    }

    public static boolean g() {
        boolean z16;
        b("isAccountInitialized");
        dv4.a[] aVarArr = f18402e;
        synchronized (aVarArr) {
            z16 = false;
            ((r0) aVarArr[0]).getClass();
            if (j1.h() && j1.a()) {
                z16 = true;
            }
        }
        return z16;
    }

    public static boolean h(Class cls) {
        boolean z16;
        Map map = f18416s;
        Boolean boolValueOf = (Boolean) ((ConcurrentHashMap) map).get(cls);
        if (boolValueOf == null) {
            Iterator it = ((zq.c) zq.g.f(cls)).all().iterator();
            while (true) {
                if (!it.hasNext()) {
                    z16 = false;
                    break;
                }
                if (zq.g.e(f18398a, (zq.q) it.next())) {
                    z16 = true;
                    break;
                }
            }
            ((ConcurrentHashMap) map).put(cls, Boolean.valueOf(z16));
            boolValueOf = Boolean.valueOf(z16);
        }
        return boolValueOf.booleanValue();
    }

    public static void i() {
        b("calling notifyPreCreateForLegacyComponentServices()");
        Iterable iterableAll = ((zq.c) zq.g.f(x.class)).all();
        ArrayList arrayList = new ArrayList();
        Iterator it = iterableAll.iterator();
        while (it.hasNext()) {
            arrayList.add(f18400c.submit((Runnable) new h0((zq.q) it.next())));
        }
        l(arrayList, true);
    }

    public static void j(w wVar, w wVar2, r rVar, boolean z16, boolean z17, boolean z18) {
        boolean z19;
        boolean zG;
        boolean z26;
        r rVar2;
        boolean z27;
        Application application = f18398a;
        y yVar = f18399b;
        ForkJoinPool forkJoinPool = f18400c;
        r rVar3 = r.INACTIVE;
        r rVar4 = r.ACTIVATED;
        if (wVar2.transitLifecycleStatusOnDemand(application, yVar, forkJoinPool, wVar, rVar3, rVar4, z17, true, z18)) {
            Set set = f18404g;
            synchronized (set) {
                set.add(wVar2);
            }
        }
        boolean[] zArr = f18407j;
        synchronized (zArr) {
            z19 = zArr[0];
        }
        if (z19) {
            zG = false;
        } else if (z17) {
            zG = g();
        } else {
            synchronized (f18404g) {
                z27 = f18405h;
            }
            zG = z27;
        }
        if (zG) {
            wVar2.transitLifecycleStatusOnDemand(f18398a, f18399b, f18401d, wVar, rVar4, rVar, z17, z16, z18);
            return;
        }
        synchronized (zArr) {
            z26 = zArr[0];
        }
        if (!z26 || rVar == (rVar2 = r.INITIALIZED)) {
            return;
        }
        wVar2.transitLifecycleStatusOnDemand(f18398a, f18399b, f18400c, wVar, rVar2, rVar, z17, z16, z18);
    }

    public static void k(boolean z16) {
        b("calling preloadServicesWithAsyncMode()");
        boolean[] zArr = f18406i;
        if (zArr[0]) {
            return;
        }
        synchronized (zArr) {
            if (zArr[0]) {
                return;
            }
            zArr[0] = true;
            y yVar = f18399b;
            cv4.a aVar = cv4.a.ASYNC;
            yVar.getClass();
            a(new zq.e(((zq.c) zq.g.f(w.class)).all(), new p0((q0) yVar, aVar)), r.INITIALIZED, z16, false);
        }
    }

    /* JADX WARN: Incorrect condition in loop: B:89:0x0049 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void l(java.util.Collection r3, boolean r4) {
        /*
            if (r4 == 0) goto L2e
            java.util.Iterator r3 = r3.iterator()
        L6:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L62
            java.lang.Object r4 = r3.next()
            java.util.concurrent.Future r4 = (java.util.concurrent.Future) r4
            r4.get()     // Catch: java.lang.Throwable -> L16
            goto L6
        L16:
            r3 = move-exception
            java.lang.Throwable r4 = r3.getCause()
        L1b:
            boolean r0 = r4 instanceof java.util.concurrent.ExecutionException
            if (r0 == 0) goto L2a
            java.lang.Throwable r0 = r4.getCause()
            if (r0 == 0) goto L2a
            java.lang.Throwable r4 = r4.getCause()
            goto L1b
        L2a:
            if (r4 == 0) goto L2d
            r3 = r4
        L2d:
            throw r3
        L2e:
            java.util.Iterator r3 = r3.iterator()
        L32:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L62
            java.lang.Object r4 = r3.next()
            java.util.concurrent.Future r4 = (java.util.concurrent.Future) r4
        L3e:
            r4.get()     // Catch: java.lang.Throwable -> L42
            goto L32
        L42:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()     // Catch: java.lang.Throwable -> L56
        L47:
            boolean r2 = r1 instanceof java.util.concurrent.ExecutionException     // Catch: java.lang.Throwable -> L56
            if (r2 == 0) goto L58
            java.lang.Throwable r2 = r1.getCause()     // Catch: java.lang.Throwable -> L56
            if (r2 == 0) goto L58
            java.lang.Throwable r1 = r1.getCause()     // Catch: java.lang.Throwable -> L56
            goto L47
        L56:
            r0 = move-exception
            goto L5c
        L58:
            if (r1 == 0) goto L5b
            r0 = r1
        L5b:
            throw r0     // Catch: java.lang.Throwable -> L56
        L5c:
            boolean r1 = r0 instanceof java.lang.InterruptedException
            if (r1 == 0) goto L61
            goto L3e
        L61:
            throw r0
        L62:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: bv4.n0.l(java.util.Collection, boolean):void");
    }
}
