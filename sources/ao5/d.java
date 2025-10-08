package ao5;

import java.util.PriorityQueue;
import java.util.concurrent.TimeUnit;
import rn5.p;
import rn5.s;
import rx.schedulers.TestScheduler;

/* loaded from: classes14.dex */
public final class d extends p {

    /* renamed from: d, reason: collision with root package name */
    public final co5.b f8318d = new co5.b();

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TestScheduler f8319e;

    public d(TestScheduler testScheduler) {
        this.f8319e = testScheduler;
    }

    @Override // rn5.p
    public long a() {
        return this.f8319e.now();
    }

    @Override // rn5.s
    public boolean b() {
        return this.f8318d.b();
    }

    @Override // rn5.s
    public void c() {
        this.f8318d.c();
    }

    @Override // rn5.p
    public s d(tn5.a aVar) {
        e eVar = new e(this, 0L, aVar);
        ((PriorityQueue) this.f8319e.f350580e).add(eVar);
        return new co5.b(new c(this, eVar));
    }

    @Override // rn5.p
    public s e(tn5.a aVar, long j16, TimeUnit timeUnit) {
        TestScheduler testScheduler = this.f8319e;
        e eVar = new e(this, testScheduler.f350581f + timeUnit.toNanos(j16), aVar);
        ((PriorityQueue) testScheduler.f350580e).add(eVar);
        return new co5.b(new b(this, eVar));
    }
}
