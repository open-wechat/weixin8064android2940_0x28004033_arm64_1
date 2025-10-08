package c8;

import android.os.Handler;
import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import t8.q0;

/* loaded from: classes15.dex */
public final class k implements i {

    /* renamed from: a */
    public final g9.o f20525a;

    /* renamed from: b */
    public final g9.n f20526b;

    /* renamed from: c */
    public final Handler f20527c;

    /* renamed from: d */
    public final p f20528d;

    /* renamed from: e */
    public final CopyOnWriteArraySet f20529e;

    /* renamed from: f */
    public final k0 f20530f;

    /* renamed from: g */
    public final j0 f20531g;

    /* renamed from: h */
    public boolean f20532h;

    /* renamed from: i */
    public boolean f20533i;

    /* renamed from: j */
    public int f20534j;

    /* renamed from: k */
    public int f20535k;

    /* renamed from: l */
    public int f20536l;

    /* renamed from: m */
    public int f20537m;

    /* renamed from: n */
    public boolean f20538n;

    /* renamed from: o */
    public l0 f20539o;

    /* renamed from: p */
    public Object f20540p;

    /* renamed from: q */
    public q0 f20541q;

    /* renamed from: r */
    public g9.n f20542r;

    /* renamed from: s */
    public y f20543s;

    /* renamed from: t */
    public m f20544t;

    /* renamed from: u */
    public int f20545u;

    /* renamed from: v */
    public long f20546v;

    public k(b0[] b0VarArr, g9.o oVar, u uVar) {
        Integer.toHexString(System.identityHashCode(this));
        int i16 = j9.d0.f278579a;
        j9.a.d(b0VarArr.length > 0);
        oVar.getClass();
        this.f20525a = oVar;
        this.f20533i = false;
        this.f20534j = 0;
        this.f20535k = 1;
        this.f20529e = new CopyOnWriteArraySet();
        g9.n nVar = new g9.n(new g9.m[b0VarArr.length]);
        this.f20526b = nVar;
        this.f20539o = l0.f20571a;
        this.f20530f = new k0();
        this.f20531g = new j0();
        this.f20541q = q0.f362217d;
        this.f20542r = nVar;
        this.f20543s = y.f20619d;
        j jVar = new j(this, Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper());
        this.f20527c = jVar;
        m mVar = new m(0, 0L);
        this.f20544t = mVar;
        this.f20528d = new p(b0VarArr, oVar, uVar, this.f20533i, this.f20534j, jVar, mVar, this);
    }

    @Override // c8.a0
    public void a(y yVar) {
        if (yVar == null) {
            yVar = y.f20619d;
        }
        this.f20528d.f20590i.obtainMessage(4, yVar).sendToTarget();
    }

    @Override // c8.a0
    public void b(z zVar) {
        this.f20529e.remove(zVar);
    }

    @Override // c8.a0
    public boolean c() {
        return this.f20533i;
    }

    @Override // c8.i
    public void d(h... hVarArr) {
        p pVar = this.f20528d;
        if (pVar.f20603y) {
            return;
        }
        pVar.E++;
        pVar.f20590i.obtainMessage(11, hVarArr).sendToTarget();
    }

    @Override // c8.a0
    public void e(boolean z16) {
        if (this.f20533i != z16) {
            this.f20533i = z16;
            this.f20528d.f20590i.obtainMessage(1, z16 ? 1 : 0, 0).sendToTarget();
            Iterator it = this.f20529e.iterator();
            while (it.hasNext()) {
                ((z) it.next()).w(z16, this.f20535k);
            }
        }
    }

    @Override // c8.i
    public void f(h... hVarArr) {
        p pVar = this.f20528d;
        synchronized (pVar) {
            if (pVar.f20603y) {
                return;
            }
            int i16 = pVar.E;
            pVar.E = i16 + 1;
            pVar.f20590i.obtainMessage(11, hVarArr).sendToTarget();
            boolean z16 = false;
            while (pVar.F <= i16) {
                try {
                    pVar.wait();
                } catch (InterruptedException unused) {
                    z16 = true;
                }
            }
            if (z16) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public int g() {
        if (this.f20539o.k()) {
            return 0;
        }
        long jI = (this.f20539o.k() || this.f20536l > 0) ? this.f20546v : i(this.f20544t.f20576e);
        long duration = getDuration();
        if (jI == -9223372036854775807L || duration == -9223372036854775807L) {
            return 0;
        }
        if (duration == 0) {
            return 100;
        }
        int i16 = (int) ((jI * 100) / duration);
        int i17 = j9.d0.f278579a;
        return Math.max(0, Math.min(i16, 100));
    }

    @Override // c8.a0
    public long getCurrentPosition() {
        return (this.f20539o.k() || this.f20536l > 0) ? this.f20546v : i(this.f20544t.f20575d);
    }

    @Override // c8.a0
    public long getDuration() {
        if (this.f20539o.k()) {
            return -9223372036854775807L;
        }
        if (!(!this.f20539o.k() && this.f20536l == 0 && this.f20544t.f20572a.a())) {
            return b.b(this.f20539o.h(h(), this.f20530f).f20552f);
        }
        t8.e0 e0Var = this.f20544t.f20572a;
        l0 l0Var = this.f20539o;
        int i16 = e0Var.f362130a;
        j0 j0Var = this.f20531g;
        l0Var.d(i16, j0Var);
        long[] jArr = j0Var.f20523j[e0Var.f362131b];
        int length = jArr.length;
        int i17 = e0Var.f362132c;
        return b.b(i17 < length ? jArr[i17] : -9223372036854775807L);
    }

    public int h() {
        return (this.f20539o.k() || this.f20536l > 0) ? this.f20545u : this.f20539o.e(this.f20544t.f20572a.f362130a, this.f20531g, false).f20516c;
    }

    public final long i(long j16) {
        long jB = b.b(j16);
        if (this.f20544t.f20572a.a()) {
            return jB;
        }
        l0 l0Var = this.f20539o;
        int i16 = this.f20544t.f20572a.f362130a;
        j0 j0Var = this.f20531g;
        l0Var.d(i16, j0Var);
        return jB + b.b(j0Var.f20518e);
    }

    public void j(t8.f0 f0Var) {
        boolean zK = this.f20539o.k();
        CopyOnWriteArraySet copyOnWriteArraySet = this.f20529e;
        if (!zK || this.f20540p != null) {
            this.f20539o = l0.f20571a;
            this.f20540p = null;
            Iterator it = copyOnWriteArraySet.iterator();
            while (it.hasNext()) {
                ((z) it.next()).i(this.f20539o, this.f20540p);
            }
        }
        if (this.f20532h) {
            this.f20532h = false;
            this.f20541q = q0.f362217d;
            this.f20542r = this.f20526b;
            g9.k kVar = (g9.k) this.f20525a;
            kVar.getClass();
            kVar.f236829c = null;
            Iterator it5 = copyOnWriteArraySet.iterator();
            while (it5.hasNext()) {
                ((z) it5.next()).k(this.f20541q, this.f20542r);
            }
        }
        this.f20537m++;
        this.f20528d.f20590i.obtainMessage(0, 1, 0, f0Var).sendToTarget();
    }

    @Override // c8.a0
    public int r() {
        return this.f20535k;
    }

    @Override // c8.a0
    public void release() {
        Integer.toHexString(System.identityHashCode(this));
        int i16 = j9.d0.f278579a;
        HashSet hashSet = q.f20605a;
        synchronized (q.class) {
            HashSet hashSet2 = q.f20605a;
        }
        p pVar = this.f20528d;
        synchronized (pVar) {
            if (!pVar.f20603y) {
                pVar.f20590i.sendEmptyMessage(6);
                boolean z16 = false;
                while (!pVar.f20603y) {
                    try {
                        pVar.wait();
                    } catch (InterruptedException unused) {
                        z16 = true;
                    }
                }
                if (z16) {
                    Thread.currentThread().interrupt();
                }
                pVar.f20591m.quit();
            }
        }
        this.f20527c.removeCallbacksAndMessages(null);
    }

    @Override // c8.a0
    public void seekTo(long j16) {
        int iH = h();
        if (iH < 0 || (!this.f20539o.k() && iH >= this.f20539o.j())) {
            throw new t(this.f20539o, iH, j16);
        }
        this.f20536l++;
        this.f20545u = iH;
        if (!this.f20539o.k()) {
            l0 l0Var = this.f20539o;
            k0 k0Var = this.f20530f;
            l0Var.h(iH, k0Var);
            long jA = j16 == -9223372036854775807L ? k0Var.f20551e : b.a(j16);
            int i16 = k0Var.f20549c;
            long j17 = k0Var.f20553g + jA;
            l0 l0Var2 = this.f20539o;
            j0 j0Var = this.f20531g;
            long j18 = l0Var2.e(i16, j0Var, false).f20517d;
            while (j18 != -9223372036854775807L && j17 >= j18 && i16 < k0Var.f20550d) {
                j17 -= j18;
                i16++;
                j18 = this.f20539o.e(i16, j0Var, false).f20517d;
            }
        }
        p pVar = this.f20528d;
        if (j16 == -9223372036854775807L) {
            this.f20546v = 0L;
            pVar.f20590i.obtainMessage(3, new n(this.f20539o, iH, -9223372036854775807L)).sendToTarget();
            return;
        }
        this.f20546v = j16;
        pVar.f20590i.obtainMessage(3, new n(this.f20539o, iH, b.a(j16))).sendToTarget();
        Iterator it = this.f20529e.iterator();
        while (it.hasNext()) {
            ((z) it.next()).z();
        }
    }
}
