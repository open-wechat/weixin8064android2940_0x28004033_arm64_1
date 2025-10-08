package vn5;

import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final ThreadFactory f385104a;

    /* renamed from: b, reason: collision with root package name */
    public final long f385105b;

    /* renamed from: c, reason: collision with root package name */
    public final ConcurrentLinkedQueue f385106c;

    /* renamed from: d, reason: collision with root package name */
    public final co5.c f385107d;

    /* renamed from: e, reason: collision with root package name */
    public final ScheduledExecutorService f385108e;

    /* renamed from: f, reason: collision with root package name */
    public final Future f385109f;

    public c(ThreadFactory threadFactory, long j16, TimeUnit timeUnit) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool;
        ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay;
        this.f385104a = threadFactory;
        long nanos = timeUnit != null ? timeUnit.toNanos(j16) : 0L;
        this.f385105b = nanos;
        this.f385106c = new ConcurrentLinkedQueue();
        this.f385107d = new co5.c();
        if (timeUnit != null) {
            scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, new a(this, threadFactory));
            y.i(scheduledExecutorServiceNewScheduledThreadPool);
            scheduledFutureScheduleWithFixedDelay = scheduledExecutorServiceNewScheduledThreadPool.scheduleWithFixedDelay(new b(this), nanos, nanos, TimeUnit.NANOSECONDS);
        } else {
            scheduledExecutorServiceNewScheduledThreadPool = null;
            scheduledFutureScheduleWithFixedDelay = null;
        }
        this.f385108e = scheduledExecutorServiceNewScheduledThreadPool;
        this.f385109f = scheduledFutureScheduleWithFixedDelay;
    }

    public void a() {
        co5.c cVar = this.f385107d;
        try {
            Future future = this.f385109f;
            if (future != null) {
                future.cancel(true);
            }
            ScheduledExecutorService scheduledExecutorService = this.f385108e;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdownNow();
            }
        } finally {
            cVar.c();
        }
    }
}
