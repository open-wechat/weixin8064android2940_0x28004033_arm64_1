package kotlinx.coroutines;

import java.lang.reflect.Method;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes12.dex */
public final class f2 extends e2 implements h1 {

    /* renamed from: e */
    public final Executor f292835e;

    public f2(Executor executor) {
        Method method;
        this.f292835e = executor;
        Method method2 = kotlinx.coroutines.internal.e.f293140a;
        try {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = executor instanceof ScheduledThreadPoolExecutor ? (ScheduledThreadPoolExecutor) executor : null;
            if (scheduledThreadPoolExecutor != null && (method = kotlinx.coroutines.internal.e.f293140a) != null) {
                method.invoke(scheduledThreadPoolExecutor, Boolean.TRUE);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Executor executor = this.f292835e;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof f2) && ((f2) obj).f292835e == this.f292835e;
    }

    public int hashCode() {
        return System.identityHashCode(this.f292835e);
    }

    @Override // kotlinx.coroutines.h1
    public r1 k(long j16, Runnable runnable, th5.l lVar) {
        Executor executor = this.f292835e;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(runnable, j16, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e16) {
                u2.b(lVar, d2.a("The task was rejected", e16));
            }
        }
        return scheduledFutureSchedule != null ? new q1(scheduledFutureSchedule) : c1.f292807n.k(j16, runnable, lVar);
    }

    @Override // kotlinx.coroutines.h1
    public void n(long j16, q qVar) {
        Executor executor = this.f292835e;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            n3 n3Var = new n3(this, qVar);
            th5.l lVar = ((r) qVar).f293222e;
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(n3Var, j16, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e16) {
                u2.b(lVar, d2.a("The task was rejected", e16));
            }
        }
        if (scheduledFutureSchedule != null) {
            ((r) qVar).l(new m(scheduledFutureSchedule));
        } else {
            c1.f292807n.n(j16, qVar);
        }
    }

    @Override // kotlinx.coroutines.o0
    public void t(th5.l lVar, Runnable runnable) {
        try {
            this.f292835e.execute(runnable);
        } catch (RejectedExecutionException e16) {
            u2.b(lVar, d2.a("The task was rejected", e16));
            p1.f293216c.t(lVar, runnable);
        }
    }

    @Override // kotlinx.coroutines.o0
    public String toString() {
        return this.f292835e.toString();
    }

    @Override // kotlinx.coroutines.e2
    public Executor z() {
        return this.f292835e;
    }
}
