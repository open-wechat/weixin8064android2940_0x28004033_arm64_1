package com.tencent.mapsdk.internal;

import android.text.TextUtils;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes11.dex */
public final class ht {

    /* renamed from: a, reason: collision with root package name */
    private static final a f31287a = new a("sw");

    /* renamed from: b, reason: collision with root package name */
    private static final a f31288b = new a("lw");

    /* renamed from: c, reason: collision with root package name */
    private static final a f31289c = new a("mlw");

    /* renamed from: d, reason: collision with root package name */
    private static final a f31290d = new a("qw");

    /* renamed from: e, reason: collision with root package name */
    private static final a f31291e = new a("mqw");

    /* renamed from: f, reason: collision with root package name */
    private static ScheduledThreadPoolExecutor f31292f;

    /* renamed from: g, reason: collision with root package name */
    private static ThreadPoolExecutor f31293g;

    /* renamed from: h, reason: collision with root package name */
    private static ThreadPoolExecutor f31294h;

    /* renamed from: i, reason: collision with root package name */
    private static ThreadPoolExecutor f31295i;

    /* renamed from: j, reason: collision with root package name */
    private static ThreadPoolExecutor f31296j;

    public static class a implements ThreadFactory {

        /* renamed from: a, reason: collision with root package name */
        private String f31297a;

        /* renamed from: b, reason: collision with root package name */
        private final AtomicInteger f31298b = new AtomicInteger(0);

        public a(String str) {
            this.f31297a = str;
            if (TextUtils.isEmpty(str)) {
                this.f31297a = "def";
            }
        }

        private int b() {
            return this.f31298b.get();
        }

        public final a a() {
            this.f31298b.set(0);
            return this;
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "tms-" + this.f31297a + "-" + this.f31298b.incrementAndGet());
            LogUtil.a("\u521b\u5efa\u7ebf\u7a0b\uff1a".concat(String.valueOf(thread)));
            return thread;
        }
    }

    public static synchronized ScheduledThreadPoolExecutor a() {
        if (a(f31292f)) {
            f31292f = new ScheduledThreadPoolExecutor(2, f31287a.a(), new ThreadPoolExecutor.DiscardPolicy());
        }
        return f31292f;
    }

    public static synchronized ThreadPoolExecutor b() {
        if (a(f31293g)) {
            f31293g = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), f31290d.a(), new ThreadPoolExecutor.DiscardPolicy());
        }
        return f31293g;
    }

    public static synchronized ThreadPoolExecutor c() {
        if (a(f31294h)) {
            int iMax = Math.max(4, Runtime.getRuntime().availableProcessors());
            f31294h = new ThreadPoolExecutor(iMax / 2, iMax, 2L, TimeUnit.SECONDS, new LinkedBlockingQueue(), f31291e.a(), new ThreadPoolExecutor.DiscardPolicy());
        }
        return f31294h;
    }

    public static synchronized ThreadPoolExecutor d() {
        if (a(f31295i)) {
            f31295i = new ThreadPoolExecutor(0, 1, 2L, TimeUnit.SECONDS, new LinkedBlockingQueue(), f31288b.a(), new ThreadPoolExecutor.DiscardPolicy());
        }
        return f31295i;
    }

    private static synchronized ThreadPoolExecutor e() {
        if (a(f31296j)) {
            f31296j = new ThreadPoolExecutor(0, Math.max(4, Runtime.getRuntime().availableProcessors()) / 2, 5L, TimeUnit.SECONDS, new LinkedBlockingQueue(), f31289c.a(), new ThreadPoolExecutor.DiscardPolicy());
        }
        return f31296j;
    }

    private static String f() {
        Thread threadCurrentThread = Thread.currentThread();
        return threadCurrentThread + ";" + threadCurrentThread.getState() + ";interrupted=" + Thread.interrupted() + "|" + threadCurrentThread.isInterrupted();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static synchronized boolean a(java.util.concurrent.ExecutorService r5) {
        /*
            java.lang.Class<com.tencent.mapsdk.internal.ht> r0 = com.tencent.mapsdk.internal.ht.class
            monitor-enter(r0)
            r1 = 1
            r2 = 0
            if (r5 == 0) goto L17
            boolean r3 = r5.isShutdown()     // Catch: java.lang.Throwable -> L15
            if (r3 != 0) goto L17
            boolean r3 = r5.isTerminated()     // Catch: java.lang.Throwable -> L15
            if (r3 != 0) goto L17
            r3 = r1
            goto L18
        L15:
            r5 = move-exception
            goto L2e
        L17:
            r3 = r2
        L18:
            boolean r4 = r5 instanceof java.util.concurrent.ThreadPoolExecutor     // Catch: java.lang.Throwable -> L15
            if (r4 == 0) goto L29
            if (r3 == 0) goto L28
            java.util.concurrent.ThreadPoolExecutor r5 = (java.util.concurrent.ThreadPoolExecutor) r5     // Catch: java.lang.Throwable -> L15
            boolean r5 = r5.isTerminating()     // Catch: java.lang.Throwable -> L15
            if (r5 != 0) goto L28
            r3 = r1
            goto L29
        L28:
            r3 = r2
        L29:
            monitor-exit(r0)
            if (r3 != 0) goto L2d
            return r1
        L2d:
            return r2
        L2e:
            monitor-exit(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.ht.a(java.util.concurrent.ExecutorService):boolean");
    }
}
