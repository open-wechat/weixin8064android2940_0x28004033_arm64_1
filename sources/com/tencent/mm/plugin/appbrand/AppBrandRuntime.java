package com.tencent.mm.plugin.appbrand;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.Printer;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig;
import com.tencent.mm.plugin.appbrand.widget.AppBrandGlobalNativeWidgetContainerView;
import com.tencent.mm.plugin.appbrand.widget.AppBrandPipContainerView;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;

/* loaded from: classes8.dex */
public class AppBrandRuntime implements com.tencent.mm.plugin.appbrand.utils.n2, ia1.u {
    public int A1;
    public q21.b C;
    public ExecutorService D1;
    public com.tencent.mm.plugin.appbrand.utils.r0 L;
    public com.tencent.mm.plugin.appbrand.widget.k0 L1;
    public volatile r11.h M;
    public volatile androidx.lifecycle.y N;
    public volatile LifecycleScope P;
    public da1.g Q;
    public volatile boolean R;
    public volatile boolean S;
    public volatile boolean T;
    public final ue.b W;
    public Runnable X;
    public boolean Y;
    public boolean Z;

    /* renamed from: d */
    public final Context f70463d;

    /* renamed from: e */
    public xb f70464e;

    /* renamed from: f */
    public nb1.g f70465f;

    /* renamed from: g */
    public final xe f70466g;

    /* renamed from: i */
    public final ye f70468i;

    /* renamed from: m */
    public volatile String f70470m;

    /* renamed from: n */
    public AppBrandRuntime f70471n;

    /* renamed from: o */
    public volatile AppBrandInitConfig f70472o;

    /* renamed from: p */
    public volatile t8 f70473p;

    /* renamed from: p0 */
    public boolean f70474p0;

    /* renamed from: p1 */
    public boolean f70475p1;

    /* renamed from: q */
    public volatile com.tencent.mm.plugin.appbrand.page.g3 f70476q;

    /* renamed from: r */
    public final com.tencent.mm.plugin.appbrand.widget.q f70478r;

    /* renamed from: s */
    public com.tencent.mm.plugin.appbrand.ui.tc f70480s;

    /* renamed from: s1 */
    public com.tencent.mm.plugin.appbrand.pip.o0 f70481s1;

    /* renamed from: t */
    public boolean f70482t;

    /* renamed from: t1 */
    public AppBrandGlobalNativeWidgetContainerView f70483t1;

    /* renamed from: u */
    public wd1.c0 f70484u;

    /* renamed from: u1 */
    public com.tencent.mm.plugin.appbrand.page.z f70485u1;

    /* renamed from: v */
    public wd1.c0 f70486v;

    /* renamed from: v1 */
    public nd f70487v1;

    /* renamed from: w */
    public wd1.c0 f70488w;

    /* renamed from: x */
    public g11.q f70490x;

    /* renamed from: x0 */
    public jc f70491x0;

    /* renamed from: y */
    public cb1.v f70493y;

    /* renamed from: h */
    public final Printer f70467h = new AppBrandRuntime$$a();

    /* renamed from: z */
    public volatile boolean f70496z = false;
    public final com.tencent.mm.plugin.appbrand.appstorage.t1[] A = {null};
    public final AtomicBoolean B = new AtomicBoolean(false);
    public final ConcurrentLinkedDeque D = new m2(this);
    public final hd E = new hd();
    public final ConcurrentSkipListSet F = new ConcurrentSkipListSet(new t2(this));
    public final yd G = new yd();
    public final ConcurrentSkipListSet H = new ConcurrentSkipListSet(new u2(this));
    public final ConcurrentSkipListSet I = new ConcurrentSkipListSet(new v2(this));

    /* renamed from: J */
    public final LinkedHashSet f70462J = new LinkedHashSet();
    public final x9 K = new x9();
    public boolean U = false;
    public final AtomicBoolean V = new AtomicBoolean(false);

    /* renamed from: y0 */
    public boolean f70494y0 = false;

    /* renamed from: l1 */
    public boolean f70469l1 = true;

    /* renamed from: q1 */
    public long f70477q1 = 0;

    /* renamed from: r1 */
    public long f70479r1 = 0;

    /* renamed from: w1 */
    public JSONArray f70489w1 = null;

    /* renamed from: x1 */
    public JSONArray f70492x1 = null;

    /* renamed from: y1 */
    public JSONArray f70495y1 = null;

    /* renamed from: z1 */
    public boolean f70497z1 = false;
    public LinkedList B1 = new LinkedList();
    public ConcurrentLinkedQueue C1 = null;
    public final com.tencent.mm.ipcinvoker.t0 E1 = new k2(this);
    public final com.tencent.mm.ipcinvoker.u0 F1 = new l2(this);
    public final com.tencent.mm.sdk.platformtools.e4 G1 = new com.tencent.mm.sdk.platformtools.e4(Looper.getMainLooper(), (com.tencent.mm.sdk.platformtools.d4) new n2(this), false);
    public final Deque H1 = new LinkedBlockingDeque();
    public final ts4.a I1 = new ts4.a(2, new Runnable() { // from class: com.tencent.mm.plugin.appbrand.AppBrandRuntime$$g
        @Override // java.lang.Runnable
        public final void run() {
            while (true) {
                AppBrandRuntime appBrandRuntime = this.f70504d;
                Deque deque = appBrandRuntime.H1;
                if (deque.isEmpty()) {
                    return;
                } else {
                    appBrandRuntime.g1((Runnable) ((LinkedBlockingDeque) deque).removeFirst());
                }
            }
        }
    });
    public final SparseArray J1 = new SparseArray();
    public com.tencent.mm.plugin.appbrand.utils.n4 K1 = null;

    public AppBrandRuntime(Context context) {
        this.f70463d = context;
        xe xeVar = new xe();
        this.f70466g = xeVar;
        this.f70468i = new ye();
        this.W = new ue.b(xeVar, new Runnable() { // from class: com.tencent.mm.plugin.appbrand.AppBrandRuntime$$h
            @Override // java.lang.Runnable
            public final void run() {
                this.f70505d.K0();
            }
        });
        com.tencent.mm.plugin.appbrand.widget.q qVarD = D(context);
        this.f70478r = qVarD;
        qVarD.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f70475p1 = false;
    }

    public static void i(AppBrandRuntime appBrandRuntime, Configuration configuration) {
        com.tencent.mm.plugin.appbrand.page.u2 currentPage;
        if (appBrandRuntime.f70476q == null || (currentPage = appBrandRuntime.f70476q.getCurrentPage()) == null) {
            return;
        }
        rd1.l lVar = currentPage.getCurrentPageView().G;
        com.tencent.mm.plugin.appbrand.pip.o0 o0Var = appBrandRuntime.f70481s1;
        AppBrandPipContainerView appBrandPipContainerView = o0Var != null ? o0Var.f82427f : null;
        if (appBrandPipContainerView == null || lVar == null) {
            return;
        }
        appBrandPipContainerView.n(lVar.getHeight(), configuration);
    }

    private void l0(androidx.lifecycle.m mVar) {
        if (androidx.lifecycle.m.ON_DESTROY != mVar || this.N.getLifecycle().b().a(androidx.lifecycle.n.CREATED)) {
            ((androidx.lifecycle.b0) this.N.getLifecycle()).f(mVar);
        }
    }

    public void A0() {
        Object[] objArr = new Object[3];
        objArr[0] = this.f70470m;
        objArr[1] = Boolean.valueOf(this.S);
        objArr[2] = Boolean.valueOf(this.f70480s != null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntime", "AppBrandRuntimeProfile|onBackPressed, appId:%s, mInitReady:%b, mSplash?:%b", objArr);
        if (this.f70480s != null && !this.S) {
            x0.g(this.f70470m, w0.BACK);
            O();
            return;
        }
        wd1.c0 c0Var = this.f70488w;
        if (c0Var == null || !c0Var.e()) {
            wd1.c0 c0Var2 = this.f70486v;
            if (c0Var2 == null || !c0Var2.e()) {
                wd1.c0 c0Var3 = this.f70484u;
                if ((c0Var3 == null || !c0Var3.e()) && this.f70476q != null) {
                    this.f70476q.B();
                }
            }
        }
    }

    public da1.g B() {
        return new da1.e();
    }

    public void B0(Configuration configuration) {
        com.tencent.mm.plugin.appbrand.utils.e4 e4Var;
        Looper.myQueue().addIdleHandler(new a2(this, configuration));
        com.tencent.mm.plugin.appbrand.pip.o0 o0Var = this.f70481s1;
        if (o0Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j(o0Var.f82422a, "onConfigurationChanged: newConfig: " + configuration, null);
            com.tencent.mm.plugin.appbrand.pip.i iVar = o0Var.f82432k;
            if (iVar != null) {
                com.tencent.mm.sdk.platformtools.m2.j(iVar.f82375a, "onConfigurationChanged", null);
                if (iVar.f82382h) {
                    iVar.f82379e.e(iVar.f82376b, new com.tencent.mm.plugin.appbrand.pip.e(iVar));
                }
            }
        }
        com.tencent.mm.plugin.appbrand.jsapi.sensor.b0 b0VarA = com.tencent.mm.plugin.appbrand.jsapi.sensor.b0.a(this.f70470m, true);
        Objects.requireNonNull(b0VarA);
        int i16 = configuration.orientation;
        if (i16 == 2) {
            com.tencent.mm.plugin.appbrand.utils.e4 e4Var2 = b0VarA.f78083e;
            e4Var = com.tencent.mm.plugin.appbrand.utils.e4.REVERSE_LANDSCAPE;
            if (e4Var2 != e4Var) {
                e4Var = com.tencent.mm.plugin.appbrand.utils.e4.LANDSCAPE;
            }
        } else {
            e4Var = i16 == 1 ? com.tencent.mm.plugin.appbrand.utils.e4.PORTRAIT : com.tencent.mm.plugin.appbrand.utils.e4.NONE;
        }
        b0VarA.f78084f = e4Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OrientationConfigListenerHelper", "onConfigurationChanged mAppId:%s, mEnable:%b, mOrientation:%s, mConfiguration:%s", b0VarA.f78080b, Boolean.valueOf(b0VarA.f78079a), b0VarA.f78083e, b0VarA.f78084f);
        if (b0VarA.f78079a) {
            b0VarA.d(b0VarA.f78084f);
        }
    }

    public com.tencent.mm.plugin.appbrand.page.g3 C() {
        return new com.tencent.mm.plugin.appbrand.page.g3(this.f70463d, this);
    }

    public void C0() {
    }

    public com.tencent.mm.plugin.appbrand.widget.q D(Context context) {
        if (com.tencent.mm.plugin.appbrand.utils.m3.b(context)) {
            return new com.tencent.mm.plugin.appbrand.widget.c(context);
        }
        com.tencent.mm.plugin.appbrand.widget.q qVar = (com.tencent.mm.plugin.appbrand.widget.q) com.tencent.mm.plugin.appbrand.widget.q.f86597m.pollFirst();
        return qVar != null ? qVar : new com.tencent.mm.plugin.appbrand.widget.q(context);
    }

    public void D0() {
    }

    public t8 E() {
        return new t8();
    }

    public void E0() {
        c("onDetachFromStack", new Object[0]);
        this.f70471n = null;
        r11.h hVar = this.M;
        hVar.getClass();
        hVar.f341413a.t(r11.u.ON_DETACH_FROM_STACK, null);
        String str = this.f70470m;
        Iterator it = x0.f86860a;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Iterator itC = x0.c(str);
        while (itC.hasNext()) {
            ((v0) itC.next()).d();
        }
    }

    public boolean F(com.tencent.mm.plugin.appbrand.jsapi.g0 g0Var) {
        if (g0Var == null) {
            return false;
        }
        synchronized (this.f70462J) {
            this.f70462J.remove(g0Var);
        }
        return true;
    }

    public void F0() {
    }

    final void G() {
        androidx.lifecycle.o lifecycle;
        a81.i iVar;
        boolean andSet = this.V.getAndSet(true);
        c("dispatchDestroy, destroyed?[%b] initialized?[%b] initReady?[%b]", Boolean.valueOf(andSet), Boolean.valueOf(o0()), Boolean.valueOf(this.S));
        if (andSet) {
            return;
        }
        synchronized (this) {
            this.T = false;
        }
        if (this.U) {
            J(true);
        }
        ConcurrentLinkedQueue concurrentLinkedQueue = this.C1;
        this.C1 = null;
        if (concurrentLinkedQueue == null || concurrentLinkedQueue.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntime", "cancelAllPrepareProcesses empty list appId[%s]", this.f70470m);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntime", "cancelAllPrepareProcesses size[%d] appId[%s]", Integer.valueOf(concurrentLinkedQueue.size()), this.f70470m);
            while (!concurrentLinkedQueue.isEmpty()) {
                e3 e3Var = (e3) concurrentLinkedQueue.poll();
                if (e3Var != null) {
                    e3Var.a();
                }
            }
        }
        D0();
        CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) this.f70468i.f86915d;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((c65.a) it.next()).dead();
        }
        copyOnWriteArraySet.clear();
        this.f70466g.removeCallbacksAndMessages(null);
        r11.h hVar = this.M;
        r11.f0 f0Var = hVar.f341413a;
        if (f0Var.f341407x.get()) {
            f0Var.f341408y.set(true);
            gt4.j jVar = f0Var.f255857e;
            if (jVar == null ? false : jVar.hasMessages(-2)) {
                com.tencent.mm.sdk.platformtools.m2.e(f0Var.f341404u, "stop() called, but still isInConstruction", null);
                f0Var.i();
            } else {
                gt4.j jVar2 = f0Var.f255857e;
                if (jVar2 != null) {
                    if (jVar2.f255841b) {
                        jVar2.f255851l.e("quitNow:");
                    }
                    jVar2.sendMessageAtFrontOfQueue(jVar2.obtainMessage(-1, gt4.j.f255839q));
                }
            }
            f0Var.w(f0Var.z(f0Var.F), r11.b.DESTROYED);
        } else {
            com.tencent.mm.sdk.platformtools.m2.n(f0Var.f341404u, new Throwable(), "Illegal internal state, stop() called before start()", new Object[0]);
        }
        com.tencent.mm.plugin.appbrand.media.music.d dVar = com.tencent.mm.plugin.appbrand.media.music.d.f80821c;
        String str = hVar.f341414b.f70470m;
        com.tencent.mm.plugin.appbrand.media.music.b bVar = hVar.f341416d;
        dVar.getClass();
        if (!TextUtils.isEmpty(str)) {
            HashMap map = dVar.f80822a;
            if (bVar == null) {
                map.remove(str);
            } else {
                map.remove(str, bVar);
            }
        }
        synchronized (hVar.f341415c) {
            hVar.f341415c.clear();
        }
        String str2 = this.f70470m;
        Iterator it5 = x0.f86860a;
        if (!TextUtils.isEmpty(str2)) {
            Iterator itC = x0.c(str2);
            while (itC.hasNext()) {
                ((v0) itC.next()).c();
            }
        }
        x0.f(this.f70470m, u0.ON_DESTROY);
        l0(androidx.lifecycle.m.ON_DESTROY);
        if (this.f70473p != null) {
            this.f70473p.F();
            this.f70473p = null;
        }
        if (this.f70476q != null) {
            this.f70476q.h();
            this.f70476q = null;
        }
        com.tencent.mm.plugin.appbrand.appstorage.t1[] t1VarArr = this.A;
        if (t1VarArr[0] != null) {
            synchronized (t1VarArr) {
                com.tencent.mm.plugin.appbrand.appstorage.t1 t1Var = this.A[0];
                if (t1Var != null) {
                    try {
                        t1Var.release();
                        this.A[0] = null;
                    } catch (Throwable th6) {
                        this.A[0] = null;
                        throw th6;
                    }
                }
            }
        }
        x91.a.b(this.f70470m);
        String str3 = com.tencent.mm.sdk.platformtools.a3.f181961b;
        com.tencent.mm.ipcinvoker.d0.j(str3, this.E1);
        com.tencent.mm.ipcinvoker.d0.k(str3, this.F1);
        ue.p.a(U());
        this.f70491x0 = null;
        this.Q = null;
        this.f70489w1 = null;
        this.f70492x1 = null;
        this.f70495y1 = null;
        ia1.z zVar = (ia1.z) ia1.s.f268854a.f268857a;
        zVar.getClass();
        ia1.w wVar = (ia1.w) zVar.f268900b.remove(ia1.a0.a(this));
        if (wVar != null) {
            wVar.release();
        }
        AtomicInteger atomicInteger = ia1.i.f268752b;
        ia1.i iVar2 = ia1.h.f268749a;
        String str4 = this.f70470m;
        HashMap map2 = iVar2.f268753a;
        if (map2.containsKey(str4)) {
            ((ia1.f) map2.remove(str4)).release();
        }
        AtomicInteger atomicInteger2 = ia1.h0.f268750b;
        ia1.h0 h0Var = ia1.g0.f268748a;
        String str5 = this.f70470m;
        HashMap map3 = h0Var.f268751a;
        if (map3.containsKey(str5)) {
            ((ia1.e0) map3.remove(str5)).release();
        }
        AtomicInteger atomicInteger3 = ia1.t0.f268858b;
        ia1.t0 t0Var = ia1.s0.f268855a;
        String str6 = this.f70470m;
        HashMap map4 = t0Var.f268859a;
        if (map4.containsKey(str6) && (iVar = (a81.i) map4.remove(str6)) != null) {
            iVar.release();
        }
        String str7 = this.f70470m;
        if (!TextUtils.isEmpty(str7)) {
            x0.f86863d.f(str7);
            x0.f86864e.f(str7);
        }
        this.f70478r.setOnHierarchyChangeListener(null);
        this.f70478r.removeAllViewsInLayout();
        wd1.c0 c0Var = this.f70486v;
        if (c0Var != null) {
            c0Var.f();
            this.f70486v = null;
        }
        wd1.c0 c0Var2 = this.f70484u;
        if (c0Var2 != null) {
            c0Var2.f();
            this.f70484u = null;
        }
        wd1.c0 c0Var3 = this.f70488w;
        if (c0Var3 != null) {
            c0Var3.f();
            this.f70488w = null;
        }
        cb1.v vVar = this.f70493y;
        if (vVar != null) {
            cb1.m0 m0Var = vVar.f21687e;
            m0Var.f21615d.clear();
            m0Var.f21617f.clear();
            m0Var.f21616e.clear();
            m0Var.f21618g = null;
            kotlinx.coroutines.q2 q2Var = m0Var.f21619h;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
            cb1.i iVar3 = vVar.f21685c;
            if (iVar3 != null) {
                iVar3.removeAllViews();
            }
            cb1.u0 u0Var = vVar.f21691i;
            if (u0Var != null) {
                u0Var.q();
            }
        }
        com.tencent.mm.plugin.appbrand.pip.o0 o0Var = this.f70481s1;
        if (o0Var != null) {
            ((ConcurrentHashMap) o0Var.f82429h).clear();
            ((ConcurrentHashMap) o0Var.f82430i).clear();
            this.f70481s1 = null;
        }
        g11.q qVar = this.f70490x;
        if (qVar != null) {
            qVar.removeAllViews();
            this.f70490x = null;
        }
        try {
            AppBrandGlobalNativeWidgetContainerView appBrandGlobalNativeWidgetContainerView = this.f70483t1;
            if (appBrandGlobalNativeWidgetContainerView != null) {
                appBrandGlobalNativeWidgetContainerView.removeAllViewsInLayout();
            }
            this.f70483t1 = null;
            this.f70485u1 = null;
            this.D.clear();
            synchronized (this.f70462J) {
                this.f70462J.clear();
            }
            com.tencent.mm.plugin.appbrand.appcache.u9.m(this);
            x9 x9Var = this.K;
            x9Var.getClass();
            Set set = x9Var.f86881c;
            HashSet hashSet = new HashSet(set);
            set.clear();
            Iterator it6 = hashSet.iterator();
            while (it6.hasNext()) {
                x9Var.c((Class) it6.next());
            }
            this.X = null;
            ((LinkedBlockingDeque) this.H1).clear();
            this.I1.f366860a.set(2);
            this.f70466g.removeCallbacksAndMessages(null);
            this.G1.d();
            this.J1.clear();
            this.f70482t = false;
            com.tencent.mm.plugin.appbrand.page.m5.a(this);
            com.tencent.mm.plugin.appbrand.jsapi.sensor.b0.b(this.f70470m);
            this.F.clear();
            yd ydVar = this.G;
            ydVar.f86913a.clear();
            ydVar.f86914b.set(false);
            this.H.clear();
            nd ndVar = this.f70487v1;
            if (ndVar != null) {
                kd kdVar = ndVar.f81087d;
                if (kdVar != null && (lifecycle = kdVar.getLifecycle()) != null) {
                    lifecycle.c((androidx.lifecycle.v) ((oh5.n) ndVar.f81088e).getValue());
                }
                ndVar.f81087d = null;
                this.f70487v1 = null;
            }
            this.f70464e = null;
            com.tencent.mm.plugin.appbrand.utils.r0 r0Var = this.L;
            if (r0Var != null) {
                ((CopyOnWriteArraySet) r0Var.f85284a).clear();
                this.L = null;
            }
            ue.b bVar2 = this.W;
            bVar2.f372513a.removeCallbacks(bVar2.f372514b);
            ExecutorService executorService = this.D1;
            if (executorService != null && !((rd5.f) executorService).isShutdown()) {
                ((rd5.f) this.D1).shutdownNow();
            }
            Iterator it7 = new LinkedList(this.I).iterator();
            while (it7.hasNext()) {
                ((Runnable) it7.next()).run();
            }
            this.I.clear();
            com.tencent.mm.plugin.appbrand.widget.k0 k0Var = this.L1;
            if (k0Var != null) {
                com.tencent.mm.sdk.platformtools.m2.j("Luggage.ActionSheetManager", "clearAll", null);
                k0Var.f86488a.clear();
                k0Var.f86489b.clear();
            }
            s();
            c("dispatchDestroy, completed", new Object[0]);
        } catch (Throwable th7) {
            this.f70483t1 = null;
            this.f70485u1 = null;
            throw th7;
        }
    }

    public void G0() {
    }

    public final void H(AppBrandInitConfig appBrandInitConfig) {
        if (!o0()) {
            if (q0() || this.R) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandRuntime", "dispatchNewConfig FATAL!! appId[%s] config[%s]", this.f70470m, appBrandInitConfig);
                return;
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandRuntime", "dispatchNewConfig appId[%s] config[%s] !mInitialized !mFinished !mFinishing, try reload", this.f70470m, appBrandInitConfig);
                X0(appBrandInitConfig, "dispatchNewConfigBeforeInitialized");
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntime", "dispatchNewConfig, appId[%s] config[%s]", this.f70470m, appBrandInitConfig);
        boolean z16 = false;
        if (appBrandInitConfig != null && appBrandInitConfig.f72851g != this.f70472o.f72851g) {
            z16 = true;
        }
        if (z16) {
            this.Y = true;
        }
        r1(appBrandInitConfig);
        if (this.Y || q0()) {
            return;
        }
        Iterator it = new LinkedList(this.H).iterator();
        while (it.hasNext()) {
            ((nc) it.next()).f(this, a0());
        }
    }

    public boolean H0() {
        return false;
    }

    public final void I() {
        nd ndVar = this.f70487v1;
        if (ndVar != null) {
            kd kdVar = ndVar.f81087d;
            boolean z16 = kdVar != null && kdVar.x0();
            com.tencent.mm.sdk.platformtools.m2.j("Luggage.Wxa.RuntimeEmbeddingPageHostImpl", "dispatchPause for host:" + ndVar.f81084a + ", embeddingPage:" + ndVar.f81087d + ", disableVisibilityEvent:" + z16, null);
            if (!z16) {
                ((AppBrandRuntime$$m) ndVar.f81086c).f70510a.J(false);
                return;
            }
            kd kdVar2 = ndVar.f81087d;
            kotlin.jvm.internal.o.d(kdVar2);
            kdVar2.r1();
            return;
        }
        Runnable runnable = new Runnable() { // from class: com.tencent.mm.plugin.appbrand.AppBrandRuntime$$o
            @Override // java.lang.Runnable
            public final void run() {
                this.f70512d.J(false);
            }
        };
        this.X = runnable;
        e1(runnable);
        if (!this.U) {
            this.X = null;
            return;
        }
        ue.b bVar = this.W;
        long millis = TimeUnit.MINUTES.toMillis(30L);
        bVar.getClass();
        nh5.a.g(null, millis >= 0);
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        bVar.f372515c = System.currentTimeMillis();
        bVar.f372516d = millis;
        bVar.f372513a.removeCallbacks(bVar.f372514b);
        bVar.f372513a.postDelayed(bVar.f372514b, millis);
    }

    public void I0() {
    }

    public final void J(boolean z16) {
        boolean zO0 = o0();
        boolean z17 = this.U;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntime", "dispatchPauseImpl(%s), initialized:%b, resumed:%b, destroyed:%b, forDestroy:%b", this, Boolean.valueOf(zO0), Boolean.valueOf(z17), Boolean.valueOf(q0()), Boolean.valueOf(z16));
        if (zO0) {
            if ((z16 || !q0()) && z17) {
                c("onPause", new Object[0]);
                this.U = false;
                J0();
                r11.h hVar = this.M;
                hVar.getClass();
                hVar.f341413a.t(r11.u.TO_BACKGROUND, null);
                this.f70473p.A0();
                this.f70476q.C();
                String str = this.f70470m;
                Iterator it = x0.f86860a;
                if (!TextUtils.isEmpty(str)) {
                    Iterator itC = x0.c(str);
                    while (itC.hasNext()) {
                        ((v0) itC.next()).e(x0.d(str));
                    }
                }
                x0.f(this.f70470m, u0.ON_PAUSE);
                l0(androidx.lifecycle.m.ON_PAUSE);
                l0(androidx.lifecycle.m.ON_STOP);
                this.L.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUserCaptureScreenMonitor", "onPause", null);
                try {
                    com.tencent.mm.sdk.platformtools.e5.a(com.tencent.mm.sdk.platformtools.a3.f181960a, null);
                } catch (SecurityException e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandUserCaptureScreenMonitor", e16, "[NOT CRASH] pause set null callback", new Object[0]);
                }
                com.tencent.mm.plugin.appbrand.jsapi.audio.f.a(this.f70473p);
            }
        }
    }

    public void J0() {
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void K() {
        /*
            r4 = this;
            r11.h r0 = r4.M
            r1 = 0
            nh5.a.d(r1, r0)
            r11.h r0 = r4.M
            r11.f0 r0 = r0.f341413a
            r11.u r2 = r11.u.ON_RESET_TO_TOP_OF_STACK
            r0.t(r2, r1)
            nb1.g r0 = r4.k0()
            if (r0 != 0) goto L17
        L15:
            r0 = r1
            goto L2c
        L17:
            boolean r2 = r0 instanceof com.tencent.mm.plugin.appbrand.platform.window.activity.r0
            if (r2 == 0) goto L1e
            com.tencent.mm.plugin.appbrand.platform.window.activity.r0 r0 = (com.tencent.mm.plugin.appbrand.platform.window.activity.r0) r0
            goto L2c
        L1e:
            boolean r2 = r0 instanceof nb1.o
            if (r2 == 0) goto L15
            nb1.o r0 = (nb1.o) r0
            nb1.g r0 = r0.f309631d
            boolean r2 = r0 instanceof com.tencent.mm.plugin.appbrand.platform.window.activity.r0
            if (r2 == 0) goto L15
            com.tencent.mm.plugin.appbrand.platform.window.activity.r0 r0 = (com.tencent.mm.plugin.appbrand.platform.window.activity.r0) r0
        L2c:
            if (r0 == 0) goto L6c
            boolean r2 = r4.U
            if (r2 == 0) goto L6c
            boolean r2 = r0.w()
            if (r2 == 0) goto L6c
            boolean r2 = r0.x()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r3 = "dispatchResetToTopOfStack runtime isResumed but activity already paused and stopped?:%b, dispatchPause manually"
            r4.c(r3, r2)
            java.lang.String r2 = r4.f70470m
            com.tencent.mm.plugin.appbrand.w0 r2 = com.tencent.mm.plugin.appbrand.x0.d(r2)
            com.tencent.mm.plugin.appbrand.w0 r3 = com.tencent.mm.plugin.appbrand.w0.LAUNCH_MINI_PROGRAM
            if (r2 != r3) goto L5a
            java.lang.String r2 = r4.f70470m
            com.tencent.mm.plugin.appbrand.w0 r3 = com.tencent.mm.plugin.appbrand.w0.HIDE
            com.tencent.mm.plugin.appbrand.x0.g(r2, r3)
        L5a:
            r4.I()
            boolean r0 = r0.x()
            if (r0 == 0) goto L6c
            r11.h r0 = r4.M
            r11.f0 r0 = r0.f341413a
            r11.u r2 = r11.u.ON_CONTAINER_ACTIVITY_STOPPED
            r0.t(r2, r1)
        L6c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.AppBrandRuntime.K():void");
    }

    public void K0() {
        c("StayPausedAndWaitForInitializationTimeout", new Object[0]);
        O();
    }

    public final void L() {
        nd ndVar = this.f70487v1;
        if (ndVar == null) {
            M();
            return;
        }
        AppBrandRuntime appBrandRuntime = ndVar.f81084a;
        boolean z16 = appBrandRuntime.Z;
        mc mcVar = ndVar.f81085b;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("Luggage.Wxa.RuntimeEmbeddingPageHostImpl", "dispatchResume for host:" + appBrandRuntime + ", willRelaunch", null);
            ndVar.a(ndVar.f81087d);
            ((AppBrandRuntime$$l) mcVar).f70509a.M();
            return;
        }
        kd kdVar = ndVar.f81087d;
        boolean z17 = kdVar != null && kdVar.g1();
        kd kdVar2 = ndVar.f81087d;
        boolean z18 = kdVar2 != null && kdVar2.x0();
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.Wxa.RuntimeEmbeddingPageHostImpl", "dispatchResume for host:" + appBrandRuntime + ", embeddingPage:" + ndVar.f81087d + ", sticky:" + z17 + ", disableVisibilityEvent:" + z18, null);
        if (z17) {
            kd kdVar3 = ndVar.f81087d;
            kotlin.jvm.internal.o.d(kdVar3);
            kdVar3.bringToFront();
        }
        if (!z18) {
            ((AppBrandRuntime$$l) mcVar).f70509a.M();
            return;
        }
        kd kdVar4 = ndVar.f81087d;
        kotlin.jvm.internal.o.d(kdVar4);
        kdVar4.C9();
    }

    public void L0() {
    }

    public final void M() {
        boolean z16;
        ue.b bVar = this.W;
        bVar.f372513a.removeCallbacks(bVar.f372514b);
        if (this.X != null) {
            try {
                Iterator it = ((LinkedBlockingDeque) this.H1).iterator();
                while (it.hasNext()) {
                    if (it.next() == this.X) {
                        it.remove();
                        this.X = null;
                        z16 = true;
                        break;
                    }
                }
                z16 = false;
            } finally {
                this.X = null;
            }
        } else {
            z16 = false;
        }
        boolean zO0 = o0();
        boolean z17 = this.U;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntime", "dispatchResumeImpl(%s), initialized:%b, resumed:%b, pendingPauseRemoved:%b", this, Boolean.valueOf(zO0), Boolean.valueOf(z17), Boolean.valueOf(z16));
        if (!zO0 || z17) {
            return;
        }
        c("onResume", new Object[0]);
        if (q0() || this.Y) {
            if (this.Y && H0()) {
                return;
            }
            this.U = true;
            X0(null, "");
            return;
        }
        this.U = true;
        x0.g(this.f70470m, w0.HIDE);
        String str = this.f70470m;
        if (!TextUtils.isEmpty(str)) {
            Iterator itC = x0.c(str);
            while (itC.hasNext()) {
                ((v0) itC.next()).g();
            }
        }
        x0.f(this.f70470m, u0.ON_RESUME);
        l0(androidx.lifecycle.m.ON_START);
        l0(androidx.lifecycle.m.ON_RESUME);
        boolean z18 = this.Z;
        this.f70476q.E();
        this.M.f341413a.t(r11.u.TO_FOREGROUND, "onRuntimeResume");
        this.f70473p.C0(z18);
        S0();
        if (z18) {
            com.tencent.mm.plugin.appbrand.page.g3 g3Var = this.f70476q;
            String strX = X();
            g3Var.getClass();
            g3Var.d0(new com.tencent.mm.plugin.appbrand.page.i4(g3Var, strX, true));
        }
        com.tencent.mm.plugin.appbrand.utils.r0 r0Var = this.L;
        r0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUserCaptureScreenMonitor", "onResume", null);
        try {
            com.tencent.mm.sdk.platformtools.e5.a(com.tencent.mm.sdk.platformtools.a3.f181960a, r0Var.f85285b);
        } catch (SecurityException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandUserCaptureScreenMonitor", e16, "[NOT CRASH] resume set callback", new Object[0]);
        }
        d1();
        this.Y = false;
        this.Z = false;
        this.f70474p0 = false;
        com.tencent.mm.plugin.appbrand.jsapi.audio.f.b(this.f70473p);
    }

    public void M0(t8 t8Var) {
    }

    public void N(Object obj) {
    }

    public void N0() {
        this.f70473p.getF139120e().evaluateJavascript("if (typeof ntrans !== 'undefined') { ntrans.log('xxx ntrans ntrans_init_service start'); }\n", null);
        this.f70473p.getF139120e().evaluateJavascript("if (typeof ntrans !== 'undefined') { ntrans.serviceId = ntrans.id; }\n", null);
    }

    public void O() {
        if (q0()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandRuntime", "finish but destroyed, appId[%s]", this.f70470m);
        } else {
            this.R = true;
            g1(new i2(this));
        }
    }

    public void O0(AppBrandInitConfig appBrandInitConfig, Object obj) {
    }

    public h21.r P() {
        return (h21.r) T(h21.r.class, false);
    }

    public com.tencent.mm.plugin.appbrand.jsapi.f0 P0(Class cls) {
        return null;
    }

    public final String Q() {
        return a0() == null ? "" : a0().f72849e;
    }

    public wg0.a Q0(Class cls) {
        return null;
    }

    public void R0() {
        this.G.b();
    }

    public wd1.g2 S() {
        if (this.f70488w == null) {
            wd1.c0 c0Var = new wd1.c0(this.f70463d, ((wd1.c0) W()).getShareContext());
            this.f70488w = c0Var;
            c0Var.setShouldBringSelfToFrontWhenDialogShown(false);
            we.AuthorizeDialogContainer.a(this, this.f70488w);
        }
        return this.f70488w;
    }

    public void S0() {
    }

    public com.tencent.mm.plugin.appbrand.jsapi.f0 T(Class cls, boolean z16) {
        com.tencent.mm.plugin.appbrand.jsapi.f0 f0VarP0;
        ConcurrentLinkedDeque concurrentLinkedDeque = this.D;
        Iterator itDescendingIterator = concurrentLinkedDeque.descendingIterator();
        while (true) {
            if (!itDescendingIterator.hasNext()) {
                f0VarP0 = null;
                break;
            }
            f0VarP0 = (com.tencent.mm.plugin.appbrand.jsapi.f0) itDescendingIterator.next();
            if (cls.isInstance(f0VarP0)) {
                break;
            }
        }
        if (f0VarP0 == null && (f0VarP0 = P0(cls)) != null) {
            concurrentLinkedDeque.add(f0VarP0);
        }
        if (f0VarP0 != null || !z16) {
            return f0VarP0;
        }
        try {
            com.tencent.mm.plugin.appbrand.jsapi.f0 f0Var = (com.tencent.mm.plugin.appbrand.jsapi.f0) new hn5.b(cls, cls).c().f263458b;
            if (f0Var != null) {
                try {
                    ((m2) concurrentLinkedDeque).add(f0Var);
                } catch (Exception unused) {
                    f0VarP0 = f0Var;
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandRuntime", "Make sure %s has default constructor", cls.getName());
                    return f0VarP0;
                }
            }
            return f0Var;
        } catch (Exception unused2) {
        }
    }

    public void T0() {
    }

    public final Activity U() {
        return mt4.a.a(this.f70463d);
    }

    public void U0() {
    }

    public com.tencent.mm.plugin.appbrand.page.od V() {
        return null;
    }

    public final void V0(e3 e3Var) {
        this.B1.add(e3Var);
    }

    public wd1.g2 W() {
        if (this.f70484u == null) {
            wd1.c0 c0Var = new wd1.c0(this.f70463d, null);
            this.f70484u = c0Var;
            c0Var.setShouldBringSelfToFrontWhenDialogShown(false);
            we.LegacyDialogContainer.a(this, this.f70484u);
        }
        return this.f70484u;
    }

    public final void W0(Class cls, wg0.a aVar) {
        x9 x9Var = this.K;
        x9Var.getClass();
        x9Var.a(cls, new wg0.f(aVar));
    }

    public String X() {
        return this.f70472o == null ? "" : com.tencent.mm.sdk.platformtools.x8.K0(this.f70472o.f72853i) ? P() == null ? "" : P().b() : this.f70472o.f72853i;
    }

    public void X0(AppBrandInitConfig appBrandInitConfig, String str) {
        if (!this.U && (appBrandInitConfig == null || !appBrandInitConfig.f72861t)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntime", "reload but !isResumed, destroy and update config, appId:%s, reason:%s", this.f70470m, str);
            G();
            if (appBrandInitConfig != null) {
                this.f70472o = appBrandInitConfig;
                return;
            }
            return;
        }
        this.f70474p0 = true;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntime", "reload --START-- appId:%s, reason:%s stacktrace=%s", this.f70470m, str, Log.getStackTraceString(new Throwable()));
        xb xbVar = this.f70464e;
        I();
        G();
        m1(xbVar);
        if (appBrandInitConfig == null) {
            appBrandInitConfig = a0();
        }
        n0(appBrandInitConfig);
        if (xbVar != null) {
            xbVar.l(this);
        }
        z0();
        this.f70474p0 = false;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntime", "reload --END-- appId:%s", this.f70470m);
    }

    public com.tencent.mm.plugin.appbrand.jsapi.g0 Y(Class cls) {
        if (cls == null) {
            return null;
        }
        synchronized (this.f70462J) {
            Iterator it = this.f70462J.iterator();
            while (it.hasNext()) {
                com.tencent.mm.plugin.appbrand.jsapi.g0 g0Var = (com.tencent.mm.plugin.appbrand.jsapi.g0) it.next();
                if (cls.isInstance(g0Var)) {
                    return g0Var;
                }
            }
            return null;
        }
    }

    public void Y0(ec ecVar) {
        g1(new r2(this, ecVar));
    }

    public com.tencent.mm.plugin.appbrand.appstorage.t1 Z() {
        if (this.A[0] == null) {
            if (q0() || this.R) {
                return null;
            }
            synchronized (this.A) {
                if (this.A[0] == null) {
                    c("getFileSystem-installFileSystem(forceCreate=true)", new Object[0]);
                    p0(true);
                }
            }
        }
        return this.A[0];
    }

    public void Z0(boolean z16, int i16, boolean z17) {
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.n2
    public void Z3(c65.a aVar) {
        this.f70468i.Z3(aVar);
    }

    public AppBrandInitConfig a0() {
        return this.f70472o;
    }

    public void a1(int i16) {
    }

    @Override // ia1.u
    public com.tencent.mm.plugin.appbrand.jsapi.f0 b(Class cls) {
        return T(cls, !this.f70497z1);
    }

    public boolean b0() {
        return false;
    }

    public void b1(boolean z16, int i16) {
    }

    public final void c(String str, Object... objArr) {
        AppBrandInitConfig appBrandInitConfig = this.f70472o;
        if (objArr != null && objArr.length > 0) {
            str = String.format(Locale.ENGLISH, str, objArr);
        }
        Object[] objArr2 = new Object[5];
        objArr2[0] = Integer.valueOf(hashCode());
        objArr2[1] = appBrandInitConfig == null ? "" : appBrandInitConfig.f72849e;
        objArr2[2] = appBrandInitConfig != null ? appBrandInitConfig.f72848d : "";
        objArr2[3] = Integer.valueOf(appBrandInitConfig == null ? -1 : appBrandInitConfig.f72851g);
        objArr2[4] = str;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntime", "AppBrandRuntimeProfile|%d|%s|%s|%d| %s", objArr2);
    }

    public com.tencent.mm.plugin.appbrand.widget.k0 c0() {
        if (this.L1 == null) {
            this.L1 = new com.tencent.mm.plugin.appbrand.widget.k0();
        }
        return this.L1;
    }

    public void c1(boolean z16, String str, com.tencent.mm.plugin.appbrand.appcache.h8 h8Var) {
    }

    public com.tencent.mm.plugin.appbrand.page.g3 d0() {
        return this.f70476q;
    }

    public void d1() {
        f1(new p2(this));
    }

    public com.tencent.mm.plugin.appbrand.pip.o0 e0() {
        if (d0() == null) {
            return null;
        }
        com.tencent.mm.plugin.appbrand.pip.o0 o0Var = this.f70481s1;
        if (o0Var != null) {
            return o0Var;
        }
        com.tencent.mm.plugin.appbrand.pip.o0 o0Var2 = new com.tencent.mm.plugin.appbrand.pip.o0(this.f70463d, this, new AppBrandRuntime$$e(this));
        this.f70481s1 = o0Var2;
        return o0Var2;
    }

    public void e1(Runnable runnable) {
        if (this.R || q0()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandRuntime", "runOnRuntimeInitialized runtime[%s] finishing, stack %s", this.f70470m, Log.getStackTraceString(new Throwable()));
        } else if (o0()) {
            g1(runnable);
        } else {
            ((LinkedBlockingDeque) this.H1).offerLast(runnable);
        }
    }

    public final AppBrandRuntime f0() {
        xb xbVar = this.f70464e;
        if (xbVar == null) {
            return null;
        }
        return xbVar.i(this);
    }

    public final void f1(Runnable runnable) {
        if (runnable == null || q0()) {
            return;
        }
        com.tencent.mm.plugin.appbrand.utils.j3 j3VarA = com.tencent.mm.plugin.appbrand.utils.j3.a(this.f70468i, runnable);
        keep(j3VarA);
        ((rd5.t0) rd5.t0.f344539d).j(j3VarA, 0L);
    }

    public void finalize() throws Throwable {
        super.finalize();
        this.f70466g.removeCallbacksAndMessages(null);
    }

    public t8 g0() {
        return this.f70473p;
    }

    public final void g1(Runnable runnable) {
        h1(runnable, 0L);
    }

    @Override // ia1.u
    public String getAppId() {
        return this.f70470m;
    }

    @Override // ia1.u
    public r11.b getAppState() {
        return this.M.b();
    }

    public com.tencent.mm.plugin.appbrand.ui.tc h0() {
        return this.f70480s;
    }

    public final void h1(Runnable runnable, long j16) {
        if (runnable == null) {
            return;
        }
        if (q0()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandRuntime", "scheduleToUiThreadDelayed() but finished, stackTrace = %s", Log.getStackTraceString(new Throwable()));
            return;
        }
        if (j16 < 0) {
            j16 = 0;
        }
        if (com.tencent.mm.sdk.platformtools.x3.e() && 0 == j16) {
            runnable.run();
        } else {
            this.f70466g.postDelayed(runnable, j16);
        }
    }

    public h21.o0 i0() {
        return (h21.o0) b(h21.o0.class);
    }

    public final wg0.a i1(Class cls) {
        x9 x9Var = this.K;
        wg0.a aVarB = x9Var.b(cls);
        if (aVarB != null) {
            return (wg0.a) cls.cast(aVarB);
        }
        wg0.a aVarQ0 = Q0(cls);
        if (aVarQ0 != null) {
            x9Var.a(cls, new wg0.f((wg0.a) cls.cast(aVarQ0)));
        } else if (cls == com.tencent.mm.plugin.appbrand.widget.h0.class) {
            return (wg0.a) cls.cast(com.tencent.mm.plugin.appbrand.widget.h0.f85887z0);
        }
        return (wg0.a) cls.cast(aVarQ0);
    }

    public void j(int i16, int i17, ec ecVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntime", "addKeyEventObserver", null);
        g1(new q2(this, ecVar, i17, i16));
    }

    public int j0() {
        return this.f70472o.f72851g;
    }

    public final void j1(h21.r rVar) {
        Map map;
        String strA = this.f70470m;
        h21.h2 h2Var = (h21.h2) uc.f.a(h21.h2.class);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntime", "setConfigEntryPath before %s", h2Var);
        if (h2Var != null) {
            strA = ((j61.k2) h2Var).a(strA);
        }
        com.tencent.mm.sdk.platformtools.r4 r4VarH = com.tencent.mm.sdk.platformtools.r4.H(strA + "_entryPagePath");
        String strT = r4VarH != null ? r4VarH.t("keyEntryPagePath", "") : "";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntime", "setConfigEntryPath configEntryPath : %s ", strT);
        if (!TextUtils.isEmpty(strT)) {
            rVar.getClass();
            boolean z16 = false;
            if (!TextUtils.isEmpty(strT)) {
                synchronized (rVar.f258349h) {
                    String strI = !((HashMap) rVar.f258350i).containsKey(strT) ? com.tencent.mm.plugin.appbrand.appstorage.k1.i(strT) : strT;
                    if (((HashMap) rVar.f258350i).containsKey(strI) || (rVar.f258345d && (map = rVar.f258351m) != null && map.containsKey(strI))) {
                        z16 = true;
                    }
                }
            }
            if (z16) {
                rVar.I = strT;
                rVar.f258344J = true;
            } else {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandRuntime", "setConfigEntryPath urlInPages is false", null);
            }
        }
        ((m2) this.D).add(rVar);
    }

    public final void k(kd page) {
        if (this.f70487v1 == null) {
            this.f70487v1 = new s2(this, this, new AppBrandRuntime$$l(this), new AppBrandRuntime$$m(this));
        }
        nd ndVar = this.f70487v1;
        ndVar.getClass();
        kotlin.jvm.internal.o.g(page, "page");
        kd kdVar = ndVar.f81087d;
        if (!(kdVar != null && kdVar.compareTo(page) == 0)) {
            com.tencent.mm.sdk.platformtools.m2.j("Luggage.Wxa.RuntimeEmbeddingPageHostImpl", "attachEmbeddingPage for host:" + ndVar.f81084a + ", embeddingPage:" + page, null);
            ndVar.f81087d = page;
            if (page.x0()) {
                page.getLifecycle().a((androidx.lifecycle.v) ((oh5.n) ndVar.f81088e).getValue());
            }
            page.Y8(ndVar);
        }
        this.f70487v1.getClass();
    }

    public nb1.g k0() {
        xb xbVar = this.f70464e;
        if (xbVar != null) {
            return xbVar.getWindowAndroid();
        }
        Object[] objArr = new Object[2];
        objArr[0] = this.f70470m;
        nb1.g gVar = this.f70465f;
        objArr[1] = gVar == null ? null : gVar.getClass().getName();
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandRuntime", "getWindowAndroid getRuntimeContainer is NULL appId[%s], return default %s", objArr);
        nb1.g gVar2 = this.f70465f;
        if (gVar2 != null) {
            return gVar2;
        }
        com.tencent.mm.plugin.appbrand.platform.window.activity.r0 r0Var = new com.tencent.mm.plugin.appbrand.platform.window.activity.r0();
        this.f70465f = r0Var;
        return r0Var;
    }

    public final void k1(boolean z16) {
        if (s1()) {
            return;
        }
        this.f70494y0 = z16;
        com.tencent.mm.plugin.appbrand.page.u2 currentPage = d0() == null ? null : d0().getCurrentPage();
        if (currentPage != null) {
            currentPage.K();
        }
    }

    @Override // c65.b
    public void keep(c65.a aVar) {
        this.f70468i.keep(aVar);
    }

    public boolean l(com.tencent.mm.plugin.appbrand.jsapi.g0 g0Var) {
        if (g0Var == null) {
            return false;
        }
        synchronized (this.f70462J) {
            this.f70462J.add(g0Var);
        }
        return true;
    }

    public final void l1(com.tencent.mm.plugin.appbrand.jsapi.f0 f0Var, boolean z16) {
        ConcurrentLinkedDeque concurrentLinkedDeque = this.D;
        if (z16) {
            Class<?> cls = f0Var.getClass();
            nh5.a.e(cls, com.tencent.mm.plugin.appbrand.jsapi.f0.class);
            Iterator itDescendingIterator = concurrentLinkedDeque.descendingIterator();
            while (true) {
                if (!itDescendingIterator.hasNext()) {
                    break;
                } else if (cls.isInstance((com.tencent.mm.plugin.appbrand.jsapi.f0) itDescendingIterator.next())) {
                    itDescendingIterator.remove();
                    break;
                }
            }
        }
        concurrentLinkedDeque.add(f0Var);
    }

    public final boolean m() {
        if (!this.f70469l1) {
            return false;
        }
        Activity activityU = U();
        return ((activityU != null && activityU.isFinishing()) || this.f70476q == null || this.f70476q.getCurrentPage() == null || this.f70476q.getCurrentPage().R) ? false : true;
    }

    public void m0() {
        if (q0()) {
            com.tencent.mm.plugin.appbrand.ui.tc tcVar = this.f70480s;
            if (tcVar != null) {
                com.tencent.mm.plugin.appbrand.ui.t5.b(tcVar);
            }
            this.f70480s = null;
            return;
        }
        if (this.f70480s == null) {
            return;
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        jc1.l.i(this.f70472o.f72848d, "public:prepare", "Loading\u9875\u9690\u85cf");
        Object[] objArr = new Object[3];
        objArr[0] = this.f70470m;
        com.tencent.mm.plugin.appbrand.ui.tc tcVar2 = this.f70480s;
        objArr[1] = tcVar2 != null ? tcVar2.getClass().getName() : null;
        objArr[2] = Log.getStackTraceString(new Throwable());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntime", "hideSplash[AppBrandSplashAd], appId:%s, splash:%s, stack:%s", objArr);
        c3 c3Var = new c3(this);
        if (this.f70480s instanceof com.tencent.mm.plugin.appbrand.ui.xc) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntime", "[weishi] hideSplash, hideLoadingSplashFromRuntime, appId:%s", this.f70470m);
            ((com.tencent.mm.plugin.appbrand.ui.xc) this.f70480s).i(c3Var);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntime", "hideSplash, animateHide, appId:%s", this.f70470m);
            this.f70480s.y(c3Var);
        }
    }

    public void m1(xb xbVar) {
        xb xbVar2 = this.f70464e;
        if (xbVar2 != null && xbVar2 != xbVar) {
            xbVar2.k(this);
        }
        this.f70464e = xbVar;
        hd hdVar = this.E;
        if (xbVar != null) {
            hdVar.b(xbVar);
        } else {
            hdVar.a();
        }
    }

    public void n() {
        o(null, null);
    }

    public final void n0(AppBrandInitConfig appBrandInitConfig) {
        if (appBrandInitConfig == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntime", "null current config, ignored", null);
            return;
        }
        c("init start", new Object[0]);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntime", "AppBrandRuntimeProfile| init start config:%s", appBrandInitConfig);
        this.f70472o = appBrandInitConfig;
        this.f70470m = appBrandInitConfig.f72848d;
        if (this.f70496z) {
            jc1.l.d(this.f70470m, true);
        }
        this.M = new r11.h(this);
        this.M.f341413a.n();
        this.M.a(new r11.f() { // from class: com.tencent.mm.plugin.appbrand.AppBrandRuntime$$n
            @Override // r11.f
            public final void a(String str, r11.b bVar) {
                String str2;
                AppBrandRuntime appBrandRuntime = this.f70511d;
                appBrandRuntime.getClass();
                HashMap map = new HashMap();
                int iOrdinal = bVar.ordinal();
                if (iOrdinal == 0) {
                    str2 = "active";
                } else if (iOrdinal == 1) {
                    str2 = "background";
                } else if (iOrdinal != 2) {
                    return;
                } else {
                    str2 = "suspend";
                }
                map.put("status", str2);
                com.tencent.mm.plugin.appbrand.page.m2 m2Var = new com.tencent.mm.plugin.appbrand.page.m2();
                m2Var.t(map);
                m2Var.u(appBrandRuntime.g0());
                m2Var.m();
            }
        });
        this.N = new w2(this);
        this.P = new LifecycleScope("Wxa#" + this.f70470m, this.N, 4);
        ((LinkedBlockingDeque) this.H1).clear();
        this.I1.f366860a.set(2);
        this.S = false;
        this.V.set(false);
        this.R = false;
        this.Y = false;
        this.Z = false;
        F0();
        c("init end", new Object[0]);
    }

    public boolean n1() {
        if (this.M == null) {
            return false;
        }
        r11.f0 f0Var = this.M.f341413a;
        gt4.j jVar = f0Var.f255857e;
        return jVar == null ? false : ((Boolean) new r11.r(f0Var, 1000L, Boolean.FALSE).a(new com.tencent.mm.sdk.platformtools.q3(jVar.getLooper()))).booleanValue();
    }

    public final void o(Object obj, Runnable runnable) {
        g1(new j2(this, runnable, obj));
    }

    public final boolean o0() {
        return this.I1.f366860a.get() == 0;
    }

    public boolean o1() {
        return true;
    }

    public final void p0(boolean z16) {
        if (z16) {
            c("installFileSystem(forceCreate=true)-createFileSystem", new Object[0]);
            synchronized (this.A) {
                this.A[0] = u();
            }
            return;
        }
        com.tencent.mm.plugin.appbrand.appstorage.t1[] t1VarArr = this.A;
        if (t1VarArr[0] == null) {
            synchronized (t1VarArr) {
                if (this.A[0] == null) {
                    c("installFileSystem(forceCreate=false)-createFileSystem", new Object[0]);
                    this.A[0] = u();
                }
            }
        }
    }

    public boolean p1(Runnable runnable) {
        return false;
    }

    public final boolean q0() {
        return this.V.get();
    }

    public void q1() {
        com.tencent.mm.plugin.appbrand.ui.tc tcVar = this.f70480s;
        if (tcVar != null) {
            com.tencent.mm.plugin.appbrand.ui.t5.b(tcVar);
            this.f70480s = null;
        }
        jc1.l.i(this.f70472o.f72848d, "public:prepare", "Loading\u9875\u5c55\u793a");
        com.tencent.mm.plugin.appbrand.ui.tc tcVarY = y();
        if (tcVarY == null) {
            return;
        }
        tcVarY.m(a0().f72850f, a0().f72849e);
        View view = tcVarY.getView();
        y2 y2Var = new y2(this, view, tcVarY);
        this.f70482t = true;
        this.f70480s = tcVarY;
        we.LoadingSplash.a(this, view);
        Object[] objArr = new Object[2];
        objArr[0] = this.f70470m;
        com.tencent.mm.plugin.appbrand.ui.tc tcVar2 = this.f70480s;
        objArr[1] = tcVar2 == null ? "null" : tcVar2.getClass().getSimpleName();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntime", "showSplash[AppBrandSplashAd], appId:%s, splash:%s", objArr);
        this.f70478r.setOnHierarchyChangeListener(new b3(this, view, y2Var));
    }

    public boolean r0() {
        return false;
    }

    public void r1(AppBrandInitConfig appBrandInitConfig) {
        this.f70472o = appBrandInitConfig;
    }

    public final void s() {
        if (this.C == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandRuntime", "[DirectGame] closeDirectGameCoverViewContainer, coverViewContainer is null, appId:%s", this.f70470m);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntime", "[DirectGame] closeDirectGameCoverViewContainer, appId:%s", this.f70470m);
        q21.b bVar = this.C;
        bVar.getClass();
        bVar.f332533d.g1(new q21.a(bVar));
        this.C = null;
        if (this.f70473p != null) {
            t8 t8Var = this.f70473p;
            if (t8Var.K != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandService", "[DirectGame] destroyServiceDirectGameComponentView " + t8Var.K.hashCode(), null);
                q21.d dVar = t8Var.K;
                AppBrandRuntime runtime = dVar.getRuntime();
                if (runtime != null) {
                    runtime.g1(new q21.c(dVar));
                }
                t8Var.K = null;
            }
        }
    }

    public boolean s0() {
        return false;
    }

    public boolean s1() {
        return true;
    }

    public cb1.v t() {
        return new cb1.v(this);
    }

    public boolean t0() {
        return false;
    }

    public String toString() {
        return String.format(Locale.ENGLISH, "[AppBrandRuntime::%s::%s::%d::@%d]", this.f70470m, Q(), Integer.valueOf(this.f70472o.f72851g), Integer.valueOf(hashCode()));
    }

    public com.tencent.mm.plugin.appbrand.appstorage.t1 u() {
        return new com.tencent.mm.plugin.appbrand.appstorage.f2(new LinkedList());
    }

    public boolean u0() {
        xb xbVar = this.f70464e;
        return xbVar != null && xbVar.m(this);
    }

    public boolean v0(String str) {
        if (this.f70489w1 == null) {
            return false;
        }
        for (int i16 = 0; i16 < this.f70489w1.length(); i16++) {
            if (this.f70489w1.optString(i16).equals(str)) {
                return true;
            }
        }
        return false;
    }

    public boolean w0() {
        return false;
    }

    public boolean x0(String str) {
        if (this.f70492x1 == null) {
            return false;
        }
        for (int i16 = 0; i16 < this.f70492x1.length(); i16++) {
            if (this.f70492x1.optString(i16).equals(str)) {
                return true;
            }
        }
        return false;
    }

    public com.tencent.mm.plugin.appbrand.ui.tc y() {
        return null;
    }

    public boolean y0() {
        com.tencent.mm.plugin.appbrand.ui.tc tcVar = this.f70480s;
        boolean zB = tcVar instanceof com.tencent.mm.plugin.appbrand.ui.uc ? ((com.tencent.mm.plugin.appbrand.ui.uc) tcVar).b() : false;
        Object[] objArr = new Object[3];
        objArr[0] = Boolean.valueOf(zB);
        objArr[1] = this.f70470m;
        com.tencent.mm.plugin.appbrand.ui.tc tcVar2 = this.f70480s;
        objArr[2] = tcVar2 == null ? "null" : tcVar2.getClass().getSimpleName();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntime", "isShowingSplashAd[AppBrandSplashAd]:%s, appId:%s, splash:%s", objArr);
        return zB;
    }

    public final void z0() {
        synchronized (this) {
            if (this.T) {
                throw new RuntimeException("Already invoked launch()");
            }
            this.T = true;
            this.U = true;
            this.f70482t = false;
            this.I.clear();
            this.Q = null;
        }
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.f70477q1 = jElapsedRealtime;
        try {
            c("launch start", new Object[0]);
            this.f70472o.f72861t = false;
            I0();
            if (!q0() && !this.R) {
                je.g.b("AppBrandRuntimeProfile| onCreatePrivate" + this.f70470m, new Runnable() { // from class: com.tencent.mm.plugin.appbrand.AppBrandRuntime$$i
                    @Override // java.lang.Runnable
                    public final void run() {
                        final AppBrandRuntime appBrandRuntime = this.f70506d;
                        appBrandRuntime.c("appOnCreate", new Object[0]);
                        String str = com.tencent.mm.sdk.platformtools.a3.f181961b;
                        com.tencent.mm.ipcinvoker.d0.b(str, appBrandRuntime.E1);
                        com.tencent.mm.ipcinvoker.d0.c(str, appBrandRuntime.F1);
                        appBrandRuntime.W0(c41.k.class, new y9());
                        appBrandRuntime.W0(com.tencent.mm.plugin.appbrand.networking.d0.class, new com.tencent.mm.plugin.appbrand.networking.f0(appBrandRuntime));
                        appBrandRuntime.W0(l21.e.class, new com.tencent.mm.plugin.appbrand.luggage.customize.d0(appBrandRuntime));
                        appBrandRuntime.W0(l21.d.class, new com.tencent.mm.plugin.appbrand.luggage.customize.c0(appBrandRuntime));
                        je.g.b("AppBrandRuntimeProfile|onCreate", new Runnable() { // from class: com.tencent.mm.plugin.appbrand.AppBrandRuntime$$b
                            @Override // java.lang.Runnable
                            public final void run() {
                                appBrandRuntime.C0();
                            }
                        });
                        x91.a.a(appBrandRuntime.f70470m);
                        appBrandRuntime.M.f341413a.t(r11.u.TO_FOREGROUND, "onRuntimeCreate");
                        x0.g(appBrandRuntime.f70470m, w0.HIDE);
                        String str2 = appBrandRuntime.f70470m;
                        if (!TextUtils.isEmpty(str2)) {
                            Iterator itC = x0.c(str2);
                            while (itC.hasNext()) {
                                ((v0) itC.next()).b();
                            }
                        }
                        x0.f(appBrandRuntime.f70470m, u0.ON_CREATE);
                        ((androidx.lifecycle.b0) ((w2) appBrandRuntime.N).f85682d).i(androidx.lifecycle.n.RESUMED);
                        appBrandRuntime.d1();
                    }
                });
                this.A1 = jc1.l.f(this.f70470m, "public:prepare", "\u5c0f\u7a0b\u5e8f\u542f\u52a8\u8d44\u6e90\u51c6\u5907");
                je.g.b("AppBrandRuntimeProfile| prepare(AllDoneInitNotify)" + this.f70470m, new Runnable() { // from class: com.tencent.mm.plugin.appbrand.AppBrandRuntime$$j
                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        AppBrandRuntime appBrandRuntime = this.f70507d;
                        appBrandRuntime.getClass();
                        g3 g3Var = new g3(appBrandRuntime, null);
                        ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue(appBrandRuntime.B1);
                        appBrandRuntime.C1 = concurrentLinkedQueue;
                        appBrandRuntime.B1 = new LinkedList();
                        Iterator it = concurrentLinkedQueue.iterator();
                        ExecutorService executorService = appBrandRuntime.D1;
                        if (executorService != null && !((rd5.f) executorService).isShutdown()) {
                            ((rd5.f) appBrandRuntime.D1).shutdownNow();
                        }
                        appBrandRuntime.D1 = ((rd5.t0) rd5.t0.f344539d).n(String.format("appbrand_runtime_%s", Integer.valueOf(appBrandRuntime.hashCode())), 6, 12, new LinkedBlockingQueue());
                        LinkedList linkedList = new LinkedList();
                        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                        while (it.hasNext()) {
                            final e3 e3Var = (e3) it.next();
                            e3Var.f73558a = new x2(appBrandRuntime, concurrentLinkedQueue, e3Var, atomicBoolean, g3Var);
                            if (e3Var.e()) {
                                e3Var.b();
                                try {
                                    ExecutorService executorService2 = appBrandRuntime.D1;
                                    Objects.requireNonNull(executorService2);
                                    ((rd5.f) executorService2).execute(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.AppBrandRuntime$$c
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            e3 e3Var2 = e3Var;
                                            e3Var2.b();
                                            e3Var2.c();
                                        }
                                    });
                                } catch (RejectedExecutionException unused) {
                                    appBrandRuntime.c("try prepare but ThreadPool shut down", new Object[0]);
                                    return;
                                }
                            } else {
                                linkedList.add(e3Var);
                            }
                        }
                        Iterator it5 = linkedList.iterator();
                        while (it5.hasNext()) {
                            e3 e3Var2 = (e3) it5.next();
                            jc1.l.e(appBrandRuntime.f70472o.f72848d, "internal:prepare", e3Var2.b());
                            e3Var2.b();
                            e3Var2.c();
                            jc1.l.g(appBrandRuntime.f70472o.f72848d);
                        }
                    }
                });
                je.g.b("AppBrandRuntimeProfile| showSplash " + this.f70470m, new Runnable() { // from class: com.tencent.mm.plugin.appbrand.AppBrandRuntime$$k
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f70508d.q1();
                    }
                });
                this.G1.c(10000L, 10000L);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandRuntime", "AppBrandRuntimeProfile| finish() called during onLaunch, appId:%s", this.f70470m);
        } finally {
            c("launch end, cost:%dms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        }
    }
}
