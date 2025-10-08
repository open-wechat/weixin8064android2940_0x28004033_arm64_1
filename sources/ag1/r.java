package ag1;

import com.tencent.mm.sdk.platformtools.e3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import rd5.t0;

/* loaded from: classes14.dex */
public final class r {

    /* renamed from: g, reason: collision with root package name */
    public boolean f3051g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f3052h;

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f3045a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    public volatile AtomicLong f3046b = new AtomicLong(0);

    /* renamed from: c, reason: collision with root package name */
    public volatile AtomicLong f3047c = new AtomicLong(0);

    /* renamed from: d, reason: collision with root package name */
    public volatile Lock f3048d = new ReentrantLock();

    /* renamed from: e, reason: collision with root package name */
    public final e3 f3049e = new e3(true);

    /* renamed from: f, reason: collision with root package name */
    public final e3 f3050f = new e3(true);

    /* renamed from: i, reason: collision with root package name */
    public final int f3053i = qy1.d.g().i("clicfg_backup_cache_size", 41943040, false, true);

    /* renamed from: j, reason: collision with root package name */
    public volatile AtomicLong f3054j = new AtomicLong(0);

    /* renamed from: k, reason: collision with root package name */
    public volatile AtomicLong f3055k = new AtomicLong(0);

    public r() {
        ((t0) t0.f344539d).p(new p(this));
    }

    public final void a(z task, long j16) {
        kotlin.jvm.internal.o.g(task, "task");
        ((ReentrantLock) this.f3048d).lock();
        this.f3054j.addAndGet(j16);
        while (this.f3054j.get() > this.f3053i && !this.f3051g) {
            this.f3050f.b();
            this.f3050f.a(500L);
        }
        if (!this.f3051g) {
            long j17 = this.f3046b.get();
            m2.j("MicroMsg.BackupFlowQueue", "execute index:%d, cacheSize:%d", Long.valueOf(j17), Long.valueOf(this.f3054j.get()));
            ((t0) t0.f344539d).a(new o(task, j16, this, j17));
            this.f3046b.addAndGet(1L);
        }
        ((ReentrantLock) this.f3048d).unlock();
    }

    public final void b() {
        this.f3046b.set(0L);
        this.f3047c.set(0L);
        this.f3049e.c();
        this.f3050f.c();
        this.f3045a.clear();
        this.f3054j.set(0L);
        this.f3055k.set(0L);
    }
}
