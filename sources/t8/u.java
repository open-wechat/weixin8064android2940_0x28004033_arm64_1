package t8;

import android.net.Uri;
import android.os.Handler;
import com.google.android.exoplayer2.Format;
import com.tencent.wcdb.core.Database;
import java.io.IOException;
import java.util.Arrays;

/* loaded from: classes15.dex */
public final class u implements c0, g8.g, h9.c0, h9.f0, j0 {
    public boolean A;
    public boolean B;
    public boolean C;
    public int D;
    public q0 E;
    public long F;
    public boolean[] G;
    public boolean[] H;
    public boolean I;
    public long K;
    public int M;
    public boolean N;
    public boolean P;

    /* renamed from: d, reason: collision with root package name */
    public final Uri f362227d;

    /* renamed from: e, reason: collision with root package name */
    public final h9.k f362228e;

    /* renamed from: f, reason: collision with root package name */
    public final int f362229f;

    /* renamed from: g, reason: collision with root package name */
    public final Handler f362230g;

    /* renamed from: h, reason: collision with root package name */
    public final v f362231h;

    /* renamed from: i, reason: collision with root package name */
    public final s f362232i;

    /* renamed from: m, reason: collision with root package name */
    public final h9.b f362233m;

    /* renamed from: n, reason: collision with root package name */
    public final String f362234n;

    /* renamed from: o, reason: collision with root package name */
    public final long f362235o;

    /* renamed from: q, reason: collision with root package name */
    public final r f362237q;

    /* renamed from: v, reason: collision with root package name */
    public b0 f362242v;

    /* renamed from: w, reason: collision with root package name */
    public g8.m f362243w;

    /* renamed from: z, reason: collision with root package name */
    public boolean f362246z;

    /* renamed from: p, reason: collision with root package name */
    public final h9.i0 f362236p = new h9.i0("Loader:ExtractorMediaPeriod");

    /* renamed from: r, reason: collision with root package name */
    public final j9.g f362238r = new j9.g();

    /* renamed from: s, reason: collision with root package name */
    public final Runnable f362239s = new n(this);

    /* renamed from: t, reason: collision with root package name */
    public final Runnable f362240t = new o(this);

    /* renamed from: u, reason: collision with root package name */
    public final Handler f362241u = new Handler();

    /* renamed from: y, reason: collision with root package name */
    public int[] f362245y = new int[0];

    /* renamed from: x, reason: collision with root package name */
    public k0[] f362244x = new k0[0];
    public long L = -9223372036854775807L;

    /* renamed from: J, reason: collision with root package name */
    public long f362226J = -1;

    public u(Uri uri, h9.k kVar, g8.e[] eVarArr, int i16, Handler handler, v vVar, s sVar, h9.b bVar, String str, int i17) {
        this.f362227d = uri;
        this.f362228e = kVar;
        this.f362229f = i16;
        this.f362230g = handler;
        this.f362231h = vVar;
        this.f362232i = sVar;
        this.f362233m = bVar;
        this.f362234n = str;
        this.f362235o = i17;
        this.f362237q = new r(eVarArr, this);
    }

    @Override // h9.c0
    public int a(h9.e0 e0Var, long j16, long j17, IOException iOException) {
        g8.m mVar;
        q qVar = (q) e0Var;
        if (this.f362226J == -1) {
            this.f362226J = qVar.f362215i;
        }
        Handler handler = this.f362230g;
        if (handler != null && this.f362231h != null) {
            handler.post(new p(this, iOException));
        }
        if (iOException instanceof r0) {
            return 3;
        }
        int i16 = s() > this.M ? 1 : 0;
        if (this.f362226J == -1 && ((mVar = this.f362243w) == null || mVar.g() == -9223372036854775807L)) {
            this.K = 0L;
            this.C = this.A;
            for (k0 k0Var : this.f362244x) {
                k0Var.m(false);
            }
            qVar.f362211e.f236675a = 0L;
            qVar.f362214h = 0L;
            qVar.f362213g = true;
        }
        this.M = s();
        return i16;
    }

    @Override // t8.j0
    public void b(Format format) {
        this.f362241u.post(this.f362239s);
    }

    @Override // t8.c0
    public long c(long j16) {
        boolean z16;
        long jA;
        if (!this.f362243w.b()) {
            j16 = 0;
        }
        this.K = j16;
        this.C = false;
        if (!t()) {
            int length = this.f362244x.length;
            int i16 = 0;
            while (true) {
                z16 = true;
                if (i16 >= length) {
                    break;
                }
                k0 k0Var = this.f362244x[i16];
                k0Var.n();
                if (!k0Var.e(j16, true, false) && (this.H[i16] || !this.I)) {
                    break;
                }
                h0 h0Var = k0Var.f362176c;
                synchronized (h0Var) {
                    int i17 = h0Var.f362156l;
                    jA = i17 == 0 ? -1L : h0Var.a(i17);
                }
                k0Var.f(jA);
                i16++;
            }
            z16 = false;
            if (z16) {
                return j16;
            }
        }
        this.L = j16;
        this.N = false;
        h9.i0 i0Var = this.f362236p;
        if (i0Var.a()) {
            i0Var.f259973b.b(false);
        } else {
            for (k0 k0Var2 : this.f362244x) {
                k0Var2.m(false);
            }
        }
        return j16;
    }

    @Override // h9.c0
    public void d(h9.e0 e0Var, long j16, long j17, boolean z16) {
        q qVar = (q) e0Var;
        if (z16) {
            return;
        }
        if (this.f362226J == -1) {
            this.f362226J = qVar.f362215i;
        }
        for (k0 k0Var : this.f362244x) {
            k0Var.m(false);
        }
        if (this.D > 0) {
            this.f362242v.d(this);
        }
    }

    @Override // t8.c0
    public long e() {
        if (!this.C) {
            return -9223372036854775807L;
        }
        this.C = false;
        return this.K;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00a2  */
    @Override // t8.c0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long f(g9.m[] r7, boolean[] r8, t8.l0[] r9, boolean[] r10, long r11) {
        /*
            Method dump skipped, instructions count: 235
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: t8.u.f(g9.m[], boolean[], t8.l0[], boolean[], long):long");
    }

    @Override // h9.f0
    public void g() {
        r rVar = this.f362237q;
        g8.e eVar = rVar.f362223c;
        if (eVar != null) {
            eVar.release();
            rVar.f362223c = null;
        }
        for (k0 k0Var : this.f362244x) {
            k0Var.m(false);
        }
    }

    @Override // t8.n0
    public boolean h(long j16) {
        boolean z16 = false;
        if (this.N || (this.A && this.D == 0)) {
            return false;
        }
        j9.g gVar = this.f362238r;
        synchronized (gVar) {
            if (!gVar.f278593a) {
                gVar.f278593a = true;
                gVar.notifyAll();
                z16 = true;
            }
        }
        if (this.f362236p.a()) {
            return z16;
        }
        u();
        return true;
    }

    @Override // g8.g
    public void i() {
        this.f362246z = true;
        this.f362241u.post(this.f362239s);
    }

    @Override // t8.c0
    public q0 j() {
        return this.E;
    }

    @Override // g8.g
    public g8.o k(int i16, int i17) {
        int length = this.f362244x.length;
        for (int i18 = 0; i18 < length; i18++) {
            if (this.f362245y[i18] == i16) {
                return this.f362244x[i18];
            }
        }
        k0 k0Var = new k0(this.f362233m);
        k0Var.f362185l = this;
        int i19 = length + 1;
        int[] iArrCopyOf = Arrays.copyOf(this.f362245y, i19);
        this.f362245y = iArrCopyOf;
        iArrCopyOf[length] = i16;
        k0[] k0VarArr = (k0[]) Arrays.copyOf(this.f362244x, i19);
        this.f362244x = k0VarArr;
        k0VarArr[length] = k0Var;
        return k0Var;
    }

    @Override // t8.n0
    public long l() {
        long jMin;
        long j16;
        long j17;
        if (this.N) {
            return Long.MIN_VALUE;
        }
        if (t()) {
            return this.L;
        }
        int i16 = 0;
        if (this.I) {
            int length = this.f362244x.length;
            jMin = Database.DictDefaultMatchValue;
            while (i16 < length) {
                if (this.H[i16]) {
                    h0 h0Var = this.f362244x[i16].f362176c;
                    synchronized (h0Var) {
                        j17 = h0Var.f362158n;
                    }
                    jMin = Math.min(jMin, j17);
                }
                i16++;
            }
        } else {
            k0[] k0VarArr = this.f362244x;
            int length2 = k0VarArr.length;
            long jMax = Long.MIN_VALUE;
            while (i16 < length2) {
                h0 h0Var2 = k0VarArr[i16].f362176c;
                synchronized (h0Var2) {
                    j16 = h0Var2.f362158n;
                }
                jMax = Math.max(jMax, j16);
                i16++;
            }
            jMin = jMax;
        }
        return jMin == Long.MIN_VALUE ? this.K : jMin;
    }

    @Override // t8.n0
    public long m() {
        if (this.D == 0) {
            return Long.MIN_VALUE;
        }
        return l();
    }

    @Override // g8.g
    public void n(g8.m mVar) {
        this.f362243w = mVar;
        this.f362241u.post(this.f362239s);
    }

    @Override // h9.c0
    public void o(h9.e0 e0Var, long j16, long j17) {
        long j18;
        q qVar = (q) e0Var;
        if (this.f362226J == -1) {
            this.f362226J = qVar.f362215i;
        }
        this.N = true;
        if (this.F == -9223372036854775807L) {
            long jMax = Long.MIN_VALUE;
            for (k0 k0Var : this.f362244x) {
                h0 h0Var = k0Var.f362176c;
                synchronized (h0Var) {
                    j18 = h0Var.f362158n;
                }
                jMax = Math.max(jMax, j18);
            }
            long j19 = jMax == Long.MIN_VALUE ? 0L : 10000 + jMax;
            this.F = j19;
            ((w) this.f362232i).g(j19, this.f362243w.b());
        }
        this.f362242v.d(this);
    }

    @Override // t8.c0
    public void p() throws IOException {
        this.f362236p.b();
    }

    @Override // t8.c0
    public void q(long j16) {
        int length = this.f362244x.length;
        for (int i16 = 0; i16 < length; i16++) {
            this.f362244x[i16].g(j16, false, this.G[i16]);
        }
    }

    @Override // t8.c0
    public void r(b0 b0Var, long j16) {
        this.f362242v = b0Var;
        j9.g gVar = this.f362238r;
        synchronized (gVar) {
            if (!gVar.f278593a) {
                gVar.f278593a = true;
                gVar.notifyAll();
            }
        }
        u();
    }

    public final int s() {
        int i16 = 0;
        for (k0 k0Var : this.f362244x) {
            h0 h0Var = k0Var.f362176c;
            i16 += h0Var.f362154j + h0Var.f362153i;
        }
        return i16;
    }

    public final boolean t() {
        return this.L != -9223372036854775807L;
    }

    public final void u() {
        g8.m mVar;
        q qVar = new q(this, this.f362227d, this.f362228e, this.f362237q, this.f362238r);
        if (this.A) {
            j9.a.d(t());
            long j16 = this.F;
            if (j16 != -9223372036854775807L && this.L >= j16) {
                this.N = true;
                this.L = -9223372036854775807L;
                return;
            }
            long jC = this.f362243w.c(this.L);
            long j17 = this.L;
            qVar.f362211e.f236675a = jC;
            qVar.f362214h = j17;
            qVar.f362213g = true;
            this.L = -9223372036854775807L;
        }
        this.M = s();
        int i16 = this.f362229f;
        if (i16 == -1) {
            i16 = (this.A && this.f362226J == -1 && ((mVar = this.f362243w) == null || mVar.g() == -9223372036854775807L)) ? 6 : 3;
        }
        this.f362236p.d(qVar, this, i16);
    }
}
