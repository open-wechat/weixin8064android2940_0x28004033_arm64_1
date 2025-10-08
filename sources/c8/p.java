package c8;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import com.google.android.exoplayer2.Format;
import java.io.IOException;
import t8.n0;

/* loaded from: classes15.dex */
public final class p implements Handler.Callback, t8.b0, t8.d0 {
    public boolean A;
    public boolean B;
    public int C = 1;
    public int D;
    public int E;
    public int F;
    public long G;
    public int H;
    public n I;

    /* renamed from: J, reason: collision with root package name */
    public long f20584J;
    public l K;
    public l L;
    public l M;
    public l0 N;

    /* renamed from: d, reason: collision with root package name */
    public final b0[] f20585d;

    /* renamed from: e, reason: collision with root package name */
    public final c0[] f20586e;

    /* renamed from: f, reason: collision with root package name */
    public final g9.o f20587f;

    /* renamed from: g, reason: collision with root package name */
    public final u f20588g;

    /* renamed from: h, reason: collision with root package name */
    public final j9.y f20589h;

    /* renamed from: i, reason: collision with root package name */
    public final Handler f20590i;

    /* renamed from: m, reason: collision with root package name */
    public final HandlerThread f20591m;

    /* renamed from: n, reason: collision with root package name */
    public final Handler f20592n;

    /* renamed from: o, reason: collision with root package name */
    public final i f20593o;

    /* renamed from: p, reason: collision with root package name */
    public final k0 f20594p;

    /* renamed from: q, reason: collision with root package name */
    public final j0 f20595q;

    /* renamed from: r, reason: collision with root package name */
    public final w f20596r;

    /* renamed from: s, reason: collision with root package name */
    public m f20597s;

    /* renamed from: t, reason: collision with root package name */
    public y f20598t;

    /* renamed from: u, reason: collision with root package name */
    public b0 f20599u;

    /* renamed from: v, reason: collision with root package name */
    public j9.j f20600v;

    /* renamed from: w, reason: collision with root package name */
    public t8.f0 f20601w;

    /* renamed from: x, reason: collision with root package name */
    public b0[] f20602x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f20603y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f20604z;

    public p(b0[] b0VarArr, g9.o oVar, u uVar, boolean z16, int i16, Handler handler, m mVar, i iVar) {
        this.f20585d = b0VarArr;
        this.f20587f = oVar;
        this.f20588g = uVar;
        this.f20604z = z16;
        this.D = i16;
        this.f20592n = handler;
        this.f20597s = mVar;
        this.f20593o = iVar;
        this.f20586e = new c0[b0VarArr.length];
        for (int i17 = 0; i17 < b0VarArr.length; i17++) {
            b0 b0Var = b0VarArr[i17];
            ((a) b0Var).f20480f = i17;
            c0[] c0VarArr = this.f20586e;
            a aVar = (a) b0Var;
            aVar.getClass();
            c0VarArr[i17] = aVar;
        }
        this.f20589h = new j9.y();
        this.f20602x = new b0[0];
        this.f20594p = new k0();
        this.f20595q = new j0();
        this.f20596r = new w();
        oVar.getClass();
        this.f20598t = y.f20619d;
        HandlerThread handlerThread = new HandlerThread("ExoPlayerImplInternal:Handler", -16);
        this.f20591m = handlerThread;
        handlerThread.start();
        this.f20590i = new Handler(handlerThread.getLooper(), this);
    }

    public final void A(n nVar) {
        int i16;
        long j16;
        if (this.N == null) {
            this.H++;
            this.I = nVar;
            return;
        }
        Pair pairX = x(nVar);
        if (pairX == null) {
            m mVar = new m(0, 0L);
            this.f20597s = mVar;
            this.f20592n.obtainMessage(4, 1, 0, mVar).sendToTarget();
            this.f20597s = new m(0, -9223372036854775807L);
            J(4);
            v(false);
            return;
        }
        int i17 = nVar.f20579c == -9223372036854775807L ? 1 : 0;
        int iIntValue = ((Integer) pairX.first).intValue();
        long jLongValue = ((Long) pairX.second).longValue();
        t8.e0 e0VarG = this.f20596r.g(iIntValue, jLongValue);
        if (e0VarG.a()) {
            i16 = 1;
            j16 = 0;
        } else {
            i16 = i17;
            j16 = jLongValue;
        }
        try {
            if (e0VarG.equals(this.f20597s.f20572a) && j16 / 1000 == this.f20597s.f20575d / 1000) {
                return;
            }
            long jB = B(e0VarG, j16);
            int i18 = i16 | (j16 == jB ? 0 : 1);
            m mVar2 = new m(e0VarG, jB, jLongValue);
            this.f20597s = mVar2;
            this.f20592n.obtainMessage(4, i18, 0, mVar2).sendToTarget();
        } finally {
            m mVar3 = new m(e0VarG, j16, jLongValue);
            this.f20597s = mVar3;
            this.f20592n.obtainMessage(4, i16, 0, mVar3).sendToTarget();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long B(t8.e0 r10, long r11) throws c8.e {
        /*
            r9 = this;
            r9.M()
            r0 = 0
            r9.A = r0
            r1 = 2
            r9.J(r1)
            c8.l r2 = r9.M
            r3 = 0
            if (r2 != 0) goto L18
            c8.l r10 = r9.K
            if (r10 == 0) goto L16
            r10.b()
        L16:
            r4 = r3
            goto L58
        L18:
            r4 = r3
        L19:
            if (r2 == 0) goto L58
            if (r4 != 0) goto L52
            c8.v r5 = r2.f20560g
            t8.e0 r5 = r5.f20608a
            boolean r5 = r10.equals(r5)
            if (r5 == 0) goto L4d
            boolean r5 = r2.f20561h
            if (r5 == 0) goto L4d
            c8.l0 r5 = r9.N
            c8.v r6 = r2.f20560g
            t8.e0 r6 = r6.f20608a
            int r6 = r6.f362130a
            c8.j0 r7 = r9.f20595q
            r5.d(r6, r7)
            int r5 = r7.a(r11)
            r6 = -1
            if (r5 == r6) goto L4b
            long[] r6 = r7.f20519f
            r5 = r6[r5]
            c8.v r7 = r2.f20560g
            long r7 = r7.f20610c
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 != 0) goto L4d
        L4b:
            r5 = 1
            goto L4e
        L4d:
            r5 = r0
        L4e:
            if (r5 == 0) goto L52
            r4 = r2
            goto L55
        L52:
            r2.b()
        L55:
            c8.l r2 = r2.f20563j
            goto L19
        L58:
            c8.l r10 = r9.M
            if (r10 != r4) goto L60
            c8.l r2 = r9.L
            if (r10 == r2) goto L7a
        L60:
            c8.b0[] r10 = r9.f20602x
            int r2 = r10.length
            r5 = r0
        L64:
            if (r5 >= r2) goto L70
            r6 = r10[r5]
            c8.a r6 = (c8.a) r6
            r6.k()
            int r5 = r5 + 1
            goto L64
        L70:
            c8.b0[] r10 = new c8.b0[r0]
            r9.f20602x = r10
            r9.f20600v = r3
            r9.f20599u = r3
            r9.M = r3
        L7a:
            if (r4 == 0) goto L99
            r4.f20563j = r3
            r9.K = r4
            r9.L = r4
            r9.H(r4)
            c8.l r10 = r9.M
            boolean r0 = r10.f20562i
            if (r0 == 0) goto L92
            t8.c0 r10 = r10.f20554a
            long r10 = r10.c(r11)
            r11 = r10
        L92:
            r9.w(r11)
            r9.m()
            goto La2
        L99:
            r9.K = r3
            r9.L = r3
            r9.M = r3
            r9.w(r11)
        La2:
            android.os.Handler r10 = r9.f20590i
            r10.sendEmptyMessage(r1)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: c8.p.B(t8.e0, long):long");
    }

    public final void D(h[] hVarArr) {
        try {
            for (h hVar : hVarArr) {
                hVar.f20500a.b(hVar.f20501b, hVar.f20502c);
            }
            int i16 = this.C;
            if (i16 == 3 || i16 == 2) {
                this.f20590i.sendEmptyMessage(2);
            }
            synchronized (this) {
                this.F++;
                notifyAll();
            }
        } catch (Throwable th6) {
            synchronized (this) {
                this.F++;
                notifyAll();
                throw th6;
            }
        }
    }

    public final void E(boolean z16) {
        if (this.B != z16) {
            this.B = z16;
            this.f20592n.obtainMessage(2, z16 ? 1 : 0, 0).sendToTarget();
        }
    }

    public final void F(boolean z16) {
        this.A = false;
        this.f20604z = z16;
        if (!z16) {
            M();
            N();
            return;
        }
        int i16 = this.C;
        Handler handler = this.f20590i;
        if (i16 == 3) {
            K();
            handler.sendEmptyMessage(2);
        } else if (i16 == 2) {
            handler.sendEmptyMessage(2);
        }
    }

    public final void G(y yVar) {
        j9.j jVar = this.f20600v;
        if (jVar != null) {
            yVar = jVar.a(yVar);
        } else {
            this.f20589h.a(yVar);
        }
        this.f20598t = yVar;
        this.f20592n.obtainMessage(7, yVar).sendToTarget();
    }

    public final void H(l lVar) throws e {
        if (this.M == lVar) {
            return;
        }
        b0[] b0VarArr = this.f20585d;
        boolean[] zArr = new boolean[b0VarArr.length];
        int i16 = 0;
        for (int i17 = 0; i17 < b0VarArr.length; i17++) {
            b0 b0Var = b0VarArr[i17];
            a aVar = (a) b0Var;
            boolean z16 = aVar.f20481g != 0;
            zArr[i17] = z16;
            g9.m mVar = lVar.f20564k.f236834b.f236831b[i17];
            if (mVar != null) {
                i16++;
            }
            if (z16 && (mVar == null || (aVar.f20485n && aVar.f20482h == this.M.f20557d[i17]))) {
                if (b0Var == this.f20599u) {
                    j9.j jVar = this.f20600v;
                    j9.y yVar = this.f20589h;
                    yVar.getClass();
                    yVar.b(jVar.e());
                    yVar.f278644g = jVar.d();
                    this.f20600v = null;
                    this.f20599u = null;
                }
                g(b0Var);
                ((a) b0Var).k();
            }
        }
        this.M = lVar;
        this.f20592n.obtainMessage(3, lVar.f20564k).sendToTarget();
        e(zArr, i16);
    }

    public final void I(int i16) {
        l lVar;
        l lVar2;
        this.D = i16;
        this.f20596r.f20618d = i16;
        l lVar3 = this.M;
        if (lVar3 == null) {
            lVar3 = this.K;
        }
        if (lVar3 == null) {
            return;
        }
        while (true) {
            int iB = this.N.b(lVar3.f20560g.f20608a.f362130a, this.f20595q, this.f20594p, i16);
            while (true) {
                lVar = lVar3.f20563j;
                if (lVar == null || lVar3.f20560g.f20613f) {
                    break;
                } else {
                    lVar3 = lVar;
                }
            }
            if (iB == -1 || lVar == null || lVar.f20560g.f20608a.f362130a != iB) {
                break;
            } else {
                lVar3 = lVar;
            }
        }
        int i17 = this.K.f20556c;
        l lVar4 = this.L;
        int i18 = lVar4 != null ? lVar4.f20556c : -1;
        if (lVar != null) {
            while (lVar != null) {
                lVar.b();
                lVar = lVar.f20563j;
            }
            lVar3.f20563j = null;
        }
        w wVar = this.f20596r;
        v vVar = lVar3.f20560g;
        wVar.getClass();
        lVar3.f20560g = wVar.d(vVar, vVar.f20608a);
        int i19 = lVar3.f20556c;
        if (!(i17 <= i19)) {
            this.K = lVar3;
        }
        if ((i18 != -1 && i18 <= i19) || (lVar2 = this.M) == null) {
            return;
        }
        t8.e0 e0Var = lVar2.f20560g.f20608a;
        this.f20597s = new m(e0Var, B(e0Var, this.f20597s.f20575d), this.f20597s.f20574c);
    }

    public final void J(int i16) {
        if (this.C != i16) {
            this.C = i16;
            this.f20592n.obtainMessage(1, i16, 0).sendToTarget();
        }
    }

    public final void K() {
        this.A = false;
        j9.y yVar = this.f20589h;
        if (!yVar.f278641d) {
            yVar.f278643f = SystemClock.elapsedRealtime();
            yVar.f278641d = true;
        }
        for (b0 b0Var : this.f20602x) {
            a aVar = (a) b0Var;
            j9.a.d(aVar.f20481g == 1);
            aVar.f20481g = 2;
            aVar.r();
        }
    }

    public final void L() {
        v(true);
        ((c) this.f20588g).a(true);
        J(1);
    }

    public final void M() {
        j9.y yVar = this.f20589h;
        if (yVar.f278641d) {
            yVar.b(yVar.e());
            yVar.f278641d = false;
        }
        for (b0 b0Var : this.f20602x) {
            g(b0Var);
        }
    }

    public final void N() {
        l lVar = this.M;
        if (lVar == null) {
            return;
        }
        long jE = lVar.f20554a.e();
        if (jE != -9223372036854775807L) {
            w(jE);
        } else {
            b0 b0Var = this.f20599u;
            if (b0Var == null || b0Var.h()) {
                this.f20584J = this.f20589h.e();
            } else {
                long jE2 = this.f20600v.e();
                this.f20584J = jE2;
                this.f20589h.b(jE2);
            }
            jE = this.f20584J - this.M.a();
        }
        this.f20597s.f20575d = jE;
        this.G = SystemClock.elapsedRealtime() * 1000;
        long jL = this.f20602x.length == 0 ? Long.MIN_VALUE : this.M.f20554a.l();
        m mVar = this.f20597s;
        if (jL == Long.MIN_VALUE) {
            jL = this.M.f20560g.f20612e;
        }
        mVar.f20576e = jL;
    }

    @Override // t8.d0
    public void a(l0 l0Var, Object obj) {
        this.f20590i.obtainMessage(7, Pair.create(l0Var, obj)).sendToTarget();
    }

    @Override // t8.b0
    public void b(t8.c0 c0Var) {
        this.f20590i.obtainMessage(8, c0Var).sendToTarget();
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x022c A[LOOP:2: B:123:0x022c->B:127:0x023c, LOOP_START] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0433  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x018d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c() throws c8.e {
        /*
            Method dump skipped, instructions count: 1198
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: c8.p.c():void");
    }

    @Override // t8.m0
    public void d(n0 n0Var) {
        this.f20590i.obtainMessage(9, (t8.c0) n0Var).sendToTarget();
    }

    public final void e(boolean[] zArr, int i16) throws e {
        int i17;
        this.f20602x = new b0[i16];
        int i18 = 0;
        int i19 = 0;
        while (true) {
            b0[] b0VarArr = this.f20585d;
            if (i18 >= b0VarArr.length) {
                return;
            }
            b0 b0Var = b0VarArr[i18];
            g9.p pVar = this.M.f20564k;
            g9.m mVar = pVar.f236834b.f236831b[i18];
            if (mVar != null) {
                int i26 = i19 + 1;
                this.f20602x[i19] = b0Var;
                a aVar = (a) b0Var;
                if (aVar.f20481g == 0) {
                    d0 d0Var = pVar.f236836d[i18];
                    boolean z16 = this.f20604z && this.C == 3;
                    boolean z17 = !zArr[i18] && z16;
                    g9.e eVar = (g9.e) mVar;
                    int length = eVar.f236812c.length;
                    Format[] formatArr = new Format[length];
                    for (int i27 = 0; i27 < length; i27++) {
                        formatArr[i27] = eVar.f236813d[i27];
                    }
                    l lVar = this.M;
                    t8.l0 l0Var = lVar.f20557d[i18];
                    long j16 = this.f20584J;
                    i17 = i18;
                    long jA = lVar.a();
                    j9.a.d(aVar.f20481g == 0);
                    aVar.f20479e = d0Var;
                    aVar.f20481g = 1;
                    aVar.o(z17);
                    j9.a.d(!aVar.f20485n);
                    aVar.f20482h = l0Var;
                    aVar.f20484m = false;
                    aVar.f20483i = jA;
                    aVar.u(formatArr, jA);
                    aVar.p(j16, z17);
                    j9.j jVarJ = b0Var.j();
                    if (jVarJ != null) {
                        if (this.f20600v != null) {
                            throw new e(2, null, new IllegalStateException("Multiple renderer media clocks enabled."), -1);
                        }
                        this.f20600v = jVarJ;
                        this.f20599u = b0Var;
                        jVarJ.a(this.f20598t);
                    }
                    if (z16) {
                        j9.a.d(aVar.f20481g == 1);
                        aVar.f20481g = 2;
                        aVar.r();
                    }
                } else {
                    i17 = i18;
                }
                i19 = i26;
            } else {
                i17 = i18;
            }
            i18 = i17 + 1;
        }
    }

    public final void g(b0 b0Var) {
        if (((a) b0Var).f20481g == 2) {
            a aVar = (a) b0Var;
            j9.a.d(aVar.f20481g == 2);
            aVar.f20481g = 1;
            aVar.t();
        }
    }

    public final void h(t8.c0 c0Var) throws e {
        l lVar = this.K;
        if (lVar == null || lVar.f20554a != c0Var) {
            return;
        }
        lVar.f20561h = true;
        lVar.c();
        long jD = lVar.d(lVar.f20560g.f20609b, false, new boolean[lVar.f20565l.length]);
        v vVar = lVar.f20560g;
        lVar.f20560g = new v(vVar.f20608a, jD, vVar.f20610c, vVar.f20611d, vVar.f20612e, vVar.f20613f, vVar.f20614g);
        if (this.M == null) {
            l lVar2 = this.K;
            this.L = lVar2;
            w(lVar2.f20560g.f20609b);
            H(this.L);
        }
        m();
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        Handler handler = this.f20592n;
        try {
            switch (message.what) {
                case 0:
                    r((t8.f0) message.obj, message.arg1 != 0);
                    return true;
                case 1:
                    F(message.arg1 != 0);
                    return true;
                case 2:
                    c();
                    return true;
                case 3:
                    A((n) message.obj);
                    return true;
                case 4:
                    G((y) message.obj);
                    return true;
                case 5:
                    L();
                    return true;
                case 6:
                    t();
                    return true;
                case 7:
                    j((Pair) message.obj);
                    return true;
                case 8:
                    h((t8.c0) message.obj);
                    return true;
                case 9:
                    t8.c0 c0Var = (t8.c0) message.obj;
                    l lVar = this.K;
                    if (lVar != null && lVar.f20554a == c0Var) {
                        m();
                    }
                    return true;
                case 10:
                    u();
                    return true;
                case 11:
                    D((h[]) message.obj);
                    return true;
                case 12:
                    I(message.arg1);
                    return true;
                default:
                    return false;
            }
        } catch (e e16) {
            handler.obtainMessage(8, e16).sendToTarget();
            L();
            return true;
        } catch (IOException e17) {
            handler.obtainMessage(8, new e(0, null, e17, -1)).sendToTarget();
            L();
            return true;
        } catch (RuntimeException e18) {
            handler.obtainMessage(8, new e(2, null, e18, -1)).sendToTarget();
            L();
            return true;
        }
    }

    public final void i(Object obj, int i16) {
        this.f20597s = new m(0, 0L);
        p(obj, i16);
        this.f20597s = new m(0, -9223372036854775807L);
        J(4);
        v(false);
    }

    public final void j(Pair pair) {
        l lVar;
        l lVar2;
        Object obj;
        Object obj2;
        long j16;
        l0 l0Var = this.N;
        l0 l0Var2 = (l0) pair.first;
        this.N = l0Var2;
        this.f20596r.f20617c = l0Var2;
        Object obj3 = pair.second;
        if (l0Var == null) {
            if (this.H > 0) {
                Pair pairX = x(this.I);
                int i16 = this.H;
                this.H = 0;
                this.I = null;
                if (pairX == null) {
                    i(obj3, i16);
                    return;
                }
                int iIntValue = ((Integer) pairX.first).intValue();
                long jLongValue = ((Long) pairX.second).longValue();
                t8.e0 e0VarG = this.f20596r.g(iIntValue, jLongValue);
                this.f20597s = new m(e0VarG, e0VarG.a() ? 0L : jLongValue, jLongValue);
                p(obj3, i16);
                return;
            }
            if (this.f20597s.f20573b != -9223372036854775807L) {
                p(obj3, 0);
                return;
            }
            if (l0Var2.k()) {
                i(obj3, 0);
                return;
            }
            Pair pairG = this.N.g(this.f20594p, this.f20595q, 0, -9223372036854775807L, 0L);
            int iIntValue2 = ((Integer) pairG.first).intValue();
            long jLongValue2 = ((Long) pairG.second).longValue();
            t8.e0 e0VarG2 = this.f20596r.g(iIntValue2, jLongValue2);
            this.f20597s = new m(e0VarG2, e0VarG2.a() ? 0L : jLongValue2, jLongValue2);
            p(obj3, 0);
            return;
        }
        int i17 = this.f20597s.f20572a.f362130a;
        l lVar3 = this.M;
        if (lVar3 == null) {
            lVar3 = this.K;
        }
        if (lVar3 == null && i17 >= l0Var.f()) {
            p(obj3, 0);
            return;
        }
        int iA = this.N.a(lVar3 == null ? l0Var.e(i17, this.f20595q, true).f20515b : lVar3.f20555b);
        if (iA == -1) {
            int iY = y(i17, l0Var, this.N);
            if (iY == -1) {
                i(obj3, 0);
                return;
            }
            Pair pairG2 = this.N.g(this.f20594p, this.f20595q, this.N.e(iY, this.f20595q, false).f20516c, -9223372036854775807L, 0L);
            int iIntValue3 = ((Integer) pairG2.first).intValue();
            long jLongValue3 = ((Long) pairG2.second).longValue();
            this.N.e(iIntValue3, this.f20595q, true);
            if (lVar3 != null) {
                Object obj4 = this.f20595q.f20515b;
                v vVar = lVar3.f20560g;
                t8.e0 e0Var = vVar.f20608a;
                l lVar4 = lVar3;
                lVar4.f20560g = new v(e0Var.f362130a == -1 ? e0Var : new t8.e0(-1, e0Var.f362131b, e0Var.f362132c), vVar.f20609b, vVar.f20610c, vVar.f20611d, vVar.f20612e, vVar.f20613f, vVar.f20614g);
                while (true) {
                    lVar4 = lVar4.f20563j;
                    if (lVar4 == null) {
                        break;
                    }
                    if (lVar4.f20555b.equals(obj4)) {
                        w wVar = this.f20596r;
                        v vVar2 = lVar4.f20560g;
                        wVar.getClass();
                        t8.e0 e0Var2 = vVar2.f20608a;
                        if (e0Var2.f362130a != iIntValue3) {
                            e0Var2 = new t8.e0(iIntValue3, e0Var2.f362131b, e0Var2.f362132c);
                        }
                        lVar4.f20560g = wVar.d(vVar2, e0Var2);
                        obj = obj3;
                        obj2 = obj4;
                        j16 = jLongValue3;
                    } else {
                        v vVar3 = lVar4.f20560g;
                        t8.e0 e0Var3 = vVar3.f20608a;
                        obj = obj3;
                        obj2 = obj4;
                        j16 = jLongValue3;
                        lVar4.f20560g = new v(e0Var3.f362130a == -1 ? e0Var3 : new t8.e0(-1, e0Var3.f362131b, e0Var3.f362132c), vVar3.f20609b, vVar3.f20610c, vVar3.f20611d, vVar3.f20612e, vVar3.f20613f, vVar3.f20614g);
                    }
                    obj3 = obj;
                    obj4 = obj2;
                    jLongValue3 = j16;
                }
            }
            Object obj5 = obj3;
            t8.e0 e0Var4 = new t8.e0(iIntValue3, -1, -1);
            this.f20597s = new m(e0Var4, B(e0Var4, jLongValue3));
            p(obj5, 0);
            return;
        }
        if (iA != i17) {
            m mVar = this.f20597s;
            t8.e0 e0Var5 = mVar.f20572a;
            m mVar2 = new m(e0Var5.f362130a == iA ? e0Var5 : new t8.e0(iA, e0Var5.f362131b, e0Var5.f362132c), mVar.f20573b, mVar.f20574c);
            mVar2.f20575d = mVar.f20575d;
            mVar2.f20576e = mVar.f20576e;
            this.f20597s = mVar2;
        }
        if (this.f20597s.f20572a.a()) {
            t8.e0 e0VarG3 = this.f20596r.g(iA, this.f20597s.f20574c);
            if (!e0VarG3.a() || e0VarG3.f362132c != this.f20597s.f20572a.f362132c) {
                this.f20597s = new m(e0VarG3, B(e0VarG3, this.f20597s.f20574c), e0VarG3.a() ? this.f20597s.f20574c : -9223372036854775807L);
                p(obj3, 0);
                return;
            }
        }
        if (lVar3 == null) {
            p(obj3, 0);
            return;
        }
        while (true) {
            v vVar4 = lVar3.f20560g;
            w wVar2 = this.f20596r;
            wVar2.getClass();
            t8.e0 e0Var6 = vVar4.f20608a;
            if (e0Var6.f362130a != iA) {
                e0Var6 = new t8.e0(iA, e0Var6.f362131b, e0Var6.f362132c);
            }
            v vVarD = wVar2.d(vVar4, e0Var6);
            lVar3.f20560g = vVarD;
            if (vVarD.f20613f || (lVar2 = lVar3.f20563j) == null) {
                break;
            } else {
                lVar3 = lVar2;
            }
        }
        while (true) {
            lVar = lVar3.f20563j;
            if (lVar == null) {
                break;
            }
            iA = this.N.b(iA, this.f20595q, this.f20594p, this.D);
            if (iA == -1 || !lVar.f20555b.equals(this.N.e(iA, this.f20595q, true).f20515b)) {
                break;
            }
            do {
                lVar3 = lVar;
                v vVar5 = lVar3.f20560g;
                w wVar3 = this.f20596r;
                wVar3.getClass();
                t8.e0 e0Var7 = vVar5.f20608a;
                if (e0Var7.f362130a != iA) {
                    e0Var7 = new t8.e0(iA, e0Var7.f362131b, e0Var7.f362132c);
                }
                v vVarD2 = wVar3.d(vVar5, e0Var7);
                lVar3.f20560g = vVarD2;
                if (!vVarD2.f20613f) {
                    lVar = lVar3.f20563j;
                }
            } while (lVar != null);
        }
        l lVar5 = this.L;
        if (lVar5 != null && lVar5.f20556c < lVar.f20556c) {
            this.K = lVar3;
            lVar3.f20563j = null;
            while (lVar != null) {
                lVar.b();
                lVar = lVar.f20563j;
            }
        } else {
            this.f20597s = new m(this.M.f20560g.f20608a, B(this.M.f20560g.f20608a, this.f20597s.f20575d), this.f20597s.f20574c);
        }
        p(obj3, 0);
    }

    public final boolean k(long j16) {
        l lVar;
        return j16 == -9223372036854775807L || this.f20597s.f20575d < j16 || ((lVar = this.M.f20563j) != null && (lVar.f20561h || lVar.f20560g.f20608a.a()));
    }

    public final void m() {
        int i16;
        l lVar = this.K;
        long j16 = this.f20584J;
        long jM = !lVar.f20561h ? 0L : lVar.f20554a.m();
        boolean z16 = false;
        if (jM != Long.MIN_VALUE) {
            long jA = jM - (j16 - lVar.a());
            c cVar = (c) lVar.f20568o;
            char c16 = jA > cVar.f20490c ? (char) 0 : jA < cVar.f20489b ? (char) 2 : (char) 1;
            h9.o oVar = cVar.f20488a;
            synchronized (oVar) {
                i16 = oVar.f260001e * oVar.f259998b;
            }
            boolean z17 = i16 >= cVar.f20493f;
            boolean z18 = cVar.f20494g;
            if (c16 == 2 || (c16 == 1 && z18 && !z17)) {
                z16 = true;
            }
            cVar.f20494g = z16;
        }
        E(z16);
        if (z16) {
            l lVar2 = this.K;
            lVar2.f20554a.h(this.f20584J - lVar2.a());
        }
    }

    public final void o() {
        l lVar = this.K;
        if (lVar == null || lVar.f20561h) {
            return;
        }
        l lVar2 = this.L;
        if (lVar2 == null || lVar2.f20563j == lVar) {
            for (b0 b0Var : this.f20602x) {
                if (!((a) b0Var).f20484m) {
                    return;
                }
            }
            this.K.f20554a.p();
        }
    }

    public final void p(Object obj, int i16) {
        this.f20592n.obtainMessage(6, new o(this.N, obj, this.f20597s, i16)).sendToTarget();
    }

    public final void r(t8.f0 f0Var, boolean z16) {
        this.f20592n.sendEmptyMessage(0);
        v(true);
        ((c) this.f20588g).a(false);
        if (z16) {
            this.f20597s = new m(0, -9223372036854775807L);
        } else {
            m mVar = this.f20597s;
            this.f20597s = new m(mVar.f20572a, mVar.f20575d, this.f20597s.f20574c);
        }
        this.f20601w = f0Var;
        if (f0Var != null) {
            f0Var.c(this.f20593o, true, this);
        }
        J(2);
        this.f20590i.sendEmptyMessage(2);
    }

    public final void t() {
        v(true);
        ((c) this.f20588g).a(true);
        J(1);
        synchronized (this) {
            this.f20603y = true;
            notifyAll();
        }
    }

    public final void u() throws e {
        l lVar = this.M;
        if (lVar == null) {
            return;
        }
        boolean z16 = true;
        while (lVar != null && lVar.f20561h) {
            if (lVar.c()) {
                if (z16) {
                    l lVar2 = this.L;
                    l lVar3 = this.M;
                    boolean z17 = lVar2 != lVar3;
                    for (l lVar4 = lVar3.f20563j; lVar4 != null; lVar4 = lVar4.f20563j) {
                        lVar4.b();
                    }
                    l lVar5 = this.M;
                    lVar5.f20563j = null;
                    this.K = lVar5;
                    this.L = lVar5;
                    boolean[] zArr = new boolean[this.f20585d.length];
                    long jD = lVar5.d(this.f20597s.f20575d, z17, zArr);
                    if (jD != this.f20597s.f20575d) {
                        this.f20597s.f20575d = jD;
                        w(jD);
                    }
                    boolean[] zArr2 = new boolean[this.f20585d.length];
                    int i16 = 0;
                    int i17 = 0;
                    while (true) {
                        b0[] b0VarArr = this.f20585d;
                        if (i16 >= b0VarArr.length) {
                            break;
                        }
                        b0 b0Var = b0VarArr[i16];
                        a aVar = (a) b0Var;
                        boolean z18 = aVar.f20481g != 0;
                        zArr2[i16] = z18;
                        t8.l0 l0Var = this.M.f20557d[i16];
                        if (l0Var != null) {
                            i17++;
                        }
                        if (z18) {
                            if (l0Var != aVar.f20482h) {
                                if (b0Var == this.f20599u) {
                                    if (l0Var == null) {
                                        j9.y yVar = this.f20589h;
                                        j9.j jVar = this.f20600v;
                                        yVar.getClass();
                                        yVar.b(jVar.e());
                                        yVar.f278644g = jVar.d();
                                    }
                                    this.f20600v = null;
                                    this.f20599u = null;
                                }
                                g(b0Var);
                                aVar.k();
                            } else if (zArr[i16]) {
                                long j16 = this.f20584J;
                                aVar.f20485n = false;
                                aVar.f20484m = false;
                                aVar.p(j16, false);
                            }
                        }
                        i16++;
                    }
                    this.f20592n.obtainMessage(3, lVar.f20564k).sendToTarget();
                    e(zArr2, i17);
                } else {
                    this.K = lVar;
                    for (l lVar6 = lVar.f20563j; lVar6 != null; lVar6 = lVar6.f20563j) {
                        lVar6.b();
                    }
                    l lVar7 = this.K;
                    lVar7.f20563j = null;
                    if (lVar7.f20561h) {
                        long jMax = Math.max(lVar7.f20560g.f20609b, this.f20584J - lVar7.a());
                        l lVar8 = this.K;
                        lVar8.d(jMax, false, new boolean[lVar8.f20565l.length]);
                    }
                }
                m();
                N();
                this.f20590i.sendEmptyMessage(2);
                return;
            }
            if (lVar == this.L) {
                z16 = false;
            }
            lVar = lVar.f20563j;
        }
    }

    public final void v(boolean z16) {
        this.f20590i.removeMessages(2);
        this.A = false;
        j9.y yVar = this.f20589h;
        if (yVar.f278641d) {
            yVar.b(yVar.e());
            yVar.f278641d = false;
        }
        this.f20600v = null;
        this.f20599u = null;
        this.f20584J = 60000000L;
        for (b0 b0Var : this.f20602x) {
            try {
                g(b0Var);
                ((a) b0Var).k();
            } catch (e | RuntimeException unused) {
            }
        }
        this.f20602x = new b0[0];
        l lVar = this.M;
        if (lVar == null) {
            lVar = this.K;
        }
        while (lVar != null) {
            lVar.b();
            lVar = lVar.f20563j;
        }
        this.K = null;
        this.L = null;
        this.M = null;
        E(false);
        if (z16) {
            t8.f0 f0Var = this.f20601w;
            if (f0Var != null) {
                f0Var.e();
                this.f20601w = null;
            }
            this.f20596r.f20617c = null;
            this.N = null;
        }
    }

    public final void w(long j16) {
        l lVar = this.M;
        long jA = j16 + (lVar == null ? 60000000L : lVar.a());
        this.f20584J = jA;
        this.f20589h.b(jA);
        for (b0 b0Var : this.f20602x) {
            long j17 = this.f20584J;
            a aVar = (a) b0Var;
            aVar.f20485n = false;
            aVar.f20484m = false;
            aVar.p(j17, false);
        }
    }

    public final Pair x(n nVar) {
        l0 l0Var = nVar.f20577a;
        if (l0Var.k()) {
            l0Var = this.N;
        }
        try {
            Pair pairG = l0Var.g(this.f20594p, this.f20595q, nVar.f20578b, nVar.f20579c, 0L);
            l0 l0Var2 = this.N;
            if (l0Var2 == l0Var) {
                return pairG;
            }
            int iIntValue = ((Integer) pairG.first).intValue();
            j0 j0Var = this.f20595q;
            int iA = l0Var2.a(l0Var.e(iIntValue, j0Var, true).f20515b);
            if (iA != -1) {
                return Pair.create(Integer.valueOf(iA), pairG.second);
            }
            int iY = y(((Integer) pairG.first).intValue(), l0Var, this.N);
            if (iY == -1) {
                return null;
            }
            return this.N.g(this.f20594p, this.f20595q, this.N.e(iY, j0Var, false).f20516c, -9223372036854775807L, 0L);
        } catch (IndexOutOfBoundsException unused) {
            throw new t(this.N, nVar.f20578b, nVar.f20579c);
        }
    }

    public final int y(int i16, l0 l0Var, l0 l0Var2) {
        int iF = l0Var.f();
        int iA = -1;
        for (int i17 = 0; i17 < iF && iA == -1; i17++) {
            k0 k0Var = this.f20594p;
            int i18 = this.D;
            j0 j0Var = this.f20595q;
            i16 = l0Var.b(i16, j0Var, k0Var, i18);
            if (i16 == -1) {
                break;
            }
            iA = l0Var2.a(l0Var.e(i16, j0Var, true).f20515b);
        }
        return iA;
    }

    public final void z(long j16, long j17) {
        Handler handler = this.f20590i;
        handler.removeMessages(2);
        long jElapsedRealtime = (j16 + j17) - SystemClock.elapsedRealtime();
        if (jElapsedRealtime <= 0) {
            handler.sendEmptyMessage(2);
        } else {
            handler.sendEmptyMessageDelayed(2, jElapsedRealtime);
        }
    }
}
