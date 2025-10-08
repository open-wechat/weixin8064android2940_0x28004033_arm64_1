package rd5;

import java.lang.reflect.Field;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.AbstractQueuedSynchronizer;

/* loaded from: classes11.dex */
public final class e extends AbstractQueuedSynchronizer implements de5.h {

    /* renamed from: d, reason: collision with root package name */
    public Runnable f344488d;

    /* renamed from: e, reason: collision with root package name */
    public String f344489e;

    /* renamed from: f, reason: collision with root package name */
    public final AtomicLong f344490f = new AtomicLong(0);

    /* renamed from: g, reason: collision with root package name */
    public final AtomicBoolean f344491g = new AtomicBoolean(false);

    /* renamed from: h, reason: collision with root package name */
    public Future f344492h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ f f344493i;

    public e(f fVar, Runnable runnable) {
        this.f344493i = fVar;
        setState(-1);
        b(runnable);
    }

    public void a() {
        o.f344523c.i("ForkThreadPoolExecutor", "[releaseWork] name=" + this.f344493i.f344509r, new Object[0]);
        Future future = this.f344492h;
        if (future == null || future.isDone()) {
            return;
        }
        this.f344492h.cancel(true);
    }

    public void b(Runnable runnable) {
        Field field;
        String name;
        this.f344488d = runnable;
        if (runnable == null) {
            this.f344489e = this.f344493i.f344509r + "#Worker";
            return;
        }
        if (runnable instanceof de5.h) {
            this.f344489e = ((de5.h) runnable).getKey();
            return;
        }
        if (runnable.getClass() != f.f344496t || (field = f.f344497u) == null) {
            this.f344489e = this.f344493i.f344509r + "#" + runnable.getClass().getName();
            return;
        }
        try {
            name = field.get(runnable).getClass().getName();
        } catch (IllegalAccessException unused) {
            name = runnable.getClass().getName();
        }
        this.f344489e = this.f344493i.f344509r + "#" + name;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return this.f344489e;
    }

    @Override // java.util.concurrent.locks.AbstractQueuedSynchronizer
    public boolean isHeldExclusively() {
        return getState() != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Thread, java.lang.Throwable] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() throws java.lang.Throwable {
        /*
            r8 = this;
            rd5.f r0 = r8.f344493i
            r0.getClass()
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            java.lang.Runnable r2 = r8.f344488d
            r3 = 0
            r8.f344488d = r3
            r4 = 1
            r8.release(r4)
            r5 = 0
            if (r2 != 0) goto L1b
            java.lang.Runnable r2 = r0.f()     // Catch: java.lang.Throwable -> La6
            if (r2 == 0) goto L67
        L1b:
            r8.acquire(r4)     // Catch: java.lang.Throwable -> La6
            java.util.concurrent.atomic.AtomicInteger r6 = r0.f344498d     // Catch: java.lang.Throwable -> La6
            int r6 = r6.get()     // Catch: java.lang.Throwable -> La6
            r7 = 536870912(0x20000000, float:1.0842022E-19)
            if (r6 < r7) goto L2a
            r6 = r4
            goto L2b
        L2a:
            r6 = r5
        L2b:
            if (r6 == 0) goto L3a
            boolean r6 = r1.isInterrupted()     // Catch: java.lang.Throwable -> La6
            if (r6 != 0) goto L3a
            r8.a()     // Catch: java.lang.Throwable -> La6
            r0.q(r8, r4)
            goto L6c
        L3a:
            r6 = 0
            r0.c(r1, r2)     // Catch: java.lang.Throwable -> L7f
            r2.run()     // Catch: java.lang.Throwable -> L6f java.lang.Error -> L76 java.lang.RuntimeException -> L78
            r0.b(r2, r3)     // Catch: java.lang.Throwable -> L7f
            java.util.concurrent.atomic.AtomicLong r1 = r8.f344490f     // Catch: java.lang.Throwable -> La6
            r1.getAndIncrement()     // Catch: java.lang.Throwable -> La6
            java.lang.Runnable r1 = r0.f()     // Catch: java.lang.Throwable -> La6
            if (r1 == 0) goto L62
            r8.b(r1)     // Catch: java.lang.Throwable -> L9c
            rd5.u0 r1 = rd5.t0.f344539d     // Catch: java.lang.Throwable -> L9c
            rd5.t0 r1 = (rd5.t0) r1     // Catch: java.lang.Throwable -> L9c
            r1.getClass()     // Catch: java.lang.Throwable -> L9c
            de5.c r1 = r1.j(r8, r6)     // Catch: java.lang.Throwable -> L9c
            r8.f344492h = r1     // Catch: java.lang.Throwable -> L9c
            r1 = r5
            goto L63
        L62:
            r1 = r4
        L63:
            r8.release(r4)     // Catch: java.lang.Throwable -> L6d
            r4 = r1
        L67:
            if (r4 == 0) goto L6c
            r0.q(r8, r5)
        L6c:
            return
        L6d:
            r2 = move-exception
            goto La9
        L6f:
            r1 = move-exception
            java.lang.Error r3 = new java.lang.Error     // Catch: java.lang.Throwable -> L7a
            r3.<init>(r1)     // Catch: java.lang.Throwable -> L7a
            throw r3     // Catch: java.lang.Throwable -> L7a
        L76:
            r1 = move-exception
            throw r1     // Catch: java.lang.Throwable -> L7a
        L78:
            r1 = move-exception
            throw r1     // Catch: java.lang.Throwable -> L7a
        L7a:
            r3 = move-exception
            r0.b(r2, r1)     // Catch: java.lang.Throwable -> L7f
            throw r3     // Catch: java.lang.Throwable -> L7f
        L7f:
            r1 = move-exception
            java.util.concurrent.atomic.AtomicLong r2 = r8.f344490f     // Catch: java.lang.Throwable -> La6
            r2.getAndIncrement()     // Catch: java.lang.Throwable -> La6
            java.lang.Runnable r2 = r0.f()     // Catch: java.lang.Throwable -> La6
            if (r2 == 0) goto L9e
            r8.b(r2)     // Catch: java.lang.Throwable -> L9c
            rd5.u0 r2 = rd5.t0.f344539d     // Catch: java.lang.Throwable -> L9c
            rd5.t0 r2 = (rd5.t0) r2     // Catch: java.lang.Throwable -> L9c
            r2.getClass()     // Catch: java.lang.Throwable -> L9c
            de5.c r2 = r2.j(r8, r6)     // Catch: java.lang.Throwable -> L9c
            r8.f344492h = r2     // Catch: java.lang.Throwable -> L9c
            goto L9f
        L9c:
            r1 = move-exception
            goto La3
        L9e:
            r5 = r4
        L9f:
            r8.release(r4)     // Catch: java.lang.Throwable -> L9c
            throw r1     // Catch: java.lang.Throwable -> L9c
        La3:
            r2 = r1
            r1 = r5
            goto La9
        La6:
            r1 = move-exception
            r2 = r1
            r1 = r4
        La9:
            if (r1 == 0) goto Lae
            r0.q(r8, r4)
        Lae:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: rd5.e.run():void");
    }

    @Override // java.util.concurrent.locks.AbstractQueuedSynchronizer
    public boolean tryAcquire(int i16) {
        if (!compareAndSetState(0, 1)) {
            return false;
        }
        setExclusiveOwnerThread(Thread.currentThread());
        return true;
    }

    @Override // java.util.concurrent.locks.AbstractQueuedSynchronizer
    public boolean tryRelease(int i16) {
        setExclusiveOwnerThread(null);
        setState(0);
        return true;
    }
}
