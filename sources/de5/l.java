package de5;

import android.os.Looper;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.FutureTask;
import java.util.concurrent.RunnableScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import rd5.o;
import rd5.q;
import rd5.t;

/* loaded from: classes11.dex */
public class l extends FutureTask implements RunnableScheduledFuture, h, Delayed, c {

    /* renamed from: u */
    public static final zd5.a f210799u = new k();

    /* renamed from: v */
    public static final AtomicLong f210800v = new AtomicLong();

    /* renamed from: w */
    public static final be5.b f210801w = ae5.j.f2765a;

    /* renamed from: x */
    public static final long f210802x = Looper.getMainLooper().getThread().getId();

    /* renamed from: d */
    public final boolean f210803d;

    /* renamed from: e */
    public long f210804e;

    /* renamed from: f */
    public Thread f210805f;

    /* renamed from: g */
    public long f210806g;

    /* renamed from: h */
    public q f210807h;

    /* renamed from: i */
    public final long f210808i;

    /* renamed from: m */
    public volatile long f210809m;

    /* renamed from: n */
    public final long f210810n;

    /* renamed from: o */
    public Object f210811o;

    /* renamed from: p */
    public final String f210812p;

    /* renamed from: q */
    public ae5.h f210813q;

    /* renamed from: r */
    public ce5.k f210814r;

    /* renamed from: s */
    public final int f210815s;

    /* renamed from: t */
    public Throwable f210816t;

    public l(Runnable runnable, long j16, boolean z16) {
        super(runnable, null);
        this.f210803d = true;
        this.f210804e = 0L;
        this.f210806g = 0L;
        this.f210807h = q.CREATED;
        this.f210808i = f210800v.getAndIncrement();
        this.f210811o = runnable;
        this.f210809m = j16;
        this.f210810n = 0L;
        this.f210812p = getKey();
        int iHashCode = runnable.hashCode();
        this.f210815s = iHashCode;
        this.f210803d = z16;
        if (z16) {
            ((k) f210799u).a(this);
        }
        o.f344521a.d(getKey(), iHashCode, this.f210807h, j16 - System.nanoTime(), 0L, "", z16);
    }

    public final void a(Looper looper) {
        Object objA;
        t tVar = rd5.c.f344477h;
        if (tVar.d()) {
            if (f210802x == Thread.currentThread().getId() || Looper.myLooper() == null || looper != null) {
                return;
            }
            tVar.a(Thread.currentThread(), getKey());
            if (!tVar.b()) {
                if (tVar.c()) {
                    this.f210816t = new RuntimeException("this task has prepared looper, is not " + getKey());
                    return;
                }
                return;
            }
            try {
                ge5.a aVar = new ge5.a(Looper.class, "sThreadLocal");
                synchronized (aVar) {
                    objA = aVar.a(false);
                }
                ((ThreadLocal) objA).set(null);
            } catch (Exception e16) {
                this.f210816t = e16;
            }
        }
    }

    @Override // java.util.concurrent.FutureTask, java.util.concurrent.Future
    public boolean cancel(boolean z16) {
        if (!super.cancel(z16)) {
            return false;
        }
        this.f210807h = q.CANCEL;
        if (this.f210803d) {
            ((k) f210799u).g(this);
        }
        o.f344521a.d(getKey(), this.f210815s, this.f210807h, 0L, 0L, "", this.f210803d);
        ce5.k kVar = this.f210814r;
        if (kVar == null) {
            return true;
        }
        kVar.a(this);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0023, code lost:
    
        if (r10.f210808i < r11.f210808i) goto L41;
     */
    @Override // java.lang.Comparable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int compareTo(java.util.concurrent.Delayed r11) {
        /*
            r10 = this;
            java.util.concurrent.Delayed r11 = (java.util.concurrent.Delayed) r11
            r0 = 0
            if (r11 != r10) goto L6
            goto L3a
        L6:
            boolean r1 = r11 instanceof de5.l
            r2 = 0
            r4 = 1
            r5 = -1
            if (r1 == 0) goto L26
            de5.l r11 = (de5.l) r11
            long r0 = r10.f210809m
            long r6 = r11.f210809m
            long r0 = r0 - r6
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L1a
            goto L35
        L1a:
            if (r0 <= 0) goto L1d
            goto L39
        L1d:
            long r0 = r10.f210808i
            long r2 = r11.f210808i
            int r11 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r11 >= 0) goto L39
            goto L35
        L26:
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.NANOSECONDS
            long r6 = r10.getDelay(r1)
            long r8 = r11.getDelay(r1)
            long r6 = r6 - r8
            int r11 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r11 >= 0) goto L37
        L35:
            r0 = r5
            goto L3a
        L37:
            if (r11 <= 0) goto L3a
        L39:
            r0 = r4
        L3a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: de5.l.compareTo(java.lang.Object):int");
    }

    @Override // java.util.concurrent.FutureTask
    public void done() {
        super.done();
        this.f210811o = null;
    }

    public void finalize() throws Throwable {
        super.finalize();
        q qVar = this.f210807h;
        if (qVar == q.CREATED || qVar == q.WAITING) {
            cancel(false);
        }
    }

    @Override // java.util.concurrent.Delayed
    public long getDelay(TimeUnit timeUnit) {
        return timeUnit.convert(this.f210809m - System.nanoTime(), TimeUnit.NANOSECONDS);
    }

    @Override // de5.h, de5.g
    public String getKey() {
        String str = this.f210812p;
        if (str != null) {
            return str;
        }
        Object obj = this.f210811o;
        return obj instanceof g ? ((g) obj).getKey() : obj.getClass().getName();
    }

    @Override // de5.c
    public q getState() {
        return this.f210807h;
    }

    @Override // de5.c
    public Thread h() {
        return this.f210805f;
    }

    public ae5.h i() {
        ae5.g gVar;
        if (this.f210813q == null) {
            be5.b bVar = f210801w;
            String str = this.f210812p;
            ((be5.a) bVar).getClass();
            HashMap map = be5.a.f14840a;
            synchronized (map) {
                gVar = (ae5.g) map.get(str);
                if (gVar == null) {
                    gVar = new ae5.g(str, new AtomicInteger());
                    map.put(str, gVar);
                }
            }
            this.f210813q = new ae5.h(gVar);
        }
        return this.f210813q;
    }

    @Override // java.util.concurrent.RunnableScheduledFuture
    public boolean isPeriodic() {
        return this.f210810n != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x01b8 A[RETURN] */
    @Override // java.util.concurrent.FutureTask, java.util.concurrent.RunnableFuture, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            Method dump skipped, instructions count: 575
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: de5.l.run():void");
    }

    @Override // java.util.concurrent.FutureTask
    public void setException(Throwable th6) {
        super.setException(th6);
        this.f210807h = q.ERROR;
        this.f210816t = th6;
    }

    public l(Runnable runnable, long j16, long j17, boolean z16) {
        super(runnable, null);
        this.f210803d = true;
        this.f210804e = 0L;
        this.f210806g = 0L;
        this.f210807h = q.CREATED;
        this.f210808i = f210800v.getAndIncrement();
        this.f210811o = runnable;
        this.f210809m = j16;
        this.f210810n = j17;
        this.f210812p = getKey();
        int iHashCode = runnable.hashCode();
        this.f210815s = iHashCode;
        this.f210803d = z16;
        if (z16) {
            ((k) f210799u).a(this);
        }
        o.f344521a.d(getKey(), iHashCode, this.f210807h, j16 - System.nanoTime(), 0L, "", z16);
    }

    public l(Callable callable, long j16, boolean z16) {
        super(callable);
        this.f210803d = true;
        this.f210804e = 0L;
        this.f210806g = 0L;
        this.f210807h = q.CREATED;
        this.f210808i = f210800v.getAndIncrement();
        this.f210811o = callable;
        this.f210809m = j16;
        this.f210810n = 0L;
        this.f210812p = getKey();
        int iHashCode = callable.hashCode();
        this.f210815s = iHashCode;
        this.f210803d = z16;
        if (z16) {
            ((k) f210799u).a(this);
        }
        o.f344521a.d(getKey(), iHashCode, this.f210807h, j16 - System.nanoTime(), 0L, "", z16);
    }
}
