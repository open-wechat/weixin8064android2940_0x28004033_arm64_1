package m3;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes14.dex */
public abstract class j implements ma.a {

    /* renamed from: g */
    public static final boolean f302092g = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* renamed from: h */
    public static final Logger f302093h = Logger.getLogger(j.class.getName());

    /* renamed from: i */
    public static final b f302094i;

    /* renamed from: m */
    public static final Object f302095m;

    /* renamed from: d */
    public volatile Object f302096d;

    /* renamed from: e */
    public volatile f f302097e;

    /* renamed from: f */
    public volatile i f302098f;

    static {
        b hVar;
        try {
            hVar = new g(AtomicReferenceFieldUpdater.newUpdater(i.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(i.class, i.class, "b"), AtomicReferenceFieldUpdater.newUpdater(j.class, i.class, "f"), AtomicReferenceFieldUpdater.newUpdater(j.class, f.class, "e"), AtomicReferenceFieldUpdater.newUpdater(j.class, Object.class, "d"));
            th = null;
        } catch (Throwable th6) {
            th = th6;
            hVar = new h();
        }
        f302094i = hVar;
        if (th != null) {
            f302093h.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f302095m = new Object();
    }

    public static void b(j jVar) {
        i iVar;
        f fVar;
        f fVar2;
        f fVar3;
        do {
            iVar = jVar.f302098f;
        } while (!f302094i.c(jVar, iVar, i.f302089c));
        while (true) {
            fVar = null;
            if (iVar == null) {
                break;
            }
            Thread thread = iVar.f302090a;
            if (thread != null) {
                iVar.f302090a = null;
                LockSupport.unpark(thread);
            }
            iVar = iVar.f302091b;
        }
        do {
            fVar2 = jVar.f302097e;
        } while (!f302094i.a(jVar, fVar2, f.f302080d));
        while (true) {
            fVar3 = fVar;
            fVar = fVar2;
            if (fVar == null) {
                break;
            }
            fVar2 = fVar.f302083c;
            fVar.f302083c = fVar3;
        }
        while (fVar3 != null) {
            f fVar4 = fVar3.f302083c;
            c(fVar3.f302081a, fVar3.f302082b);
            fVar3 = fVar4;
        }
    }

    public static void c(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e16) {
            f302093h.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e16);
        }
    }

    public static Object e(Future future) {
        Object obj;
        boolean z16 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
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
        return obj;
    }

    public final void a(StringBuilder sb6) {
        try {
            Object objE = e(this);
            sb6.append("SUCCESS, result=[");
            sb6.append(objE == this ? "this future" : String.valueOf(objE));
            sb6.append("]");
        } catch (CancellationException unused) {
            sb6.append("CANCELLED");
        } catch (RuntimeException e16) {
            sb6.append("UNKNOWN, cause=[");
            sb6.append(e16.getClass());
            sb6.append(" thrown from get()]");
        } catch (ExecutionException e17) {
            sb6.append("FAILURE, cause=[");
            sb6.append(e17.getCause());
            sb6.append("]");
        }
    }

    @Override // ma.a
    public final void addListener(Runnable runnable, Executor executor) {
        runnable.getClass();
        executor.getClass();
        f fVar = this.f302097e;
        f fVar2 = f.f302080d;
        if (fVar != fVar2) {
            f fVar3 = new f(runnable, executor);
            do {
                fVar3.f302083c = fVar;
                if (f302094i.a(this, fVar, fVar3)) {
                    return;
                } else {
                    fVar = this.f302097e;
                }
            } while (fVar != fVar2);
        }
        c(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z16) {
        Object obj = this.f302096d;
        if ((obj == null) | false) {
            if (f302094i.b(this, obj, f302092g ? new c(z16, new CancellationException("Future.cancel() was called.")) : z16 ? c.f302076b : c.f302077c)) {
                b(this);
                return true;
            }
        }
        return false;
    }

    public final Object d(Object obj) throws ExecutionException {
        if (obj instanceof c) {
            Throwable th6 = ((c) obj).f302078a;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th6);
            throw cancellationException;
        }
        if (obj instanceof e) {
            throw new ExecutionException(((e) obj).f302079a);
        }
        if (obj == f302095m) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String f() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public final void g(i iVar) {
        iVar.f302090a = null;
        while (true) {
            i iVar2 = this.f302098f;
            if (iVar2 == i.f302089c) {
                return;
            }
            i iVar3 = null;
            while (iVar2 != null) {
                i iVar4 = iVar2.f302091b;
                if (iVar2.f302090a != null) {
                    iVar3 = iVar2;
                } else if (iVar3 != null) {
                    iVar3.f302091b = iVar4;
                    if (iVar3.f302090a == null) {
                        break;
                    }
                } else if (!f302094i.c(this, iVar2, iVar4)) {
                    break;
                }
                iVar2 = iVar4;
            }
            return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x00b9  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:148:0x00aa -> B:149:0x00b0). Please report as a decompilation issue!!! */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object get(long r19, java.util.concurrent.TimeUnit r21) throws java.lang.InterruptedException, java.util.concurrent.TimeoutException {
        /*
            Method dump skipped, instructions count: 435
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: m3.j.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f302096d instanceof c;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return (this.f302096d != null) & true;
    }

    public String toString() {
        String strF;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(super.toString());
        sb6.append("[status=");
        if (this.f302096d instanceof c) {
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
            Object obj2 = this.f302096d;
            if ((obj2 != null) & true) {
                return d(obj2);
            }
            i iVar = this.f302098f;
            i iVar2 = i.f302089c;
            if (iVar != iVar2) {
                i iVar3 = new i();
                do {
                    b bVar = f302094i;
                    bVar.d(iVar3, iVar);
                    if (bVar.c(this, iVar, iVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f302096d;
                            } else {
                                g(iVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & true));
                        return d(obj);
                    }
                    iVar = this.f302098f;
                } while (iVar != iVar2);
            }
            return d(this.f302096d);
        }
        throw new InterruptedException();
    }
}
