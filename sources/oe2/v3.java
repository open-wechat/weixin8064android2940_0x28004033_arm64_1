package oe2;

import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final class v3 implements pj0.b {

    /* renamed from: a */
    public final String f319129a;

    /* renamed from: b */
    public final ConcurrentLinkedDeque f319130b;

    /* renamed from: c */
    public boolean f319131c;

    /* renamed from: d */
    public final AtomicInteger f319132d;

    /* renamed from: e */
    public int f319133e;

    /* renamed from: f */
    public final kotlinx.coroutines.x0 f319134f;

    public v3(String name) {
        kotlin.jvm.internal.o.g(name, "name");
        this.f319129a = name;
        this.f319130b = new ConcurrentLinkedDeque();
        AtomicInteger atomicInteger = new AtomicInteger(0);
        this.f319132d = atomicInteger;
        this.f319133e = atomicInteger.get();
        this.f319134f = kotlinx.coroutines.y0.a(((kotlinx.coroutines.b3) kotlinx.coroutines.r3.a(null, 1, null)).plus(kotlinx.coroutines.p1.f293216c));
    }

    @Override // pj0.b
    public int a() {
        return this.f319133e;
    }

    @Override // pj0.b
    public void b(pj0.r task) {
        kotlin.jvm.internal.o.g(task, "task");
        com.tencent.mm.sdk.platformtools.m2.j("FinderSingleTaskExecutor", "[postTask] name=" + this.f319129a + " isRunningTask=" + this.f319131c + " task=" + task, null);
        task.f327763h = this.f319133e;
        this.f319130b.add(task);
        c();
    }

    public final synchronized void c() {
        com.tencent.mm.sdk.platformtools.m2.j("FinderSingleTaskExecutor", "[checkNextTask] name=" + this.f319129a + " isRunningTask=" + this.f319131c + " waitSize=" + this.f319130b.size(), null);
        if (this.f319131c) {
            return;
        }
        kotlinx.coroutines.l.d(this.f319134f, null, null, new u3(this, null), 3, null);
    }

    @Override // pj0.b
    public void reset() {
        this.f319133e = this.f319132d.incrementAndGet();
        StringBuilder sb6 = new StringBuilder("[reset] name=");
        String str = this.f319129a;
        sb6.append(str);
        com.tencent.mm.sdk.platformtools.m2.j("FinderSingleTaskExecutor", sb6.toString(), null);
        ConcurrentLinkedDeque concurrentLinkedDeque = this.f319130b;
        Iterator it = concurrentLinkedDeque.iterator();
        while (it.hasNext()) {
            ((pj0.r) it.next()).e();
        }
        concurrentLinkedDeque.clear();
        kotlinx.coroutines.y0.d(this.f319134f, "reset: name=" + str, null, 2, null);
        this.f319131c = false;
    }
}
