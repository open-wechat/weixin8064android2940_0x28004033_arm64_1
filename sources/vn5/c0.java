package vn5;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes14.dex */
public final class c0 extends AtomicReference implements Runnable, rn5.s {

    /* renamed from: d, reason: collision with root package name */
    public final wn5.o f385110d;

    /* renamed from: e, reason: collision with root package name */
    public final tn5.a f385111e;

    public c0(tn5.a aVar) {
        this.f385111e = aVar;
        this.f385110d = new wn5.o();
    }

    @Override // rn5.s
    public boolean b() {
        return this.f385110d.f394052e;
    }

    @Override // rn5.s
    public void c() {
        if (this.f385110d.f394052e) {
            return;
        }
        this.f385110d.c();
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            try {
                lazySet(Thread.currentThread());
                this.f385111e.call();
            } catch (sn5.j e16) {
                IllegalStateException illegalStateException = new IllegalStateException("Exception thrown on Scheduler.Worker thread. Add `onError` handling.", e16);
                zn5.m.a(illegalStateException);
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, illegalStateException);
            } catch (Throwable th6) {
                IllegalStateException illegalStateException2 = new IllegalStateException("Fatal Exception thrown on Scheduler.Worker thread.", th6);
                zn5.m.a(illegalStateException2);
                Thread threadCurrentThread2 = Thread.currentThread();
                threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, illegalStateException2);
            }
        } finally {
            c();
        }
    }

    public c0(tn5.a aVar, co5.c cVar) {
        this.f385111e = aVar;
        this.f385110d = new wn5.o(new b0(this, cVar));
    }

    public c0(tn5.a aVar, wn5.o oVar) {
        this.f385111e = aVar;
        this.f385110d = new wn5.o(new a0(this, oVar));
    }
}
