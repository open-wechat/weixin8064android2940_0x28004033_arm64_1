package wn5;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import rx.internal.util.unsafe.MpmcArrayQueue;
import rx.internal.util.unsafe.UnsafeAccess;
import vn5.d0;
import vn5.r;

/* loaded from: classes14.dex */
public abstract class g implements d0 {

    /* renamed from: d, reason: collision with root package name */
    public Queue f394038d;

    /* renamed from: e, reason: collision with root package name */
    public final int f394039e = 0;

    /* renamed from: f, reason: collision with root package name */
    public final int f394040f = 0;

    /* renamed from: g, reason: collision with root package name */
    public final long f394041g = 67;

    /* renamed from: h, reason: collision with root package name */
    public final AtomicReference f394042h = new AtomicReference();

    public g() {
        if (UnsafeAccess.isUnsafeAvailable()) {
            this.f394038d = new MpmcArrayQueue(Math.max(0, 1024));
        } else {
            this.f394038d = new ConcurrentLinkedQueue();
        }
        start();
    }

    public abstract Object a();

    @Override // vn5.d0
    public void shutdown() {
        Future future = (Future) this.f394042h.getAndSet(null);
        if (future != null) {
            future.cancel(false);
        }
    }

    @Override // vn5.d0
    public void start() {
        boolean z16;
        while (true) {
            AtomicReference atomicReference = this.f394042h;
            if (atomicReference.get() != null) {
                return;
            }
            ScheduledExecutorService scheduledExecutorServiceA = r.a();
            try {
                f fVar = new f(this);
                long j16 = this.f394041g;
                ScheduledFuture<?> scheduledFutureScheduleAtFixedRate = scheduledExecutorServiceA.scheduleAtFixedRate(fVar, j16, j16, TimeUnit.SECONDS);
                while (true) {
                    if (atomicReference.compareAndSet(null, scheduledFutureScheduleAtFixedRate)) {
                        z16 = true;
                        break;
                    } else if (atomicReference.get() != null) {
                        z16 = false;
                        break;
                    }
                }
                if (z16) {
                    return;
                } else {
                    scheduledFutureScheduleAtFixedRate.cancel(false);
                }
            } catch (RejectedExecutionException e16) {
                zn5.m.a(e16);
                return;
            }
        }
    }
}
