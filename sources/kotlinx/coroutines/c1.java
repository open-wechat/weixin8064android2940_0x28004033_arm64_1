package kotlinx.coroutines;

import com.tencent.wcdb.core.Database;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* loaded from: classes12.dex */
public final class c1 extends a2 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* renamed from: n */
    public static final c1 f292807n;

    /* renamed from: o */
    public static final long f292808o;

    static {
        Long l16;
        c1 c1Var = new c1();
        f292807n = c1Var;
        c1Var.B(false);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l16 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l16 = 1000L;
        }
        f292808o = timeUnit.toNanos(l16.longValue());
    }

    @Override // kotlinx.coroutines.b2
    public Thread F() {
        Thread thread = _thread;
        if (thread == null) {
            synchronized (this) {
                thread = _thread;
                if (thread == null) {
                    thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                    _thread = thread;
                    thread.setDaemon(true);
                    thread.start();
                }
            }
        }
        return thread;
    }

    @Override // kotlinx.coroutines.b2
    public void I(long j16, y1 y1Var) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // kotlinx.coroutines.a2
    public void K(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.K(runnable);
    }

    public final synchronized void S() {
        int i16 = debugStatus;
        if (i16 == 2 || i16 == 3) {
            debugStatus = 3;
            P();
            notifyAll();
        }
    }

    @Override // kotlinx.coroutines.a2, kotlinx.coroutines.h1
    public r1 k(long j16, Runnable runnable, th5.l lVar) {
        long j17 = j16 > 0 ? j16 >= 9223372036854L ? Database.DictDefaultMatchValue : 1000000 * j16 : 0L;
        if (j17 >= 4611686018427387903L) {
            return h3.f293123d;
        }
        long jNanoTime = System.nanoTime();
        x1 x1Var = new x1(j17 + jNanoTime, runnable);
        Q(jNanoTime, x1Var);
        return x1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16;
        t3.f293326b.set(this);
        try {
            synchronized (this) {
                int i16 = debugStatus;
                if (i16 == 2 || i16 == 3) {
                    z16 = false;
                } else {
                    debugStatus = 1;
                    notifyAll();
                    z16 = true;
                }
            }
            if (!z16) {
                _thread = null;
                S();
                if (N()) {
                    return;
                }
                F();
                return;
            }
            long j16 = Long.MAX_VALUE;
            while (true) {
                Thread.interrupted();
                long jD = D();
                if (jD == Database.DictDefaultMatchValue) {
                    long jNanoTime = System.nanoTime();
                    if (j16 == Database.DictDefaultMatchValue) {
                        j16 = f292808o + jNanoTime;
                    }
                    long j17 = j16 - jNanoTime;
                    if (j17 <= 0) {
                        _thread = null;
                        S();
                        if (N()) {
                            return;
                        }
                        F();
                        return;
                    }
                    if (jD > j17) {
                        jD = j17;
                    }
                } else {
                    j16 = Long.MAX_VALUE;
                }
                if (jD > 0) {
                    int i17 = debugStatus;
                    if (i17 == 2 || i17 == 3) {
                        _thread = null;
                        S();
                        if (N()) {
                            return;
                        }
                        F();
                        return;
                    }
                    LockSupport.parkNanos(this, jD);
                }
            }
        } catch (Throwable th6) {
            _thread = null;
            S();
            if (!N()) {
                F();
            }
            throw th6;
        }
    }

    @Override // kotlinx.coroutines.a2, kotlinx.coroutines.v1
    public void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }
}
