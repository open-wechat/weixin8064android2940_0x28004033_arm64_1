package kotlinx.coroutines.scheduling;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlinx.coroutines.b1;
import kotlinx.coroutines.internal.g0;
import kotlinx.coroutines.internal.l0;

/* loaded from: classes12.dex */
public final class c implements Executor, Closeable {
    private volatile /* synthetic */ int _isTerminated;
    volatile /* synthetic */ long controlState;

    /* renamed from: d */
    public final int f293246d;

    /* renamed from: e */
    public final int f293247e;

    /* renamed from: f */
    public final long f293248f;

    /* renamed from: g */
    public final String f293249g;

    /* renamed from: h */
    public final f f293250h;

    /* renamed from: i */
    public final f f293251i;

    /* renamed from: m */
    public final g0 f293252m;
    private volatile /* synthetic */ long parkedWorkersStack;

    /* renamed from: q */
    public static final l0 f293245q = new l0("NOT_IN_STACK");

    /* renamed from: n */
    public static final /* synthetic */ AtomicLongFieldUpdater f293242n = AtomicLongFieldUpdater.newUpdater(c.class, "parkedWorkersStack");

    /* renamed from: o */
    public static final /* synthetic */ AtomicLongFieldUpdater f293243o = AtomicLongFieldUpdater.newUpdater(c.class, "controlState");

    /* renamed from: p */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f293244p = AtomicIntegerFieldUpdater.newUpdater(c.class, "_isTerminated");

    public c(int i16, int i17, long j16, String str) {
        this.f293246d = i16;
        this.f293247e = i17;
        this.f293248f = j16;
        this.f293249g = str;
        if (!(i16 >= 1)) {
            throw new IllegalArgumentException(("Core pool size " + i16 + " should be at least 1").toString());
        }
        if (!(i17 >= i16)) {
            throw new IllegalArgumentException(("Max pool size " + i17 + " should be greater than or equals to core pool size " + i16).toString());
        }
        if (!(i17 <= 2097150)) {
            throw new IllegalArgumentException(("Max pool size " + i17 + " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (!(j16 > 0)) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j16 + " must be positive").toString());
        }
        this.f293250h = new f();
        this.f293251i = new f();
        this.parkedWorkersStack = 0L;
        this.f293252m = new g0(i16 + 1);
        this.controlState = i16 << 42;
        this._isTerminated = 0;
    }

    public final int a() {
        synchronized (this.f293252m) {
            if (this._isTerminated != 0) {
                return -1;
            }
            long j16 = this.controlState;
            int i16 = (int) (j16 & 2097151);
            int i17 = i16 - ((int) ((j16 & 4398044413952L) >> 21));
            if (i17 < 0) {
                i17 = 0;
            }
            if (i17 >= this.f293246d) {
                return 0;
            }
            if (i16 >= this.f293247e) {
                return 0;
            }
            int i18 = ((int) (this.controlState & 2097151)) + 1;
            if (!(i18 > 0 && this.f293252m.b(i18) == null)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            a aVar = new a(this, i18);
            this.f293252m.c(i18, aVar);
            if (!(i18 == ((int) (2097151 & f293243o.incrementAndGet(this))))) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            aVar.start();
            return i17 + 1;
        }
    }

    public final void b(Runnable runnable, k kVar, boolean z16) {
        j mVar;
        j jVarA;
        b bVar;
        ((g) n.f293264e).getClass();
        long jNanoTime = System.nanoTime();
        if (runnable instanceof j) {
            mVar = (j) runnable;
            mVar.submissionTime = jNanoTime;
            mVar.taskContext = kVar;
        } else {
            mVar = new m(runnable, jNanoTime, kVar);
        }
        Thread threadCurrentThread = Thread.currentThread();
        a aVar = null;
        a aVar2 = threadCurrentThread instanceof a ? (a) threadCurrentThread : null;
        if (aVar2 != null && kotlin.jvm.internal.o.b(aVar2.f293235m, this)) {
            aVar = aVar2;
        }
        if (aVar == null || (bVar = aVar.f293230e) == b.TERMINATED || (((l) mVar.taskContext).f293258a == 0 && bVar == b.BLOCKING)) {
            jVarA = mVar;
        } else {
            aVar.f293234i = true;
            jVarA = aVar.f293229d.a(mVar, z16);
        }
        if (jVarA != null) {
            if (!(((l) jVarA.taskContext).f293258a == 1 ? this.f293251i.a(jVarA) : this.f293250h.a(jVarA))) {
                throw new RejectedExecutionException(this.f293249g + " was terminated");
            }
        }
        boolean z17 = z16 && aVar != null;
        if (((l) mVar.taskContext).f293258a == 0) {
            if (z17 || n() || k(this.controlState)) {
                return;
            }
            n();
            return;
        }
        long jAddAndGet = f293243o.addAndGet(this, 2097152L);
        if (z17 || n() || k(jAddAndGet)) {
            return;
        }
        n();
    }

    public final boolean c(a aVar) {
        long j16;
        int iC;
        if (aVar.d() != f293245q) {
            return false;
        }
        do {
            j16 = this.parkedWorkersStack;
            iC = aVar.c();
            aVar.h(this.f293252m.b((int) (2097151 & j16)));
        } while (!f293242n.compareAndSet(this, j16, ((2097152 + j16) & (-2097152)) | iC));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0088  */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void close() throws java.lang.InterruptedException {
        /*
            r9 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = kotlinx.coroutines.scheduling.c.f293244p
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r9, r1, r2)
            if (r0 != 0) goto Lc
            goto La9
        Lc:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            boolean r3 = r0 instanceof kotlinx.coroutines.scheduling.a
            r4 = 0
            if (r3 == 0) goto L18
            kotlinx.coroutines.scheduling.a r0 = (kotlinx.coroutines.scheduling.a) r0
            goto L19
        L18:
            r0 = r4
        L19:
            if (r0 == 0) goto L24
            kotlinx.coroutines.scheduling.c r3 = r0.f293235m
            boolean r3 = kotlin.jvm.internal.o.b(r3, r9)
            if (r3 == 0) goto L24
            goto L25
        L24:
            r0 = r4
        L25:
            kotlinx.coroutines.internal.g0 r3 = r9.f293252m
            monitor-enter(r3)
            long r5 = r9.controlState     // Catch: java.lang.Throwable -> Lbb
            r7 = 2097151(0x1fffff, double:1.0361303E-317)
            long r5 = r5 & r7
            int r5 = (int) r5
            monitor-exit(r3)
            if (r2 > r5) goto L76
            r3 = r2
        L33:
            kotlinx.coroutines.internal.g0 r6 = r9.f293252m
            java.lang.Object r6 = r6.b(r3)
            kotlin.jvm.internal.o.d(r6)
            kotlinx.coroutines.scheduling.a r6 = (kotlinx.coroutines.scheduling.a) r6
            if (r6 == r0) goto L71
        L40:
            boolean r7 = r6.isAlive()
            if (r7 == 0) goto L4f
            java.util.concurrent.locks.LockSupport.unpark(r6)
            r7 = 10000(0x2710, double:4.9407E-320)
            r6.join(r7)
            goto L40
        L4f:
            kotlinx.coroutines.scheduling.p r6 = r6.f293229d
            kotlinx.coroutines.scheduling.f r7 = r9.f293251i
            r6.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r8 = kotlinx.coroutines.scheduling.p.f293268b
            java.lang.Object r8 = r8.getAndSet(r6, r4)
            kotlinx.coroutines.scheduling.j r8 = (kotlinx.coroutines.scheduling.j) r8
            if (r8 == 0) goto L63
            r7.a(r8)
        L63:
            kotlinx.coroutines.scheduling.j r8 = r6.d()
            if (r8 != 0) goto L6b
            r8 = r1
            goto L6f
        L6b:
            r7.a(r8)
            r8 = r2
        L6f:
            if (r8 != 0) goto L63
        L71:
            if (r3 == r5) goto L76
            int r3 = r3 + 1
            goto L33
        L76:
            kotlinx.coroutines.scheduling.f r1 = r9.f293251i
            r1.b()
            kotlinx.coroutines.scheduling.f r1 = r9.f293250h
            r1.b()
        L80:
            if (r0 == 0) goto L88
            kotlinx.coroutines.scheduling.j r1 = r0.b(r2)
            if (r1 != 0) goto Laa
        L88:
            kotlinx.coroutines.scheduling.f r1 = r9.f293250h
            java.lang.Object r1 = r1.d()
            kotlinx.coroutines.scheduling.j r1 = (kotlinx.coroutines.scheduling.j) r1
            if (r1 != 0) goto Laa
            kotlinx.coroutines.scheduling.f r1 = r9.f293251i
            java.lang.Object r1 = r1.d()
            kotlinx.coroutines.scheduling.j r1 = (kotlinx.coroutines.scheduling.j) r1
            if (r1 != 0) goto Laa
            if (r0 == 0) goto La3
            kotlinx.coroutines.scheduling.b r1 = kotlinx.coroutines.scheduling.b.TERMINATED
            r0.i(r1)
        La3:
            r0 = 0
            r9.parkedWorkersStack = r0
            r9.controlState = r0
        La9:
            return
        Laa:
            r1.run()     // Catch: java.lang.Throwable -> Lae
            goto L80
        Lae:
            r1 = move-exception
            java.lang.Thread r3 = java.lang.Thread.currentThread()
            java.lang.Thread$UncaughtExceptionHandler r4 = r3.getUncaughtExceptionHandler()
            r4.uncaughtException(r3, r1)
            goto L80
        Lbb:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.scheduling.c.close():void");
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        b(runnable, n.f293265f, false);
    }

    public final void f(a aVar, int i16, int i17) {
        while (true) {
            long j16 = this.parkedWorkersStack;
            int i18 = (int) (2097151 & j16);
            long j17 = (2097152 + j16) & (-2097152);
            if (i18 == i16) {
                if (i17 == 0) {
                    Object objD = aVar.d();
                    while (true) {
                        if (objD == f293245q) {
                            i18 = -1;
                            break;
                        }
                        if (objD == null) {
                            i18 = 0;
                            break;
                        }
                        a aVar2 = (a) objD;
                        int iC = aVar2.c();
                        if (iC != 0) {
                            i18 = iC;
                            break;
                        }
                        objD = aVar2.d();
                    }
                } else {
                    i18 = i17;
                }
            }
            if (i18 >= 0 && f293242n.compareAndSet(this, j16, j17 | i18)) {
                return;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public final boolean isTerminated() {
        return this._isTerminated;
    }

    public final boolean k(long j16) {
        int i16 = ((int) (2097151 & j16)) - ((int) ((j16 & 4398044413952L) >> 21));
        if (i16 < 0) {
            i16 = 0;
        }
        int i17 = this.f293246d;
        if (i16 < i17) {
            int iA = a();
            if (iA == 1 && i17 > 1) {
                a();
            }
            if (iA > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean n() {
        l0 l0Var;
        int iC;
        while (true) {
            long j16 = this.parkedWorkersStack;
            a aVar = (a) this.f293252m.b((int) (2097151 & j16));
            if (aVar == null) {
                aVar = null;
            } else {
                long j17 = (2097152 + j16) & (-2097152);
                Object objD = aVar.d();
                while (true) {
                    l0Var = f293245q;
                    if (objD == l0Var) {
                        iC = -1;
                        break;
                    }
                    if (objD == null) {
                        iC = 0;
                        break;
                    }
                    a aVar2 = (a) objD;
                    iC = aVar2.c();
                    if (iC != 0) {
                        break;
                    }
                    objD = aVar2.d();
                }
                if (iC >= 0 && f293242n.compareAndSet(this, j16, iC | j17)) {
                    aVar.h(l0Var);
                }
            }
            if (aVar == null) {
                return false;
            }
            if (a.f293228n.compareAndSet(aVar, -1, 0)) {
                LockSupport.unpark(aVar);
                return true;
            }
        }
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        int iA = this.f293252m.a();
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        int i26 = 0;
        for (int i27 = 1; i27 < iA; i27++) {
            a aVar = (a) this.f293252m.b(i27);
            if (aVar != null) {
                int iC = aVar.f293229d.c();
                int iOrdinal = aVar.f293230e.ordinal();
                if (iOrdinal == 0) {
                    i16++;
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(iC);
                    sb6.append('c');
                    arrayList.add(sb6.toString());
                } else if (iOrdinal == 1) {
                    i17++;
                    StringBuilder sb7 = new StringBuilder();
                    sb7.append(iC);
                    sb7.append('b');
                    arrayList.add(sb7.toString());
                } else if (iOrdinal == 2) {
                    i18++;
                } else if (iOrdinal == 3) {
                    i19++;
                    if (iC > 0) {
                        StringBuilder sb8 = new StringBuilder();
                        sb8.append(iC);
                        sb8.append('d');
                        arrayList.add(sb8.toString());
                    }
                } else if (iOrdinal == 4) {
                    i26++;
                }
            }
        }
        long j16 = this.controlState;
        return this.f293249g + '@' + b1.a(this) + "[Pool Size {core = " + this.f293246d + ", max = " + this.f293247e + "}, Worker States {CPU = " + i16 + ", blocking = " + i17 + ", parked = " + i18 + ", dormant = " + i19 + ", terminated = " + i26 + "}, running workers queues = " + arrayList + ", global CPU queue size = " + this.f293250h.c() + ", global blocking queue size = " + this.f293251i.c() + ", Control State {created workers= " + ((int) (2097151 & j16)) + ", blocking tasks = " + ((int) ((4398044413952L & j16) >> 21)) + ", CPUs acquired = " + (this.f293246d - ((int) ((9223367638808264704L & j16) >> 42))) + "}]";
    }
}
