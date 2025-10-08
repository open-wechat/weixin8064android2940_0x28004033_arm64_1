package ng;

import com.tencent.magicbrush.MBRuntime;

/* loaded from: classes8.dex */
public final class k0 extends c implements Runnable {

    /* renamed from: i, reason: collision with root package name */
    public final long f311027i;

    /* renamed from: m, reason: collision with root package name */
    public final j0 f311028m;

    /* renamed from: n, reason: collision with root package name */
    public long f311029n;

    /* renamed from: o, reason: collision with root package name */
    public final b f311030o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(MBRuntime runtime, jg.g jsThreadHandler) {
        super(runtime, jsThreadHandler);
        kotlin.jvm.internal.o.g(runtime, "runtime");
        kotlin.jvm.internal.o.g(jsThreadHandler, "jsThreadHandler");
        this.f311027i = 1000000000 / 60;
        this.f311028m = new j0();
        this.f311030o = b.SchedulerLocker;
    }

    @Override // ng.c
    public b b() {
        return this.f311030o;
    }

    @Override // ng.c
    public void d() {
    }

    @Override // ng.c
    public void e() {
    }

    @Override // ng.c
    public void f() {
        this.f311029n = 0L;
    }

    @Override // ng.c
    public void g() {
        this.f311029n = 0L;
        this.f310995e.j(this, false);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f310997g) {
            if (this.f311029n == 0) {
                this.f311029n = System.nanoTime();
            }
            long jNanoTime = System.nanoTime();
            long j16 = jNanoTime - this.f311029n;
            long j17 = this.f311027i;
            if (j16 >= j17) {
                long j18 = j16 / j17;
                this.f311029n = jNanoTime - (j16 % j17);
            }
            this.f311028m.getClass();
            c(this.f311029n / 1000000.0d);
            long jNanoTime2 = System.nanoTime();
            long j19 = this.f311029n;
            long j26 = jNanoTime2 - j19;
            this.f311029n = j19 + j17;
            if (j26 < j17) {
                while (System.nanoTime() < this.f311029n) {
                }
            }
            this.f310995e.j(this, false);
        }
    }
}
