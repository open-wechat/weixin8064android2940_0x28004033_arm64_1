package rd5;

import com.tencent.wcdb.core.Database;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlinx.coroutines.internal.DispatchedContinuation;

/* loaded from: classes11.dex */
public class f extends AbstractExecutorService {

    /* renamed from: s */
    public static final ConcurrentLinkedQueue f344495s = new ConcurrentLinkedQueue();

    /* renamed from: t */
    public static final Class f344496t;

    /* renamed from: u */
    public static final Field f344497u;

    /* renamed from: d */
    public final AtomicInteger f344498d;

    /* renamed from: e */
    public final BlockingQueue f344499e;

    /* renamed from: f */
    public final ReentrantLock f344500f;

    /* renamed from: g */
    public final HashSet f344501g;

    /* renamed from: h */
    public final LinkedList f344502h;

    /* renamed from: i */
    public final Condition f344503i;

    /* renamed from: m */
    public int f344504m;

    /* renamed from: n */
    public long f344505n;

    /* renamed from: o */
    public volatile p f344506o;

    /* renamed from: p */
    public volatile int f344507p;

    /* renamed from: q */
    public volatile int f344508q;

    /* renamed from: r */
    public volatile String f344509r;

    static {
        Class cls;
        Field field = null;
        try {
            try {
                cls = DispatchedContinuation.class;
                int i16 = DispatchedContinuation.f293128d;
            } catch (ClassNotFoundException unused) {
                cls = Class.forName("kotlinx.coroutines.DispatchedContinuation");
            }
        } catch (ClassNotFoundException unused2) {
            cls = null;
        }
        f344496t = cls;
        if (cls != null) {
            try {
                Field field2 = cls.getField("continuation");
                field2.setAccessible(true);
                field = field2;
            } catch (NoSuchFieldException unused3) {
            }
        }
        f344497u = field;
    }

    public f(String str, int i16, int i17, BlockingQueue blockingQueue, p pVar) {
        TimeUnit timeUnit = TimeUnit.DAYS;
        pVar = pVar == null ? new d() : pVar;
        ThreadFactory threadFactoryDefaultThreadFactory = Executors.defaultThreadFactory();
        this.f344498d = new AtomicInteger(-536870912);
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f344500f = reentrantLock;
        this.f344501g = new HashSet();
        this.f344502h = new LinkedList();
        this.f344503i = reentrantLock.newCondition();
        if (i16 < 0 || i17 <= 0 || i17 < i16) {
            throw new IllegalArgumentException();
        }
        if (blockingQueue == null || threadFactoryDefaultThreadFactory == null || pVar == null) {
            throw null;
        }
        this.f344507p = i16;
        this.f344508q = i17;
        this.f344499e = blockingQueue;
        timeUnit.toNanos(Database.DictDefaultMatchValue);
        this.f344506o = pVar;
        this.f344509r = str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0026, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x00e9, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a(java.lang.Runnable r7, boolean r8) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 234
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rd5.f.a(java.lang.Runnable, boolean):boolean");
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j16, TimeUnit timeUnit) {
        long nanos = timeUnit.toNanos(j16);
        ReentrantLock reentrantLock = this.f344500f;
        reentrantLock.lock();
        while (true) {
            try {
                if (this.f344498d.get() >= 1610612736) {
                    return true;
                }
                if (nanos <= 0) {
                    return false;
                }
                nanos = this.f344503i.awaitNanos(nanos);
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    public void b(Runnable runnable, Throwable th6) {
    }

    public void c(Thread thread, Runnable runnable) {
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) throws Throwable {
        runnable.getClass();
        int i16 = this.f344498d.get();
        if ((i16 & 536870911) < this.f344507p) {
            if (a(runnable, true)) {
                return;
            } else {
                i16 = this.f344498d.get();
            }
        }
        if (!(i16 < 0) || !this.f344499e.offer(runnable)) {
            if (a(runnable, false)) {
                return;
            }
            this.f344506o.a(runnable, this);
            return;
        }
        int i17 = this.f344498d.get();
        if (!(i17 < 0)) {
            boolean zRemove = this.f344499e.remove(runnable);
            u();
            if (zRemove) {
                this.f344506o.a(runnable, this);
                return;
            }
        }
        if ((i17 & 536870911) == 0) {
            a(null, false);
        } else {
            n(null);
        }
    }

    public final Runnable f() {
        int i16;
        AtomicInteger atomicInteger = this.f344498d;
        int i17 = atomicInteger.get() & (-536870912);
        BlockingQueue blockingQueue = this.f344499e;
        if (i17 < 0 || (i17 < 536870912 && !blockingQueue.isEmpty())) {
            return (Runnable) blockingQueue.poll();
        }
        do {
            i16 = atomicInteger.get();
        } while (!atomicInteger.compareAndSet(i16, i16 - 1));
        return null;
    }

    public void finalize() {
        shutdown();
    }

    @Override // java.util.concurrent.ExecutorService, xu0.j
    public boolean isShutdown() {
        return !(this.f344498d.get() < 0);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f344498d.get() >= 1610612736;
    }

    public final void k(boolean z16) {
        ReentrantLock reentrantLock = this.f344500f;
        reentrantLock.lock();
        try {
            Iterator it = this.f344501g.iterator();
            while (it.hasNext()) {
                ((e) it.next()).a();
                if (z16) {
                    break;
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean n(Runnable runnable) {
        if ((this.f344498d.get() & (-536870912)) >= 0) {
            return false;
        }
        ReentrantLock reentrantLock = this.f344500f;
        reentrantLock.lock();
        LinkedList linkedList = this.f344502h;
        try {
            e eVar = linkedList.isEmpty() ? null : (e) linkedList.remove();
            if (eVar == null) {
                return false;
            }
            eVar.f344491g.compareAndSet(true, false);
            eVar.b(runnable);
            t0 t0Var = (t0) t0.f344539d;
            t0Var.getClass();
            eVar.f344492h = t0Var.j(eVar, 0L);
            return true;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void q(e eVar, boolean z16) {
        AtomicInteger atomicInteger;
        int i16;
        eVar.release(1);
        if (z16) {
            do {
                atomicInteger = this.f344498d;
                i16 = atomicInteger.get();
            } while (!atomicInteger.compareAndSet(i16, i16 - 1));
        }
        ReentrantLock reentrantLock = this.f344500f;
        reentrantLock.lock();
        try {
            if (z16) {
                this.f344505n += eVar.f344490f.get();
                this.f344501g.remove(eVar);
                eVar.f344488d = null;
                eVar.f344492h = null;
            } else if (eVar.f344491g.compareAndSet(false, true)) {
                this.f344502h.add(eVar);
                Runnable runnableF = f();
                if (runnableF != null) {
                    n(runnableF);
                }
            }
        } finally {
            reentrantLock.unlock();
            u();
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        AtomicInteger atomicInteger;
        int i16;
        ReentrantLock reentrantLock = this.f344500f;
        reentrantLock.lock();
        do {
            try {
                atomicInteger = this.f344498d;
                i16 = atomicInteger.get();
                if (i16 >= 0) {
                    break;
                }
            } catch (Throwable th6) {
                reentrantLock.unlock();
                throw th6;
            }
        } while (!atomicInteger.compareAndSet(i16, (536870911 & i16) | 0));
        k(false);
        reentrantLock.unlock();
        u();
    }

    @Override // java.util.concurrent.ExecutorService
    public List shutdownNow() {
        AtomicInteger atomicInteger;
        int i16;
        int i17;
        ReentrantLock reentrantLock = this.f344500f;
        reentrantLock.lock();
        do {
            try {
                atomicInteger = this.f344498d;
                i16 = atomicInteger.get();
                if (i16 >= 536870912) {
                    break;
                }
            } catch (Throwable th6) {
                throw th6;
            }
        } while (!atomicInteger.compareAndSet(i16, 536870912 | (536870911 & i16)));
        reentrantLock.lock();
        try {
            Iterator it = this.f344501g.iterator();
            while (it.hasNext()) {
                ((e) it.next()).a();
            }
            reentrantLock.unlock();
            ArrayList arrayList = new ArrayList();
            BlockingQueue blockingQueue = this.f344499e;
            blockingQueue.drainTo(arrayList);
            if (!blockingQueue.isEmpty()) {
                for (Runnable runnable : (Runnable[]) blockingQueue.toArray(new Runnable[0])) {
                    if (blockingQueue.remove(runnable)) {
                        arrayList.add(runnable);
                    }
                }
            }
            reentrantLock.unlock();
            u();
            return arrayList;
        } finally {
            reentrantLock.unlock();
        }
    }

    public void t() {
        Iterator it = f344495s.iterator();
        while (it.hasNext()) {
            if (this == ((f) ((WeakReference) it.next()).get())) {
                it.remove();
            }
        }
    }

    public String toString() {
        String str;
        ReentrantLock reentrantLock = this.f344500f;
        StringBuilder sb6 = new StringBuilder();
        reentrantLock.lock();
        try {
            long j16 = this.f344505n;
            HashSet hashSet = this.f344501g;
            int size = hashSet.size();
            Iterator it = hashSet.iterator();
            int i16 = 0;
            while (it.hasNext()) {
                e eVar = (e) it.next();
                j16 += eVar.f344490f.get();
                if (eVar.isHeldExclusively()) {
                    i16++;
                    sb6.append(eVar.f344489e);
                }
            }
            reentrantLock.unlock();
            int i17 = this.f344498d.get();
            if (i17 < 0) {
                str = "Running";
            } else {
                str = i17 >= 1610612736 ? "Terminated" : "Shutting down";
            }
            return super.toString() + "[" + str + ", pool size = " + size + ", active threads = " + i16 + ", queued tasks = " + this.f344499e.size() + ", completed tasks = " + j16 + ", running tasks = " + ((Object) sb6) + "]";
        } catch (Throwable th6) {
            reentrantLock.unlock();
            throw th6;
        }
    }

    public final void u() {
        Condition condition = this.f344503i;
        while (true) {
            AtomicInteger atomicInteger = this.f344498d;
            int i16 = atomicInteger.get();
            if (i16 < 0) {
                return;
            }
            if (i16 >= 1073741824) {
                return;
            }
            if (((-536870912) & i16) == 0 && !this.f344499e.isEmpty()) {
                return;
            }
            if ((536870911 & i16) != 0) {
                k(true);
                return;
            }
            ReentrantLock reentrantLock = this.f344500f;
            reentrantLock.lock();
            try {
                if (atomicInteger.compareAndSet(i16, 1073741824)) {
                    try {
                        t();
                        return;
                    } finally {
                        atomicInteger.set(1610612736);
                        condition.signalAll();
                    }
                }
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    public f(String str, int i16, int i17, BlockingQueue blockingQueue) {
        this(str, i16, i17, blockingQueue, null);
    }
}
