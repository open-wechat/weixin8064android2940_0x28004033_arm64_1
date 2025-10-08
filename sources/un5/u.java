package un5;

import com.tencent.wcdb.core.Database;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;
import rx.internal.util.unsafe.SpscArrayQueue;
import rx.internal.util.unsafe.UnsafeAccess;

/* loaded from: classes14.dex */
public final class u extends rn5.r implements tn5.a {

    /* renamed from: h, reason: collision with root package name */
    public final rn5.r f374496h;

    /* renamed from: i, reason: collision with root package name */
    public final rn5.p f374497i;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f374499n;

    /* renamed from: o, reason: collision with root package name */
    public final Queue f374500o;

    /* renamed from: p, reason: collision with root package name */
    public final int f374501p;

    /* renamed from: q, reason: collision with root package name */
    public volatile boolean f374502q;

    /* renamed from: t, reason: collision with root package name */
    public Throwable f374505t;

    /* renamed from: u, reason: collision with root package name */
    public long f374506u;

    /* renamed from: r, reason: collision with root package name */
    public final AtomicLong f374503r = new AtomicLong();

    /* renamed from: s, reason: collision with root package name */
    public final AtomicLong f374504s = new AtomicLong();

    /* renamed from: m, reason: collision with root package name */
    public final j f374498m = j.f374470a;

    public u(rn5.q qVar, rn5.r rVar, boolean z16, int i16) {
        this.f374496h = rVar;
        this.f374497i = qVar.createWorker();
        this.f374499n = z16;
        i16 = i16 <= 0 ? wn5.l.f394046e : i16;
        this.f374501p = i16 - (i16 >> 2);
        if (UnsafeAccess.isUnsafeAvailable()) {
            this.f374500o = new SpscArrayQueue(i16);
        } else {
            this.f374500o = new xn5.c(i16);
        }
        g(i16);
    }

    @Override // rn5.m
    public void a(Object obj) {
        if (this.f347602d.f394052e || this.f374502q) {
            return;
        }
        Queue queue = this.f374500o;
        this.f374498m.getClass();
        if (obj == null) {
            obj = j.f374472c;
        }
        if (queue.offer(obj)) {
            j();
        } else {
            onError(new sn5.g());
        }
    }

    @Override // tn5.a
    public void call() {
        long j16;
        long j17;
        long j18 = this.f374506u;
        Queue queue = this.f374500o;
        rn5.r rVar = this.f374496h;
        j jVar = this.f374498m;
        long jAddAndGet = 1;
        do {
            long j19 = this.f374503r.get();
            while (j19 != j18) {
                boolean z16 = this.f374502q;
                Object objPoll = queue.poll();
                boolean z17 = objPoll == null;
                if (i(z16, z17, rVar, queue)) {
                    return;
                }
                if (z17) {
                    break;
                }
                jVar.getClass();
                if (objPoll == j.f374472c) {
                    objPoll = null;
                }
                rVar.a(objPoll);
                j18++;
                if (j18 == this.f374501p) {
                    AtomicLong atomicLong = this.f374503r;
                    do {
                        j16 = atomicLong.get();
                        j17 = Database.DictDefaultMatchValue;
                        if (j16 == Database.DictDefaultMatchValue) {
                            break;
                        }
                        j17 = j16 - j18;
                        if (j17 < 0) {
                            throw new IllegalStateException("More produced than requested: " + j17);
                        }
                    } while (!atomicLong.compareAndSet(j16, j17));
                    g(j18);
                    j19 = j17;
                    j18 = 0;
                }
            }
            if (j19 == j18 && i(this.f374502q, queue.isEmpty(), rVar, queue)) {
                return;
            }
            this.f374506u = j18;
            jAddAndGet = this.f374504s.addAndGet(-jAddAndGet);
        } while (jAddAndGet != 0);
    }

    @Override // rn5.m
    public void d() {
        if (this.f347602d.f394052e || this.f374502q) {
            return;
        }
        this.f374502q = true;
        j();
    }

    public boolean i(boolean z16, boolean z17, rn5.r rVar, Queue queue) {
        if (rVar.f347602d.f394052e) {
            queue.clear();
            return true;
        }
        if (!z16) {
            return false;
        }
        if (this.f374499n) {
            if (!z17) {
                return false;
            }
            Throwable th6 = this.f374505t;
            try {
                if (th6 != null) {
                    rVar.onError(th6);
                } else {
                    rVar.d();
                }
                return false;
            } finally {
            }
        }
        Throwable th7 = this.f374505t;
        if (th7 != null) {
            queue.clear();
            try {
                rVar.onError(th7);
                return true;
            } finally {
            }
        }
        if (!z17) {
            return false;
        }
        try {
            rVar.d();
            return true;
        } finally {
        }
    }

    public void j() {
        if (this.f374504s.getAndIncrement() == 0) {
            this.f374497i.d(this);
        }
    }

    @Override // rn5.m
    public void onError(Throwable th6) {
        if (this.f347602d.f394052e || this.f374502q) {
            zn5.m.a(th6);
            return;
        }
        this.f374505t = th6;
        this.f374502q = true;
        j();
    }
}
