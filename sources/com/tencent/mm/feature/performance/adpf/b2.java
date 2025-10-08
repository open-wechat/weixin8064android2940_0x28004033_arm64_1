package com.tencent.mm.feature.performance.adpf;

/* loaded from: classes8.dex */
public final class b2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final Runnable f63456d;

    /* renamed from: e, reason: collision with root package name */
    public oh5.l f63457e;

    public b2(Runnable action) {
        kotlin.jvm.internal.o.g(action, "action");
        this.f63456d = action;
    }

    public final synchronized void a(long j16, long j17) {
        long jCurrentTimeMillis;
        long j18;
        jCurrentTimeMillis = System.currentTimeMillis();
        oh5.l lVar = this.f63457e;
        if (lVar == null) {
            j18 = j16;
        } else {
            kotlin.jvm.internal.o.d(lVar);
            long jLongValue = ((Number) lVar.f319907d).longValue();
            oh5.l lVar2 = this.f63457e;
            kotlin.jvm.internal.o.d(lVar2);
            long jLongValue2 = (jLongValue + ((Number) lVar2.f319908e).longValue()) - jCurrentTimeMillis;
            if (jLongValue2 < 0) {
                jLongValue2 = 0;
            }
            if (jLongValue2 <= j17) {
                j17 = jLongValue2;
            }
            j18 = j17 + j16;
        }
        synchronized (this) {
            a2.a().removeCallbacks(this);
        }
        a2.a().postDelayed(this, j18);
        this.f63457e = new oh5.l(Long.valueOf(jCurrentTimeMillis), Long.valueOf(j16));
    }

    @Override // java.lang.Runnable
    public synchronized void run() {
        this.f63456d.run();
        this.f63457e = null;
    }
}
