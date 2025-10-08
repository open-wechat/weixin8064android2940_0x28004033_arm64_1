package kotlinx.coroutines;

import com.tencent.wcdb.core.Database;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* loaded from: classes12.dex */
public abstract class a2 extends b2 implements h1 {

    /* renamed from: i */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f292788i = AtomicReferenceFieldUpdater.newUpdater(a2.class, Object.class, "_queue");

    /* renamed from: m */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f292789m = AtomicReferenceFieldUpdater.newUpdater(a2.class, Object.class, "_delayed");
    private volatile /* synthetic */ Object _queue = null;
    private volatile /* synthetic */ Object _delayed = null;
    private volatile /* synthetic */ int _isCompleted = 0;

    /* JADX WARN: Type inference failed for: r0v1, types: [boolean, int] */
    public static final boolean J(a2 a2Var) {
        return a2Var._isCompleted;
    }

    /* JADX WARN: Removed duplicated region for block: B:210:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x00d5  */
    @Override // kotlinx.coroutines.v1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long D() {
        /*
            Method dump skipped, instructions count: 245
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.a2.D():long");
    }

    public void K(Runnable runnable) {
        if (!M(runnable)) {
            c1.f292807n.K(runnable);
            return;
        }
        Thread threadF = F();
        if (Thread.currentThread() != threadF) {
            LockSupport.unpark(threadF);
        }
    }

    public final boolean M(Runnable runnable) {
        while (true) {
            Object obj = this._queue;
            boolean z16 = false;
            if (this._isCompleted != 0) {
                return false;
            }
            if (obj == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f292788i;
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, null, runnable)) {
                        z16 = true;
                        break;
                    }
                    if (atomicReferenceFieldUpdater.get(this) != null) {
                        break;
                    }
                }
                if (z16) {
                    return true;
                }
            } else if (obj instanceof kotlinx.coroutines.internal.y) {
                kotlinx.coroutines.internal.y yVar = (kotlinx.coroutines.internal.y) obj;
                int iA = yVar.a(runnable);
                if (iA == 0) {
                    return true;
                }
                if (iA == 1) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f292788i;
                    kotlinx.coroutines.internal.y yVarE = yVar.e();
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, obj, yVarE) && atomicReferenceFieldUpdater2.get(this) == obj) {
                    }
                } else if (iA == 2) {
                    return false;
                }
            } else {
                if (obj == c2.f292810b) {
                    return false;
                }
                kotlinx.coroutines.internal.y yVar2 = new kotlinx.coroutines.internal.y(8, true);
                yVar2.a((Runnable) obj);
                yVar2.a(runnable);
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = f292788i;
                while (true) {
                    if (atomicReferenceFieldUpdater3.compareAndSet(this, obj, yVar2)) {
                        z16 = true;
                        break;
                    }
                    if (atomicReferenceFieldUpdater3.get(this) != obj) {
                        break;
                    }
                }
                if (z16) {
                    return true;
                }
            }
        }
    }

    public boolean N() {
        kotlinx.coroutines.internal.a aVar = this.f293336g;
        if (!(aVar == null || aVar.f293130b == aVar.f293131c)) {
            return false;
        }
        z1 z1Var = (z1) this._delayed;
        if (z1Var != null && !z1Var.b()) {
            return false;
        }
        Object obj = this._queue;
        if (obj != null) {
            if (obj instanceof kotlinx.coroutines.internal.y) {
                return ((kotlinx.coroutines.internal.y) obj).d();
            }
            if (obj != c2.f292810b) {
                return false;
            }
        }
        return true;
    }

    public final void P() {
        this._queue = null;
        this._delayed = null;
    }

    public final void Q(long j16, y1 y1Var) {
        int i16;
        Thread threadF;
        if (this._isCompleted != 0) {
            i16 = 1;
        } else {
            z1 z1Var = (z1) this._delayed;
            if (z1Var == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f292789m;
                z1 z1Var2 = new z1(j16);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, z1Var2) && atomicReferenceFieldUpdater.get(this) == null) {
                }
                Object obj = this._delayed;
                kotlin.jvm.internal.o.d(obj);
                z1Var = (z1) obj;
            }
            i16 = y1Var.i(j16, z1Var, this);
        }
        if (i16 != 0) {
            if (i16 == 1) {
                I(j16, y1Var);
                return;
            } else {
                if (i16 != 2) {
                    throw new IllegalStateException("unexpected result".toString());
                }
                return;
            }
        }
        z1 z1Var3 = (z1) this._delayed;
        if (z1Var3 != null) {
            synchronized (z1Var3) {
                kotlinx.coroutines.internal.t0[] t0VarArr = z1Var3.f293173a;
                t0Var = t0VarArr != null ? t0VarArr[0] : null;
            }
            t0Var = (y1) t0Var;
        }
        if (!(t0Var == y1Var) || Thread.currentThread() == (threadF = F())) {
            return;
        }
        LockSupport.unpark(threadF);
    }

    @Override // kotlinx.coroutines.h1
    public r1 k(long j16, Runnable runnable, th5.l lVar) {
        return d1.f292821a.k(j16, runnable, lVar);
    }

    @Override // kotlinx.coroutines.h1
    public void n(long j16, q qVar) {
        long j17 = j16 > 0 ? j16 >= 9223372036854L ? Database.DictDefaultMatchValue : 1000000 * j16 : 0L;
        if (j17 < 4611686018427387903L) {
            long jNanoTime = System.nanoTime();
            w1 w1Var = new w1(this, j17 + jNanoTime, qVar);
            Q(jNanoTime, w1Var);
            ((r) qVar).l(new s1(w1Var));
        }
    }

    @Override // kotlinx.coroutines.v1
    public void shutdown() {
        y1 y1Var;
        t3 t3Var = t3.f293325a;
        t3.f293326b.set(null);
        this._isCompleted = 1;
        while (true) {
            Object obj = this._queue;
            kotlinx.coroutines.internal.l0 l0Var = c2.f292810b;
            boolean z16 = false;
            if (obj == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f292788i;
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, null, l0Var)) {
                        z16 = true;
                        break;
                    } else if (atomicReferenceFieldUpdater.get(this) != null) {
                        break;
                    }
                }
                if (z16) {
                    break;
                }
            } else {
                if (obj instanceof kotlinx.coroutines.internal.y) {
                    ((kotlinx.coroutines.internal.y) obj).b();
                    break;
                }
                if (obj == l0Var) {
                    break;
                }
                kotlinx.coroutines.internal.y yVar = new kotlinx.coroutines.internal.y(8, true);
                yVar.a((Runnable) obj);
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f292788i;
                while (true) {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, obj, yVar)) {
                        z16 = true;
                        break;
                    } else if (atomicReferenceFieldUpdater2.get(this) != obj) {
                        break;
                    }
                }
                if (z16) {
                    break;
                }
            }
        }
        while (D() <= 0) {
        }
        long jNanoTime = System.nanoTime();
        while (true) {
            z1 z1Var = (z1) this._delayed;
            if (z1Var == null || (y1Var = (y1) z1Var.d()) == null) {
                return;
            } else {
                I(jNanoTime, y1Var);
            }
        }
    }

    @Override // kotlinx.coroutines.o0
    public final void t(th5.l lVar, Runnable runnable) {
        K(runnable);
    }
}
