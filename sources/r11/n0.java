package r11;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public abstract class n0 {

    /* renamed from: a, reason: collision with root package name */
    public Object f341428a;

    /* renamed from: c, reason: collision with root package name */
    public final long f341430c;

    /* renamed from: d, reason: collision with root package name */
    public long f341431d;

    /* renamed from: e, reason: collision with root package name */
    public long f341432e;

    /* renamed from: g, reason: collision with root package name */
    public volatile q3 f341434g;

    /* renamed from: b, reason: collision with root package name */
    public final Object f341429b = new Object();

    /* renamed from: f, reason: collision with root package name */
    public final Runnable f341433f = new m0(this);

    public n0(long j16, Object obj) {
        this.f341430c = j16;
        this.f341428a = obj;
    }

    public Object a(q3 q3Var) {
        if (q3Var == null) {
            return b();
        }
        this.f341434g = q3Var;
        m2.j("MicroMsg.SDK.SyncTask", "sync task exec...", null);
        if (Thread.currentThread().getId() == q3Var.getLooper().getThread().getId()) {
            m2.j("MicroMsg.SDK.SyncTask", "same tid, task in exec thread, return now", null);
            return b();
        }
        boolean z16 = x8.f182599a;
        this.f341431d = SystemClock.elapsedRealtime();
        try {
            synchronized (this.f341429b) {
                m2.j("MicroMsg.SDK.SyncTask", "sync task exec at synchronized", null);
                q3Var.post(this.f341433f);
                this.f341429b.wait(this.f341430c);
            }
        } catch (InterruptedException e16) {
            m2.n("MicroMsg.SDK.SyncTask", e16, "", new Object[0]);
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f341431d;
        m2.j("MicroMsg.SDK.SyncTask", "sync task done, return=%s, cost=%d(wait=%d, run=%d)", "" + this.f341428a, Long.valueOf(jElapsedRealtime), Long.valueOf(this.f341432e), Long.valueOf(jElapsedRealtime - this.f341432e));
        return this.f341428a;
    }

    public abstract Object b();

    public void c(Object obj) {
        m2.j("MicroMsg.SDK.SyncTask", "setResultFinish ", null);
        this.f341428a = obj;
        synchronized (this.f341429b) {
            m2.j("MicroMsg.SDK.SyncTask", "setResultFinish synchronized", null);
            this.f341429b.notify();
        }
    }
}
