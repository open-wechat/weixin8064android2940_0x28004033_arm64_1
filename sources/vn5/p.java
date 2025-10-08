package vn5;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes14.dex */
public final class p extends rn5.p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final Executor f385170d;

    /* renamed from: f, reason: collision with root package name */
    public final ConcurrentLinkedQueue f385172f = new ConcurrentLinkedQueue();

    /* renamed from: g, reason: collision with root package name */
    public final AtomicInteger f385173g = new AtomicInteger();

    /* renamed from: e, reason: collision with root package name */
    public final co5.c f385171e = new co5.c();

    /* renamed from: h, reason: collision with root package name */
    public final ScheduledExecutorService f385174h = r.a();

    public p(Executor executor) {
        this.f385170d = executor;
    }

    @Override // rn5.s
    public boolean b() {
        return this.f385171e.f25597e;
    }

    @Override // rn5.s
    public void c() {
        this.f385171e.c();
        this.f385172f.clear();
    }

    @Override // rn5.p
    public rn5.s d(tn5.a aVar) {
        if (this.f385171e.f25597e) {
            return co5.g.f25601a;
        }
        c0 c0Var = new c0(aVar, this.f385171e);
        this.f385171e.a(c0Var);
        this.f385172f.offer(c0Var);
        if (this.f385173g.getAndIncrement() == 0) {
            try {
                this.f385170d.execute(this);
            } catch (RejectedExecutionException e16) {
                this.f385171e.e(c0Var);
                this.f385173g.decrementAndGet();
                zn5.m.a(e16);
                throw e16;
            }
        }
        return c0Var;
    }

    @Override // rn5.p
    public rn5.s e(tn5.a aVar, long j16, TimeUnit timeUnit) {
        if (j16 <= 0) {
            return d(aVar);
        }
        if (this.f385171e.f25597e) {
            return co5.g.f25601a;
        }
        co5.e eVar = new co5.e();
        co5.e eVar2 = new co5.e();
        eVar2.a(eVar);
        this.f385171e.a(eVar2);
        co5.b bVar = new co5.b(new n(this, eVar2));
        c0 c0Var = new c0(new o(this, eVar2, aVar, bVar));
        eVar.a(c0Var);
        try {
            c0Var.f385110d.a(new z(c0Var, this.f385174h.schedule(c0Var, j16, timeUnit)));
            return bVar;
        } catch (RejectedExecutionException e16) {
            zn5.m.a(e16);
            throw e16;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        while (!this.f385171e.f25597e) {
            c0 c0Var = (c0) this.f385172f.poll();
            if (c0Var == null) {
                return;
            }
            if (!c0Var.f385110d.f394052e) {
                if (this.f385171e.f25597e) {
                    this.f385172f.clear();
                    return;
                }
                c0Var.run();
            }
            if (this.f385173g.decrementAndGet() == 0) {
                return;
            }
        }
        this.f385172f.clear();
    }
}
