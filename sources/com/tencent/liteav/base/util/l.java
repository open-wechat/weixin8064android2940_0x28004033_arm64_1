package com.tencent.liteav.base.util;

import android.os.Looper;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes13.dex */
public final class l implements s {

    /* renamed from: a */
    public final ThreadPoolExecutor f27979a;

    /* renamed from: b */
    public final CustomHandler f27980b;

    /* renamed from: c */
    public final List<a> f27981c;

    public class a {

        /* renamed from: a */
        public final Runnable f27982a;

        /* renamed from: b */
        public final Runnable f27983b;

        /* renamed from: c */
        public final Runnable f27984c = p.a(this);

        /* renamed from: e */
        private final long f27986e;

        public a(Runnable runnable, long j16) {
            this.f27982a = runnable;
            this.f27983b = o.a(this, runnable);
            this.f27986e = j16;
        }

        public final void a() {
            l.this.f27980b.postDelayed(this.f27984c, this.f27986e);
        }
    }

    public l() {
        this((byte) 0);
    }

    @Override // com.tencent.liteav.base.util.s
    public final void a(Runnable runnable) {
        this.f27979a.execute(runnable);
    }

    public final void b(Runnable runnable) throws InterruptedException {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.f27979a.execute(n.a(runnable, countDownLatch));
        try {
            countDownLatch.await();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    private l(byte b16) {
        this("SequenceTaskRunner_");
    }

    public final void a(Runnable runnable, long j16) {
        a aVar = new a(runnable, j16);
        synchronized (this) {
            this.f27981c.add(aVar);
        }
        aVar.a();
    }

    public l(String str) {
        this.f27979a = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), m.a(str));
        this.f27980b = new CustomHandler(Looper.getMainLooper());
        this.f27981c = new ArrayList();
    }
}
