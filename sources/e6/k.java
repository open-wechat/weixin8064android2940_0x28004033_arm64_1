package e6;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes14.dex */
public abstract class k implements ma.a {

    /* renamed from: g, reason: collision with root package name */
    public static final boolean f218949g = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* renamed from: h, reason: collision with root package name */
    public static final Logger f218950h = Logger.getLogger(k.class.getName());

    /* renamed from: i, reason: collision with root package name */
    public static final b f218951i;

    /* renamed from: m, reason: collision with root package name */
    public static final Object f218952m;

    /* renamed from: d, reason: collision with root package name */
    public volatile Object f218953d;

    /* renamed from: e, reason: collision with root package name */
    public volatile f f218954e;

    /* renamed from: f, reason: collision with root package name */
    public volatile j f218955f;

    static {
        b iVar;
        try {
            iVar = new g(AtomicReferenceFieldUpdater.newUpdater(j.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(j.class, j.class, "b"), AtomicReferenceFieldUpdater.newUpdater(k.class, j.class, "f"), AtomicReferenceFieldUpdater.newUpdater(k.class, f.class, "e"), AtomicReferenceFieldUpdater.newUpdater(k.class, Object.class, "d"));
            th = null;
        } catch (Throwable th6) {
            th = th6;
            iVar = new i();
        }
        f218951i = iVar;
        if (th != null) {
            f218950h.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f218952m = new Object();
    }

    public static void b(k kVar) {
        f fVar;
        f fVar2;
        f fVar3 = null;
        while (true) {
            j jVar = kVar.f218955f;
            if (f218951i.c(kVar, jVar, j.f218946c)) {
                while (jVar != null) {
                    Thread thread = jVar.f218947a;
                    if (thread != null) {
                        jVar.f218947a = null;
                        LockSupport.unpark(thread);
                    }
                    jVar = jVar.f218948b;
                }
                do {
                    fVar = kVar.f218954e;
                } while (!f218951i.a(kVar, fVar, f.f218935d));
                while (true) {
                    fVar2 = fVar3;
                    fVar3 = fVar;
                    if (fVar3 == null) {
                        break;
                    }
                    fVar = fVar3.f218938c;
                    fVar3.f218938c = fVar2;
                }
                while (fVar2 != null) {
                    fVar3 = fVar2.f218938c;
                    Runnable runnable = fVar2.f218936a;
                    if (runnable instanceof h) {
                        h hVar = (h) runnable;
                        kVar = hVar.f218944d;
                        if (kVar.f218953d == hVar) {
                            if (f218951i.b(kVar, hVar, e(hVar.f218945e))) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        c(runnable, fVar2.f218937b);
                    }
                    fVar2 = fVar3;
                }
                return;
            }
        }
    }

    public static void c(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e16) {
            f218950h.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e16);
        }
    }

    public static Object e(ma.a aVar) {
        Object obj;
        if (aVar instanceof k) {
            Object obj2 = ((k) aVar).f218953d;
            if (!(obj2 instanceof c)) {
                return obj2;
            }
            c cVar = (c) obj2;
            return cVar.f218931a ? cVar.f218932b != null ? new c(false, cVar.f218932b) : c.f218930d : obj2;
        }
        boolean zIsCancelled = aVar.isCancelled();
        boolean z16 = true;
        if ((!f218949g) && zIsCancelled) {
            return c.f218930d;
        }
        boolean z17 = false;
        while (true) {
            try {
                try {
                    obj = aVar.get();
                    break;
                } catch (CancellationException e16) {
                    if (zIsCancelled) {
                        return new c(false, e16);
                    }
                    return new e(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + aVar, e16));
                } catch (ExecutionException e17) {
                    return new e(e17.getCause());
                } catch (Throwable th6) {
                    return new e(th6);
                }
            } catch (InterruptedException unused) {
                z17 = z16;
            } catch (Throwable th7) {
                if (z17) {
                    Thread.currentThread().interrupt();
                }
                throw th7;
            }
        }
        if (z17) {
            Thread.currentThread().interrupt();
        }
        return obj == null ? f218952m : obj;
    }

    public final void a(StringBuilder sb6) {
        Object obj;
        boolean z16 = false;
        while (true) {
            try {
                try {
                    obj = get();
                    break;
                } catch (CancellationException unused) {
                    sb6.append("CANCELLED");
                    return;
                } catch (RuntimeException e16) {
                    sb6.append("UNKNOWN, cause=[");
                    sb6.append(e16.getClass());
                    sb6.append(" thrown from get()]");
                    return;
                } catch (ExecutionException e17) {
                    sb6.append("FAILURE, cause=[");
                    sb6.append(e17.getCause());
                    sb6.append("]");
                    return;
                }
            } catch (InterruptedException unused2) {
                z16 = true;
            } catch (Throwable th6) {
                if (z16) {
                    Thread.currentThread().interrupt();
                }
                throw th6;
            }
        }
        if (z16) {
            Thread.currentThread().interrupt();
        }
        sb6.append("SUCCESS, result=[");
        sb6.append(obj == this ? "this future" : String.valueOf(obj));
        sb6.append("]");
    }

    @Override // ma.a
    public final void addListener(Runnable runnable, Executor executor) {
        runnable.getClass();
        executor.getClass();
        f fVar = this.f218954e;
        f fVar2 = f.f218935d;
        if (fVar != fVar2) {
            f fVar3 = new f(runnable, executor);
            do {
                fVar3.f218938c = fVar;
                if (f218951i.a(this, fVar, fVar3)) {
                    return;
                } else {
                    fVar = this.f218954e;
                }
            } while (fVar != fVar2);
        }
        c(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z16) {
        Object obj = this.f218953d;
        if (!(obj == null) && !(obj instanceof h)) {
            return false;
        }
        c cVar = f218949g ? new c(z16, new CancellationException("Future.cancel() was called.")) : z16 ? c.f218929c : c.f218930d;
        k kVar = this;
        boolean z17 = false;
        while (true) {
            if (f218951i.b(kVar, obj, cVar)) {
                b(kVar);
                if (!(obj instanceof h)) {
                    return true;
                }
                ma.a aVar = ((h) obj).f218945e;
                if (!(aVar instanceof k)) {
                    aVar.cancel(z16);
                    return true;
                }
                kVar = (k) aVar;
                obj = kVar.f218953d;
                if (!(obj == null) && !(obj instanceof h)) {
                    return true;
                }
                z17 = true;
            } else {
                obj = kVar.f218953d;
                if (!(obj instanceof h)) {
                    return z17;
                }
            }
        }
    }

    public final Object d(Object obj) throws ExecutionException {
        if (obj instanceof c) {
            Throwable th6 = ((c) obj).f218932b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th6);
            throw cancellationException;
        }
        if (obj instanceof e) {
            throw new ExecutionException(((e) obj).f218934a);
        }
        if (obj == f218952m) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String f() {
        Object obj = this.f218953d;
        if (obj instanceof h) {
            StringBuilder sb6 = new StringBuilder("setFuture=[");
            ma.a aVar = ((h) obj).f218945e;
            sb6.append(aVar == this ? "this future" : String.valueOf(aVar));
            sb6.append("]");
            return sb6.toString();
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public final void g(j jVar) {
        jVar.f218947a = null;
        while (true) {
            j jVar2 = this.f218955f;
            if (jVar2 == j.f218946c) {
                return;
            }
            j jVar3 = null;
            while (jVar2 != null) {
                j jVar4 = jVar2.f218948b;
                if (jVar2.f218947a != null) {
                    jVar3 = jVar2;
                } else if (jVar3 != null) {
                    jVar3.f218948b = jVar4;
                    if (jVar3.f218947a == null) {
                        break;
                    }
                } else if (!f218951i.c(this, jVar2, jVar4)) {
                    break;
                }
                jVar2 = jVar4;
            }
            return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c2  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x00b3 -> B:58:0x00b9). Please report as a decompilation issue!!! */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object get(long r19, java.util.concurrent.TimeUnit r21) throws java.lang.InterruptedException, java.util.concurrent.TimeoutException {
        /*
            Method dump skipped, instructions count: 444
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e6.k.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f218953d instanceof c;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return (!(r0 instanceof h)) & (this.f218953d != null);
    }

    public String toString() {
        String strF;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(super.toString());
        sb6.append("[status=");
        if (this.f218953d instanceof c) {
            sb6.append("CANCELLED");
        } else if (isDone()) {
            a(sb6);
        } else {
            try {
                strF = f();
            } catch (RuntimeException e16) {
                strF = "Exception thrown from implementation: " + e16.getClass();
            }
            if (strF != null && !strF.isEmpty()) {
                sb6.append("PENDING, info=[");
                sb6.append(strF);
                sb6.append("]");
            } else if (isDone()) {
                a(sb6);
            } else {
                sb6.append("PENDING");
            }
        }
        sb6.append("]");
        return sb6.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f218953d;
            if ((obj2 != null) & (!(obj2 instanceof h))) {
                return d(obj2);
            }
            j jVar = this.f218955f;
            j jVar2 = j.f218946c;
            if (jVar != jVar2) {
                j jVar3 = new j();
                do {
                    b bVar = f218951i;
                    bVar.d(jVar3, jVar);
                    if (bVar.c(this, jVar, jVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f218953d;
                            } else {
                                g(jVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof h))));
                        return d(obj);
                    }
                    jVar = this.f218955f;
                } while (jVar != jVar2);
            }
            return d(this.f218953d);
        }
        throw new InterruptedException();
    }
}
