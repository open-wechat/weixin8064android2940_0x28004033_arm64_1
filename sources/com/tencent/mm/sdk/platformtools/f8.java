package com.tencent.mm.sdk.platformtools;

import android.os.SystemClock;

/* loaded from: classes8.dex */
public abstract class f8 {

    /* renamed from: a, reason: collision with root package name */
    public Object f182077a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f182078b;

    /* renamed from: c, reason: collision with root package name */
    public final long f182079c;

    /* renamed from: d, reason: collision with root package name */
    public long f182080d;

    /* renamed from: e, reason: collision with root package name */
    public long f182081e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f182082f;

    /* renamed from: g, reason: collision with root package name */
    public final Runnable f182083g;

    public f8() {
        this(0L, null);
    }

    public Object a(q3 q3Var) {
        if (q3Var == null) {
            return b();
        }
        m2.j("MicroMsg.SDK.SyncTask", "sync task exec...", null);
        if (q3Var.getLooper() != null ? Thread.currentThread().getId() == q3Var.getLooper().getThread().getId() : q3Var.getSerialTag().equals(ee5.b.e())) {
            m2.j("MicroMsg.SDK.SyncTask", "same tid, task in exec thread, return now", null);
            return b();
        }
        boolean z16 = x8.f182599a;
        this.f182080d = SystemClock.elapsedRealtime();
        try {
            synchronized (this.f182078b) {
                m2.j("MicroMsg.SDK.SyncTask", "sync task exec at synchronized", null);
                q3Var.post(this.f182083g);
                this.f182078b.wait(this.f182079c);
            }
        } catch (InterruptedException e16) {
            m2.n("MicroMsg.SDK.SyncTask", e16, "", new Object[0]);
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f182080d;
        m2.j("MicroMsg.SDK.SyncTask", "sync task done, return=%s, cost=%d(wait=%d, run=%d)", "" + this.f182077a, Long.valueOf(jElapsedRealtime), Long.valueOf(this.f182081e), Long.valueOf(jElapsedRealtime - this.f182081e));
        return this.f182077a;
    }

    public abstract Object b();

    public void c(Object obj) {
        m2.j("MicroMsg.SDK.SyncTask", "setResultFinish ", null);
        this.f182077a = obj;
        synchronized (this.f182078b) {
            m2.j("MicroMsg.SDK.SyncTask", "setResultFinish synchronized", null);
            this.f182078b.notify();
        }
    }

    public f8(long j16, Object obj, boolean z16) {
        this.f182078b = new Object();
        this.f182082f = false;
        this.f182083g = new e8(this);
        this.f182079c = j16;
        this.f182077a = obj;
        this.f182082f = z16;
    }

    public f8(long j16, Object obj) {
        this.f182078b = new Object();
        this.f182082f = false;
        this.f182083g = new e8(this);
        this.f182079c = j16;
        this.f182077a = obj;
    }
}
