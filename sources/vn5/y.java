package vn5;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes14.dex */
public class y extends rn5.p {

    /* renamed from: f */
    public static final boolean f385191f;

    /* renamed from: m */
    public static volatile Object f385195m;

    /* renamed from: d */
    public final ScheduledExecutorService f385197d;

    /* renamed from: e */
    public volatile boolean f385198e;

    /* renamed from: n */
    public static final Object f385196n = new Object();

    /* renamed from: h */
    public static final ConcurrentHashMap f385193h = new ConcurrentHashMap();

    /* renamed from: i */
    public static final AtomicReference f385194i = new AtomicReference();

    /* renamed from: g */
    public static final int f385192g = Integer.getInteger("rx.scheduler.jdk6.purge-frequency-millis", 1000).intValue();

    static {
        boolean z16 = Boolean.getBoolean("rx.scheduler.jdk6.purge-force");
        int i16 = wn5.i.f394043a;
        f385191f = !z16 && (i16 == 0 || i16 >= 21);
    }

    public y(ThreadFactory threadFactory) {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, threadFactory);
        if (!i(scheduledExecutorServiceNewScheduledThreadPool) && (scheduledExecutorServiceNewScheduledThreadPool instanceof ScheduledThreadPoolExecutor)) {
            g((ScheduledThreadPoolExecutor) scheduledExecutorServiceNewScheduledThreadPool);
        }
        this.f385197d = scheduledExecutorServiceNewScheduledThreadPool;
    }

    public static Method f(ScheduledExecutorService scheduledExecutorService) throws SecurityException {
        for (Method method : scheduledExecutorService.getClass().getMethods()) {
            if (method.getName().equals("setRemoveOnCancelPolicy")) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length == 1 && parameterTypes[0] == Boolean.TYPE) {
                    return method;
                }
            }
        }
        return null;
    }

    public static void g(ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        while (true) {
            AtomicReference atomicReference = f385194i;
            if (((ScheduledExecutorService) atomicReference.get()) != null) {
                break;
            }
            boolean z16 = true;
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, new wn5.n("RxSchedulerPurge-"));
            while (true) {
                if (atomicReference.compareAndSet(null, scheduledExecutorServiceNewScheduledThreadPool)) {
                    break;
                } else if (atomicReference.get() != null) {
                    z16 = false;
                    break;
                }
            }
            if (z16) {
                x xVar = new x();
                int i16 = f385192g;
                scheduledExecutorServiceNewScheduledThreadPool.scheduleAtFixedRate(xVar, i16, i16, TimeUnit.MILLISECONDS);
                break;
            }
            scheduledExecutorServiceNewScheduledThreadPool.shutdownNow();
        }
        f385193h.putIfAbsent(scheduledThreadPoolExecutor, scheduledThreadPoolExecutor);
    }

    public static boolean i(ScheduledExecutorService scheduledExecutorService) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Method methodF;
        if (f385191f) {
            if (scheduledExecutorService instanceof ScheduledThreadPoolExecutor) {
                Object obj = f385195m;
                Object obj2 = f385196n;
                if (obj == obj2) {
                    return false;
                }
                if (obj == null) {
                    methodF = f(scheduledExecutorService);
                    if (methodF != null) {
                        obj2 = methodF;
                    }
                    f385195m = obj2;
                } else {
                    methodF = (Method) obj;
                }
            } else {
                methodF = f(scheduledExecutorService);
            }
            if (methodF != null) {
                try {
                    methodF.invoke(scheduledExecutorService, Boolean.TRUE);
                    return true;
                } catch (IllegalAccessException e16) {
                    zn5.m.a(e16);
                } catch (IllegalArgumentException e17) {
                    zn5.m.a(e17);
                } catch (InvocationTargetException e18) {
                    zn5.m.a(e18);
                }
            }
        }
        return false;
    }

    @Override // rn5.s
    public boolean b() {
        return this.f385198e;
    }

    @Override // rn5.s
    public void c() {
        this.f385198e = true;
        this.f385197d.shutdownNow();
        f385193h.remove(this.f385197d);
    }

    @Override // rn5.p
    public rn5.s d(tn5.a aVar) {
        return e(aVar, 0L, null);
    }

    @Override // rn5.p
    public rn5.s e(tn5.a aVar, long j16, TimeUnit timeUnit) {
        return this.f385198e ? co5.g.f25601a : h(aVar, j16, timeUnit);
    }

    public c0 h(tn5.a aVar, long j16, TimeUnit timeUnit) {
        c0 c0Var = new c0(zn5.m.c(aVar));
        ScheduledExecutorService scheduledExecutorService = this.f385197d;
        c0Var.f385110d.a(new z(c0Var, j16 <= 0 ? scheduledExecutorService.submit(c0Var) : scheduledExecutorService.schedule(c0Var, j16, timeUnit)));
        return c0Var;
    }
}
