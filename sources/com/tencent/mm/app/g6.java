package com.tencent.mm.app;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.tencent.tinker.entry.ApplicationLike;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public enum g6 {
    INSTANCE;

    public static final com.tencent.mm.sdk.platformtools.f5 Q = new com.tencent.mm.sdk.platformtools.f5("StartupCostReporter_kvstat", TimeUnit.DAYS.toMillis(1), false, true);
    public static final long R;
    public static final long S;
    public static final long T;
    public static final long U;

    /* renamed from: d, reason: collision with root package name */
    public final Handler f50802d = new Handler(Looper.getMainLooper());

    /* renamed from: e, reason: collision with root package name */
    public android.app.Application f50803e = null;

    /* renamed from: f, reason: collision with root package name */
    public String f50804f = "";

    /* renamed from: g, reason: collision with root package name */
    public long f50805g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f50806h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f50807i = 0;

    /* renamed from: m, reason: collision with root package name */
    public long f50808m = 0;

    /* renamed from: n, reason: collision with root package name */
    public long f50809n = 0;

    /* renamed from: o, reason: collision with root package name */
    public boolean f50810o = false;

    /* renamed from: p, reason: collision with root package name */
    public boolean f50811p = false;

    /* renamed from: q, reason: collision with root package name */
    public long f50812q = 0;

    /* renamed from: r, reason: collision with root package name */
    public volatile boolean f50813r = false;

    /* renamed from: s, reason: collision with root package name */
    public boolean f50814s = true;

    /* renamed from: t, reason: collision with root package name */
    public boolean f50815t = false;

    /* renamed from: u, reason: collision with root package name */
    public volatile boolean f50816u = false;

    /* renamed from: v, reason: collision with root package name */
    public final byte[] f50817v = new byte[0];

    /* renamed from: w, reason: collision with root package name */
    public boolean f50818w = false;

    /* renamed from: x, reason: collision with root package name */
    public long f50819x = -1;

    /* renamed from: y, reason: collision with root package name */
    public long f50820y = -1;

    /* renamed from: z, reason: collision with root package name */
    public final boolean[] f50821z = {false};
    public final byte[] A = new byte[0];
    public boolean B = false;
    public long C = -1;
    public boolean D = false;
    public final Map E = new ConcurrentHashMap(16);
    public e6 F = null;
    public d6 G = null;
    public final int[] H = {0, 0};
    public final int[] I = {0, 0};

    /* renamed from: J, reason: collision with root package name */
    public final Runnable f50801J = new t5(this);
    public final Runnable K = new u5(this);
    public final Runnable L = new v5(this);
    public final Runnable M = new w5(this);
    public final Application.ActivityLifecycleCallbacks N = new a6(this);

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        R = timeUnit.toMillis(1L);
        S = timeUnit.toMillis(5L);
        T = timeUnit.toMillis(5L);
        U = TimeUnit.MINUTES.toMillis(10L);
    }

    g6() {
    }

    public final int c(boolean z16) {
        int i16;
        synchronized (this.H) {
            i16 = this.H[z16 ? (char) 1 : (char) 0];
        }
        return i16;
    }

    public long d(f6 f6Var) {
        Long l16 = (Long) ((ConcurrentHashMap) this.E).get(f6Var);
        if (l16 == null) {
            return -1L;
        }
        return l16.longValue();
    }

    public void e(ApplicationLike applicationLike, e6 e6Var) {
        if (this.f50813r) {
            b5.f("MicroMsg.StartupCostReporter", "[tomys] Already installed.", new Object[0]);
            return;
        }
        this.f50805g = applicationLike.getApplicationStartElapsedTime();
        this.f50806h = SystemClock.elapsedRealtime();
        this.f50807i = SystemClock.uptimeMillis();
        this.f50810o = g(false);
        android.app.Application application = applicationLike.getApplication();
        this.f50803e = application;
        this.f50804f = v55.u0.a(application);
        this.F = e6Var;
        this.f50803e.registerActivityLifecycleCallbacks(this.N);
        this.f50802d.post(this.f50801J);
        this.f50813r = true;
        b5.e("MicroMsg.StartupCostReporter", "[tomys] install, startup_begin_ts:%s, install_ts:%s, install_ts_nh:%s, install_cgroup_foreground:%s", Long.valueOf(this.f50805g), Long.valueOf(this.f50806h), Long.valueOf(this.f50807i), Boolean.valueOf(this.f50810o));
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x00bc, code lost:
    
        if (r6.importance != 100) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00be, code lost:
    
        r9 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean g(boolean r9) {
        /*
            r8 = this;
            java.lang.String r0 = "MicroMsg.StartupCostReporter"
            if (r9 == 0) goto L1d
            boolean r1 = com.tencent.mm.sdk.platformtools.a3.u()
            if (r1 != 0) goto L1d
            rd5.u0 r1 = rd5.t0.f344539d
            com.tencent.mm.app.s5 r2 = new com.tencent.mm.app.s5
            r2.<init>(r8)
            rd5.t0 r1 = (rd5.t0) r1
            r1.getClass()
            r3 = 0
            de5.c r1 = r1.l(r2, r3)
            goto L1e
        L1d:
            r1 = 0
        L1e:
            java.io.File r2 = new java.io.File
            java.lang.String r3 = "/proc/self/cgroup"
            r2.<init>(r3)
            r3 = 1
            r4 = 0
            java.io.BufferedReader r5 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L62
            java.io.FileReader r6 = new java.io.FileReader     // Catch: java.lang.Throwable -> L62
            r6.<init>(r2)     // Catch: java.lang.Throwable -> L62
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L62
        L31:
            java.lang.String r2 = r5.readLine()     // Catch: java.lang.Throwable -> L58
            if (r2 == 0) goto L54
            java.lang.String r6 = "top-app"
            boolean r6 = r2.contains(r6)     // Catch: java.lang.Throwable -> L58
            if (r6 == 0) goto L44
            r5.close()     // Catch: java.lang.Throwable -> L62
            r2 = r3
            goto L6b
        L44:
            java.lang.String r6 = "background"
            boolean r6 = r2.contains(r6)     // Catch: java.lang.Throwable -> L58
            if (r6 != 0) goto L54
            java.lang.String r6 = "restricted"
            boolean r2 = r2.contains(r6)     // Catch: java.lang.Throwable -> L58
            if (r2 == 0) goto L31
        L54:
            r5.close()     // Catch: java.lang.Throwable -> L62
            goto L6a
        L58:
            r2 = move-exception
            r5.close()     // Catch: java.lang.Throwable -> L5d
            goto L61
        L5d:
            r5 = move-exception
            r2.addSuppressed(r5)     // Catch: java.lang.Throwable -> L62
        L61:
            throw r2     // Catch: java.lang.Throwable -> L62
        L62:
            r2 = move-exception
            java.lang.String r5 = "[-] Fail to read cgroup file."
            java.lang.Object[] r6 = new java.lang.Object[r4]
            com.tencent.mm.app.b5.d(r0, r2, r5, r6)
        L6a:
            r2 = r4
        L6b:
            if (r2 != 0) goto L73
            if (r1 == 0) goto L72
            r1.cancel(r3)
        L72:
            return r4
        L73:
            int r2 = android.os.Process.myPid()
            int r2 = android.os.Process.getThreadPriority(r2)
            r5 = -10
            if (r2 > r5) goto L81
            r2 = r3
            goto L82
        L81:
            r2 = r4
        L82:
            if (r2 != 0) goto L8a
            if (r1 == 0) goto L89
            r1.cancel(r3)
        L89:
            return r4
        L8a:
            if (r9 == 0) goto Ld9
            if (r1 == 0) goto Ld0
            java.util.concurrent.TimeUnit r9 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Throwable -> Lc0 java.util.concurrent.TimeoutException -> Lc9
            r5 = 500(0x1f4, double:2.47E-321)
            java.lang.Object r9 = r1.get(r5, r9)     // Catch: java.lang.Throwable -> Lc0 java.util.concurrent.TimeoutException -> Lc9
            java.util.List r9 = (java.util.List) r9     // Catch: java.lang.Throwable -> Lc0 java.util.concurrent.TimeoutException -> Lc9
            int r2 = android.os.Process.myPid()     // Catch: java.lang.Throwable -> Lc0 java.util.concurrent.TimeoutException -> Lc9
            int r5 = android.os.Process.myUid()     // Catch: java.lang.Throwable -> Lc0 java.util.concurrent.TimeoutException -> Lc9
            java.util.Iterator r9 = r9.iterator()     // Catch: java.lang.Throwable -> Lc0 java.util.concurrent.TimeoutException -> Lc9
        La4:
            boolean r6 = r9.hasNext()     // Catch: java.lang.Throwable -> Lc0 java.util.concurrent.TimeoutException -> Lc9
            if (r6 == 0) goto Ld0
            java.lang.Object r6 = r9.next()     // Catch: java.lang.Throwable -> Lc0 java.util.concurrent.TimeoutException -> Lc9
            android.app.ActivityManager$RunningAppProcessInfo r6 = (android.app.ActivityManager.RunningAppProcessInfo) r6     // Catch: java.lang.Throwable -> Lc0 java.util.concurrent.TimeoutException -> Lc9
            int r7 = r6.pid     // Catch: java.lang.Throwable -> Lc0 java.util.concurrent.TimeoutException -> Lc9
            if (r7 != r2) goto La4
            int r7 = r6.uid     // Catch: java.lang.Throwable -> Lc0 java.util.concurrent.TimeoutException -> Lc9
            if (r7 != r5) goto La4
            int r9 = r6.importance     // Catch: java.lang.Throwable -> Lc0 java.util.concurrent.TimeoutException -> Lc9
            r0 = 100
            if (r9 != r0) goto Ld0
            r9 = r3
            goto Ld1
        Lc0:
            r9 = move-exception
            java.lang.String r2 = "[tomys] Fail to get running process info, regard as running in background."
            java.lang.Object[] r5 = new java.lang.Object[r4]
            com.tencent.mm.app.b5.d(r0, r9, r2, r5)
            goto Ld0
        Lc9:
            java.lang.String r9 = "[tomys] Timeout when get running process info, regard as running in background."
            java.lang.Object[] r2 = new java.lang.Object[r4]
            com.tencent.mm.app.b5.c(r0, r9, r2)
        Ld0:
            r9 = r4
        Ld1:
            if (r9 != 0) goto Ld9
            if (r1 == 0) goto Ld8
            r1.cancel(r3)
        Ld8:
            return r4
        Ld9:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.app.g6.g(boolean):boolean");
    }

    public void h(f6 f6Var) {
        if (!this.f50813r || this.f50816u) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f50805g;
        synchronized (this.E) {
            ((ConcurrentHashMap) this.E).put(f6Var, Long.valueOf(jElapsedRealtime));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.StartupCostReporter", "[startup] since app startup %s cost %s ms.", f6Var, Long.valueOf(jElapsedRealtime));
        Objects.toString(f6Var);
    }
}
