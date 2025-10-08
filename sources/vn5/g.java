package vn5;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes14.dex */
public final class g extends rn5.q implements d0 {

    /* renamed from: g */
    public static final TimeUnit f385122g = TimeUnit.SECONDS;

    /* renamed from: h */
    public static final f f385123h;

    /* renamed from: i */
    public static final c f385124i;

    /* renamed from: e */
    public final ThreadFactory f385125e;

    /* renamed from: f */
    public final AtomicReference f385126f = new AtomicReference(f385124i);

    static {
        f fVar = new f(wn5.n.f394049e);
        f385123h = fVar;
        fVar.c();
        c cVar = new c(null, 0L, null);
        f385124i = cVar;
        cVar.a();
    }

    public g(ThreadFactory threadFactory) {
        this.f385125e = threadFactory;
        start();
    }

    @Override // rn5.q
    public rn5.p createWorker() {
        return new e((c) this.f385126f.get());
    }

    @Override // vn5.d0
    public void shutdown() {
        c cVar;
        boolean z16;
        do {
            AtomicReference atomicReference = this.f385126f;
            cVar = (c) atomicReference.get();
            c cVar2 = f385124i;
            if (cVar == cVar2) {
                return;
            }
            while (true) {
                if (atomicReference.compareAndSet(cVar, cVar2)) {
                    z16 = true;
                    break;
                } else if (atomicReference.get() != cVar) {
                    z16 = false;
                    break;
                }
            }
        } while (!z16);
        cVar.a();
    }

    @Override // vn5.d0
    public void start() {
        boolean z16;
        c cVar = new c(this.f385125e, 60L, f385122g);
        while (true) {
            AtomicReference atomicReference = this.f385126f;
            c cVar2 = f385124i;
            if (atomicReference.compareAndSet(cVar2, cVar)) {
                z16 = true;
                break;
            } else if (atomicReference.get() != cVar2) {
                z16 = false;
                break;
            }
        }
        if (z16) {
            return;
        }
        cVar.a();
    }
}
