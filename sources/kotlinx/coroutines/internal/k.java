package kotlinx.coroutines.internal;

import kotlinx.coroutines.d1;
import kotlinx.coroutines.h1;
import kotlinx.coroutines.r1;

/* loaded from: classes12.dex */
public final class k extends kotlinx.coroutines.o0 implements Runnable, h1 {

    /* renamed from: e, reason: collision with root package name */
    public final kotlinx.coroutines.o0 f293151e;

    /* renamed from: f, reason: collision with root package name */
    public final int f293152f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h1 f293153g;

    /* renamed from: h, reason: collision with root package name */
    public final v f293154h;

    /* renamed from: i, reason: collision with root package name */
    public final Object f293155i;
    private volatile int runningWorkers;

    /* JADX WARN: Multi-variable type inference failed */
    public k(kotlinx.coroutines.o0 o0Var, int i16) {
        this.f293151e = o0Var;
        this.f293152f = i16;
        h1 h1Var = o0Var instanceof h1 ? (h1) o0Var : null;
        this.f293153g = h1Var == null ? d1.f292821a : h1Var;
        this.f293154h = new v(false);
        this.f293155i = new Object();
    }

    @Override // kotlinx.coroutines.h1
    public r1 k(long j16, Runnable runnable, th5.l lVar) {
        return this.f293153g.k(j16, runnable, lVar);
    }

    @Override // kotlinx.coroutines.h1
    public void n(long j16, kotlinx.coroutines.q qVar) {
        this.f293153g.n(j16, qVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x002a, code lost:
    
        r1 = r4.f293155i;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002c, code lost:
    
        monitor-enter(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002d, code lost:
    
        r4.runningWorkers--;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0039, code lost:
    
        if (r4.f293154h.c() != 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003b, code lost:
    
        monitor-exit(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003c, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x003d, code lost:
    
        r4.runningWorkers++;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            r4 = this;
            r0 = 0
        L1:
            r1 = r0
        L2:
            kotlinx.coroutines.internal.v r2 = r4.f293154h
            java.lang.Object r2 = r2.d()
            java.lang.Runnable r2 = (java.lang.Runnable) r2
            if (r2 == 0) goto L2a
            r2.run()     // Catch: java.lang.Throwable -> L10
            goto L16
        L10:
            r2 = move-exception
            th5.m r3 = th5.m.f364638d
            kotlinx.coroutines.t0.a(r3, r2)
        L16:
            int r1 = r1 + 1
            r2 = 16
            if (r1 < r2) goto L2
            kotlinx.coroutines.o0 r2 = r4.f293151e
            boolean r2 = r2.v(r4)
            if (r2 == 0) goto L2
            kotlinx.coroutines.o0 r0 = r4.f293151e
            r0.t(r4, r4)
            return
        L2a:
            java.lang.Object r1 = r4.f293155i
            monitor-enter(r1)
            int r2 = r4.runningWorkers     // Catch: java.lang.Throwable -> L45
            int r2 = r2 + (-1)
            r4.runningWorkers = r2     // Catch: java.lang.Throwable -> L45
            kotlinx.coroutines.internal.v r2 = r4.f293154h     // Catch: java.lang.Throwable -> L45
            int r2 = r2.c()     // Catch: java.lang.Throwable -> L45
            if (r2 != 0) goto L3d
            monitor-exit(r1)
            return
        L3d:
            int r2 = r4.runningWorkers     // Catch: java.lang.Throwable -> L45
            int r2 = r2 + 1
            r4.runningWorkers = r2     // Catch: java.lang.Throwable -> L45
            monitor-exit(r1)
            goto L1
        L45:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.internal.k.run():void");
    }

    @Override // kotlinx.coroutines.o0
    public void t(th5.l lVar, Runnable runnable) {
        this.f293154h.a(runnable);
        boolean z16 = true;
        if (this.runningWorkers >= this.f293152f) {
            return;
        }
        synchronized (this.f293155i) {
            if (this.runningWorkers >= this.f293152f) {
                z16 = false;
            } else {
                this.runningWorkers++;
            }
        }
        if (z16) {
            this.f293151e.t(this, this);
        }
    }

    @Override // kotlinx.coroutines.o0
    public void u(th5.l lVar, Runnable runnable) {
        this.f293154h.a(runnable);
        boolean z16 = true;
        if (this.runningWorkers >= this.f293152f) {
            return;
        }
        synchronized (this.f293155i) {
            if (this.runningWorkers >= this.f293152f) {
                z16 = false;
            } else {
                this.runningWorkers++;
            }
        }
        if (z16) {
            this.f293151e.u(this, this);
        }
    }

    @Override // kotlinx.coroutines.o0
    public kotlinx.coroutines.o0 y(int i16) {
        l.a(i16);
        return i16 >= this.f293152f ? this : super.y(i16);
    }
}
