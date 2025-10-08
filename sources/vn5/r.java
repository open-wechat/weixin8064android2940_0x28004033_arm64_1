package vn5;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes11.dex */
public final class r implements d0 {

    /* renamed from: e */
    public static final ScheduledExecutorService[] f385180e = new ScheduledExecutorService[0];

    /* renamed from: f */
    public static final ScheduledExecutorService f385181f;

    /* renamed from: g */
    public static final r f385182g;

    /* renamed from: h */
    public static int f385183h;

    /* renamed from: d */
    public final AtomicReference f385184d = new AtomicReference(f385180e);

    static {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(0);
        f385181f = scheduledExecutorServiceNewScheduledThreadPool;
        scheduledExecutorServiceNewScheduledThreadPool.shutdown();
        f385182g = new r();
    }

    public r() {
        start();
    }

    public static ScheduledExecutorService a() {
        ScheduledExecutorService[] scheduledExecutorServiceArr = (ScheduledExecutorService[]) f385182g.f385184d.get();
        if (scheduledExecutorServiceArr == f385180e) {
            return f385181f;
        }
        int i16 = f385183h + 1;
        if (i16 >= scheduledExecutorServiceArr.length) {
            i16 = 0;
        }
        f385183h = i16;
        return scheduledExecutorServiceArr[i16];
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vn5.d0
    public void shutdown() {
        ScheduledExecutorService[] scheduledExecutorServiceArr;
        int i16;
        boolean z16;
        do {
            AtomicReference atomicReference = this.f385184d;
            scheduledExecutorServiceArr = (ScheduledExecutorService[]) atomicReference.get();
            ScheduledExecutorService[] scheduledExecutorServiceArr2 = f385180e;
            if (scheduledExecutorServiceArr == scheduledExecutorServiceArr2) {
                return;
            }
            while (true) {
                if (!atomicReference.compareAndSet(scheduledExecutorServiceArr, scheduledExecutorServiceArr2)) {
                    if (atomicReference.get() != scheduledExecutorServiceArr) {
                        z16 = false;
                        break;
                    }
                } else {
                    z16 = true;
                    break;
                }
            }
        } while (!z16);
        for (ScheduledExecutorService scheduledExecutorService : scheduledExecutorServiceArr) {
            y.f385193h.remove(scheduledExecutorService);
            scheduledExecutorService.shutdownNow();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vn5.d0
    public void start() {
        boolean z16;
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        if (iAvailableProcessors > 4) {
            iAvailableProcessors /= 2;
        }
        if (iAvailableProcessors > 8) {
            iAvailableProcessors = 8;
        }
        ScheduledExecutorService[] scheduledExecutorServiceArr = new ScheduledExecutorService[iAvailableProcessors];
        int i16 = 0;
        int i17 = 0;
        while (true) {
            z16 = true;
            if (i17 >= iAvailableProcessors) {
                break;
            }
            scheduledExecutorServiceArr[i17] = Executors.newScheduledThreadPool(1, s.f385185d);
            i17++;
        }
        while (true) {
            AtomicReference atomicReference = this.f385184d;
            ScheduledExecutorService[] scheduledExecutorServiceArr2 = f385180e;
            if (atomicReference.compareAndSet(scheduledExecutorServiceArr2, scheduledExecutorServiceArr)) {
                break;
            } else if (atomicReference.get() != scheduledExecutorServiceArr2) {
                z16 = false;
                break;
            }
        }
        if (!z16) {
            while (i16 < iAvailableProcessors) {
                scheduledExecutorServiceArr[i16].shutdownNow();
                i16++;
            }
        } else {
            while (i16 < iAvailableProcessors) {
                ScheduledExecutorService scheduledExecutorService = scheduledExecutorServiceArr[i16];
                if (!y.i(scheduledExecutorService) && (scheduledExecutorService instanceof ScheduledThreadPoolExecutor)) {
                    y.g((ScheduledThreadPoolExecutor) scheduledExecutorService);
                }
                i16++;
            }
        }
    }
}
