package l7;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes11.dex */
public abstract class q {

    /* renamed from: a, reason: collision with root package name */
    public final t f296314a;

    /* renamed from: b, reason: collision with root package name */
    public final a f296315b;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicInteger f296318e;

    /* renamed from: f, reason: collision with root package name */
    public volatile Thread f296319f;

    /* renamed from: g, reason: collision with root package name */
    public volatile boolean f296320g;

    /* renamed from: c, reason: collision with root package name */
    public final Object f296316c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public final Object f296317d = new Object();

    /* renamed from: h, reason: collision with root package name */
    public volatile int f296321h = -1;

    public q(t tVar, a aVar) {
        tVar.getClass();
        this.f296314a = tVar;
        aVar.getClass();
        this.f296315b = aVar;
        this.f296318e = new AtomicInteger();
    }

    public final void a() {
        t tVar = this.f296314a;
        try {
            ((l) tVar).a();
        } catch (r e16) {
            new r("Error closing source " + tVar, e16);
        }
    }

    public final void b(long j16, long j17) {
        int i16 = (j17 > 0L ? 1 : (j17 == 0L ? 0 : -1)) == 0 ? 100 : (int) ((j16 / j17) * 100.0f);
        boolean z16 = i16 != this.f296321h;
        if ((j17 >= 0) && z16) {
            c(i16);
        }
        this.f296321h = i16;
        synchronized (this.f296316c) {
            this.f296316c.notifyAll();
        }
    }

    public abstract void c(int i16);

    public void d() {
        synchronized (this.f296317d) {
            Objects.toString(this.f296314a);
            try {
                this.f296320g = true;
                if (this.f296319f != null) {
                    this.f296319f.interrupt();
                }
                ((m7.b) this.f296315b).c();
            } catch (r e16) {
                boolean z16 = e16 instanceof n;
            }
        }
    }

    public final void e() {
        synchronized (this.f296317d) {
            if (!(Thread.currentThread().isInterrupted() || this.f296320g) && ((m7.b) this.f296315b).b() == ((l) this.f296314a).c()) {
                ((m7.b) this.f296315b).d();
            }
        }
    }
}
