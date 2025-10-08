package ee5;

import java.util.Iterator;
import java.util.concurrent.Callable;

/* loaded from: classes11.dex */
public class v extends de5.l {

    /* renamed from: y, reason: collision with root package name */
    public final b f220810y;

    /* renamed from: z, reason: collision with root package name */
    public u f220811z;

    public v(Runnable runnable, long j16, String str, boolean z16) {
        b bVar;
        super(runnable, j16, z16);
        ThreadLocal threadLocal = b.f220766c;
        synchronized (b.class) {
            bVar = (b) b.f220768e.get(str);
            bVar = bVar == null ? new b(str) : bVar;
        }
        this.f220810y = bVar;
    }

    @Override // de5.l, java.util.concurrent.FutureTask, java.util.concurrent.Future
    public boolean cancel(boolean z16) {
        if (!super.cancel(z16)) {
            return false;
        }
        u uVar = this.f220811z;
        if (uVar != null) {
            ((d) uVar).getClass();
            t tVar = this.f220810y.f220771b;
            synchronized (tVar) {
                if (tVar.f220806h.remove(this)) {
                    tVar.f220802d.removeMessages(1, this);
                }
                Iterator it = tVar.f220807i.iterator();
                while (it.hasNext()) {
                    v vVar = (v) it.next();
                    if (vVar == this) {
                        if (!vVar.isCancelled()) {
                            vVar.cancel(false);
                        }
                        it.remove();
                    }
                }
            }
        }
        return true;
    }

    @Override // de5.l, java.util.concurrent.FutureTask, java.util.concurrent.RunnableFuture, java.lang.Runnable
    public void run() {
        b bVar = this.f220810y;
        try {
            ThreadLocal threadLocal = b.f220766c;
            threadLocal.set(bVar);
            super.run();
            threadLocal.set(null);
            u uVar = this.f220811z;
            if (uVar != null) {
                ((d) uVar).a(bVar, this);
            }
        } catch (Throwable th6) {
            b.f220766c.set(null);
            u uVar2 = this.f220811z;
            if (uVar2 != null) {
                ((d) uVar2).a(bVar, this);
            }
            throw th6;
        }
    }

    public v(Callable callable, long j16, String str, boolean z16) {
        b bVar;
        super(callable, j16, z16);
        ThreadLocal threadLocal = b.f220766c;
        synchronized (b.class) {
            bVar = (b) b.f220768e.get(str);
            bVar = bVar == null ? new b(str) : bVar;
        }
        this.f220810y = bVar;
    }
}
