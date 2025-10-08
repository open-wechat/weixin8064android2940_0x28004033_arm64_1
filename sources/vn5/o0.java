package vn5;

import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes14.dex */
public final class o0 extends rn5.p {

    /* renamed from: d */
    public final AtomicInteger f385166d = new AtomicInteger();

    /* renamed from: e */
    public final PriorityBlockingQueue f385167e = new PriorityBlockingQueue();

    /* renamed from: f */
    public final co5.b f385168f = new co5.b();

    /* renamed from: g */
    public final AtomicInteger f385169g = new AtomicInteger();

    @Override // rn5.s
    public boolean b() {
        return this.f385168f.b();
    }

    @Override // rn5.s
    public void c() {
        this.f385168f.c();
    }

    @Override // rn5.p
    public rn5.s d(tn5.a aVar) {
        return f(aVar, System.currentTimeMillis());
    }

    @Override // rn5.p
    public rn5.s e(tn5.a aVar, long j16, TimeUnit timeUnit) {
        long jCurrentTimeMillis = System.currentTimeMillis() + timeUnit.toMillis(j16);
        return f(new m0(aVar, this, jCurrentTimeMillis), jCurrentTimeMillis);
    }

    public final rn5.s f(tn5.a aVar, long j16) {
        boolean zB = this.f385168f.b();
        co5.f fVar = co5.g.f25601a;
        if (zB) {
            return fVar;
        }
        p0 p0Var = new p0(aVar, Long.valueOf(j16), this.f385166d.incrementAndGet());
        PriorityBlockingQueue priorityBlockingQueue = this.f385167e;
        priorityBlockingQueue.add(p0Var);
        AtomicInteger atomicInteger = this.f385169g;
        if (atomicInteger.getAndIncrement() != 0) {
            return new co5.b(new n0(this, p0Var));
        }
        do {
            p0 p0Var2 = (p0) priorityBlockingQueue.poll();
            if (p0Var2 != null) {
                p0Var2.f385175d.call();
            }
        } while (atomicInteger.decrementAndGet() > 0);
        return fVar;
    }
}
