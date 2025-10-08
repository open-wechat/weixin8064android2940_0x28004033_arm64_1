package rx.schedulers;

import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import rn5.q;
import tn5.e;
import vn5.d0;
import vn5.g;
import vn5.m;
import vn5.q0;
import vn5.v;
import vn5.w;
import wn5.l;
import wn5.n;
import zn5.r;

/* loaded from: classes14.dex */
public final class Schedulers {

    /* renamed from: d, reason: collision with root package name */
    public static final AtomicReference f350575d = new AtomicReference();

    /* renamed from: a, reason: collision with root package name */
    public final q f350576a;

    /* renamed from: b, reason: collision with root package name */
    public final q f350577b;

    /* renamed from: c, reason: collision with root package name */
    public final q f350578c;

    public Schedulers() {
        r.f446407e.e().getClass();
        this.f350576a = new m(new n("RxComputationScheduler-"));
        this.f350577b = new g(new n("RxIoScheduler-"));
        this.f350578c = new w(new n("RxNewThreadScheduler-"));
    }

    public static Schedulers a() {
        boolean z16;
        while (true) {
            AtomicReference atomicReference = f350575d;
            Schedulers schedulers = (Schedulers) atomicReference.get();
            if (schedulers != null) {
                return schedulers;
            }
            Schedulers schedulers2 = new Schedulers();
            while (true) {
                if (atomicReference.compareAndSet(null, schedulers2)) {
                    z16 = true;
                    break;
                }
                if (atomicReference.get() != null) {
                    z16 = false;
                    break;
                }
            }
            if (z16) {
                return schedulers2;
            }
            schedulers2.b();
        }
    }

    public static q computation() {
        return a().f350576a;
    }

    public static q from(Executor executor) {
        return new vn5.q(executor);
    }

    public static q immediate() {
        return v.f385189e;
    }

    public static q io() {
        q qVar = a().f350577b;
        e eVar = zn5.m.f446400f;
        return eVar != null ? (q) eVar.call(qVar) : qVar;
    }

    public static q newThread() {
        return a().f350578c;
    }

    public static void reset() {
        Schedulers schedulers = (Schedulers) f350575d.getAndSet(null);
        if (schedulers != null) {
            schedulers.b();
        }
    }

    public static void shutdown() {
        Schedulers schedulersA = a();
        schedulersA.b();
        synchronized (schedulersA) {
            vn5.r.f385182g.shutdown();
            l.f394047f.shutdown();
            l.f394048g.shutdown();
        }
    }

    public static void start() {
        Schedulers schedulersA = a();
        synchronized (schedulersA) {
            Object obj = schedulersA.f350576a;
            if (obj instanceof d0) {
                ((d0) obj).start();
            }
            Object obj2 = schedulersA.f350577b;
            if (obj2 instanceof d0) {
                ((d0) obj2).start();
            }
            Object obj3 = schedulersA.f350578c;
            if (obj3 instanceof d0) {
                ((d0) obj3).start();
            }
        }
        synchronized (schedulersA) {
            vn5.r.f385182g.start();
            l.f394047f.start();
            l.f394048g.start();
        }
    }

    public static TestScheduler test() {
        return new TestScheduler();
    }

    public static q trampoline() {
        return q0.f385179e;
    }

    public synchronized void b() {
        Object obj = this.f350576a;
        if (obj instanceof d0) {
            ((d0) obj).shutdown();
        }
        Object obj2 = this.f350577b;
        if (obj2 instanceof d0) {
            ((d0) obj2).shutdown();
        }
        Object obj3 = this.f350578c;
        if (obj3 instanceof d0) {
            ((d0) obj3).shutdown();
        }
    }
}
