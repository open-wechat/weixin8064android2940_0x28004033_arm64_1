package pj0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final class t implements b {

    /* renamed from: a, reason: collision with root package name */
    public final String f327765a;

    /* renamed from: b, reason: collision with root package name */
    public final o f327766b;

    /* renamed from: c, reason: collision with root package name */
    public final ConcurrentLinkedDeque f327767c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f327768d;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicInteger f327769e;

    /* renamed from: f, reason: collision with root package name */
    public int f327770f;

    /* renamed from: g, reason: collision with root package name */
    public final s f327771g;

    public t(String name) {
        kotlin.jvm.internal.o.g(name, "name");
        this.f327765a = name;
        this.f327766b = new o(new qj0.g(new qj0.b(1, Integer.MAX_VALUE), new qj0.h(1, 5), 1, "SingleTaskExecutor"));
        this.f327767c = new ConcurrentLinkedDeque();
        AtomicInteger atomicInteger = new AtomicInteger(0);
        this.f327769e = atomicInteger;
        this.f327770f = atomicInteger.get();
        this.f327771g = new s(this);
    }

    @Override // pj0.b
    public int a() {
        return this.f327770f;
    }

    @Override // pj0.b
    public void b(r task) {
        kotlin.jvm.internal.o.g(task, "task");
        m2.j("Loader.SingleTaskExecutor", "[postTask] name=" + this.f327765a + " isRunningTask=" + this.f327768d + " task=" + task, null);
        task.f327763h = this.f327770f;
        this.f327767c.add(task);
        c();
    }

    public final synchronized void c() {
        r rVar;
        m2.j("Loader.SingleTaskExecutor", "[checkNextTask] name=" + this.f327765a + " isRunningTask=" + this.f327768d + " waitSize=" + this.f327767c.size(), null);
        if (!this.f327768d && (rVar = (r) this.f327767c.poll()) != null) {
            this.f327766b.a(rVar);
            this.f327768d = true;
        }
    }

    public final void d() {
        m2.j("Loader.SingleTaskExecutor", "[clean] name=" + this.f327765a, null);
        ConcurrentLinkedDeque concurrentLinkedDeque = this.f327767c;
        Iterator it = concurrentLinkedDeque.iterator();
        while (it.hasNext()) {
            ((r) it.next()).e();
        }
        concurrentLinkedDeque.clear();
    }

    public final void e() {
        m2.j("Loader.SingleTaskExecutor", "[start] name=" + this.f327765a, null);
        this.f327766b.g(this.f327771g);
    }

    public final void f() {
        m2.j("Loader.SingleTaskExecutor", "[stop] name=" + this.f327765a, null);
        o oVar = this.f327766b;
        oVar.getClass();
        s callback = this.f327771g;
        kotlin.jvm.internal.o.g(callback, "callback");
        ah0.v.V(new n(oVar, callback));
        ah0.v.V(new i(oVar));
        ConcurrentLinkedDeque concurrentLinkedDeque = this.f327767c;
        Iterator it = concurrentLinkedDeque.iterator();
        while (it.hasNext()) {
            ((r) it.next()).e();
        }
        concurrentLinkedDeque.clear();
        this.f327768d = false;
    }

    @Override // pj0.b
    public void reset() {
        this.f327770f = this.f327769e.incrementAndGet();
        m2.j("Loader.SingleTaskExecutor", "[reset] name=" + this.f327765a, null);
        o oVar = this.f327766b;
        oVar.getClass();
        ah0.v.V(new i(oVar));
        ConcurrentLinkedDeque concurrentLinkedDeque = this.f327767c;
        Iterator it = concurrentLinkedDeque.iterator();
        while (it.hasNext()) {
            ((r) it.next()).e();
        }
        concurrentLinkedDeque.clear();
        this.f327768d = false;
    }
}
