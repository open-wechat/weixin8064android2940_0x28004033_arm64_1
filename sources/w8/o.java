package w8;

import android.os.Handler;
import android.text.TextUtils;
import com.google.android.exoplayer2.Format;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import h9.c0;
import h9.e0;
import h9.f0;
import h9.i0;
import java.util.Arrays;
import java.util.LinkedList;
import t8.h0;
import t8.j0;
import t8.k0;
import t8.n0;
import t8.p0;
import t8.q0;

/* loaded from: classes15.dex */
public final class o implements c0, f0, n0, g8.g, j0 {
    public int A;
    public boolean B;
    public boolean[] C;
    public boolean[] D;
    public long E;
    public long F;
    public boolean G;
    public boolean H;
    public boolean I;

    /* renamed from: d, reason: collision with root package name */
    public final int f389684d;

    /* renamed from: e, reason: collision with root package name */
    public final n f389685e;

    /* renamed from: f, reason: collision with root package name */
    public final f f389686f;

    /* renamed from: g, reason: collision with root package name */
    public final h9.b f389687g;

    /* renamed from: h, reason: collision with root package name */
    public final Format f389688h;

    /* renamed from: i, reason: collision with root package name */
    public final int f389689i;

    /* renamed from: n, reason: collision with root package name */
    public final t8.h f389691n;

    /* renamed from: u, reason: collision with root package name */
    public boolean f389698u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f389699v;

    /* renamed from: w, reason: collision with root package name */
    public int f389700w;

    /* renamed from: x, reason: collision with root package name */
    public Format f389701x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f389702y;

    /* renamed from: z, reason: collision with root package name */
    public q0 f389703z;

    /* renamed from: m, reason: collision with root package name */
    public final i0 f389690m = new i0("Loader:HlsSampleStreamWrapper");

    /* renamed from: o, reason: collision with root package name */
    public final d f389692o = new d();

    /* renamed from: t, reason: collision with root package name */
    public int[] f389697t = new int[0];

    /* renamed from: s, reason: collision with root package name */
    public k0[] f389696s = new k0[0];

    /* renamed from: p, reason: collision with root package name */
    public final LinkedList f389693p = new LinkedList();

    /* renamed from: q, reason: collision with root package name */
    public final Runnable f389694q = new m(this);

    /* renamed from: r, reason: collision with root package name */
    public final Handler f389695r = new Handler();

    public o(int i16, n nVar, f fVar, h9.b bVar, long j16, Format format, int i17, t8.h hVar) {
        this.f389684d = i16;
        this.f389685e = nVar;
        this.f389686f = fVar;
        this.f389687g = bVar;
        this.f389688h = format;
        this.f389689i = i17;
        this.f389691n = hVar;
        this.E = j16;
        this.F = j16;
    }

    public static Format s(Format format, Format format2) {
        if (format == null) {
            return format2;
        }
        int iC = j9.k.c(format2.f25709i);
        String str = format.f25706f;
        return new Format(format.f25704d, format2.f25708h, format2.f25709i, iC == 1 ? t(str, 1) : iC == 2 ? t(str, 2) : null, format.f25705e, format2.f25710m, format.f25713p, format.f25714q, format2.f25715r, format2.f25716s, format2.f25717t, format2.f25719v, format2.f25718u, format2.f25720w, format2.f25721x, format2.f25722y, format2.f25723z, format2.A, format2.B, format.D, format.E, format2.F, format2.C, format2.f25711n, format2.f25712o, format2.f25707g);
    }

    public static String t(String str, int i16) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split("(\\s*,\\s*)|(\\s*$)");
        StringBuilder sb6 = new StringBuilder();
        for (String str2 : strArrSplit) {
            if (i16 == j9.k.c(j9.k.a(str2))) {
                if (sb6.length() > 0) {
                    sb6.append(",");
                }
                sb6.append(str2);
            }
        }
        if (sb6.length() > 0) {
            return sb6.toString();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    @Override // h9.c0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int a(h9.e0 r23, long r24, long r26, java.io.IOException r28) {
        /*
            r22 = this;
            r0 = r22
            r14 = r28
            r12 = r23
            u8.a r12 = (u8.a) r12
            long r1 = r12.d()
            boolean r3 = r12 instanceof w8.i
            r4 = 1
            r20 = 0
            if (r3 == 0) goto L1d
            r5 = 0
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r1 != 0) goto L1a
            goto L1d
        L1a:
            r1 = r20
            goto L1e
        L1d:
            r1 = r4
        L1e:
            w8.f r2 = r0.f389686f
            if (r1 == 0) goto L6b
            g9.m r1 = r2.f389642q
            t8.p0 r2 = r2.f389631f
            com.google.android.exoplayer2.Format r5 = r12.f371288c
            int r2 = r2.a(r5)
            g9.e r1 = (g9.e) r1
            int r2 = r1.e(r2)
            boolean r5 = r14 instanceof h9.z
            if (r5 == 0) goto L45
            r5 = r14
            h9.z r5 = (h9.z) r5
            int r5 = r5.f260050d
            r6 = 404(0x194, float:5.66E-43)
            if (r5 == r6) goto L43
            r6 = 410(0x19a, float:5.75E-43)
            if (r5 != r6) goto L45
        L43:
            r5 = r4
            goto L47
        L45:
            r5 = r20
        L47:
            if (r5 == 0) goto L65
            r5 = 60000(0xea60, double:2.9644E-319)
            boolean r5 = r1.d(r2, r5)
            r6 = r14
            h9.z r6 = (h9.z) r6
            int r6 = r6.f260050d
            com.google.android.exoplayer2.Format[] r1 = r1.f236813d
            if (r5 == 0) goto L5f
            r1 = r1[r2]
            java.util.Objects.toString(r1)
            goto L67
        L5f:
            r1 = r1[r2]
            java.util.Objects.toString(r1)
            goto L67
        L65:
            r5 = r20
        L67:
            if (r5 == 0) goto L6e
            r1 = r4
            goto L70
        L6b:
            r2.getClass()
        L6e:
            r1 = r20
        L70:
            if (r1 == 0) goto L92
            if (r3 == 0) goto L8f
            java.util.LinkedList r1 = r0.f389693p
            java.lang.Object r2 = r1.removeLast()
            w8.i r2 = (w8.i) r2
            if (r2 != r12) goto L80
            r2 = r4
            goto L82
        L80:
            r2 = r20
        L82:
            j9.a.d(r2)
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L8f
            long r1 = r0.E
            r0.F = r1
        L8f:
            r21 = r4
            goto L94
        L92:
            r21 = r20
        L94:
            t8.h r1 = r0.f389691n
            h9.n r2 = r12.f371286a
            int r3 = r12.f371287b
            int r4 = r0.f389684d
            com.google.android.exoplayer2.Format r5 = r12.f371288c
            int r6 = r12.f371289d
            java.lang.Object r7 = r12.f371290e
            long r8 = r12.f371291f
            long r10 = r12.f371292g
            long r16 = r12.d()
            r12 = r24
            r14 = r26
            r18 = r28
            r19 = r21
            r1.f(r2, r3, r4, r5, r6, r7, r8, r10, r12, r14, r16, r18, r19)
            if (r21 == 0) goto Lca
            boolean r1 = r0.f389699v
            if (r1 != 0) goto Lc1
            long r1 = r0.E
            r0.h(r1)
            goto Lc8
        Lc1:
            w8.n r1 = r0.f389685e
            w8.j r1 = (w8.j) r1
            r1.d(r0)
        Lc8:
            r20 = 2
        Lca:
            return r20
        */
        throw new UnsupportedOperationException("Method not decompiled: w8.o.a(h9.e0, long, long, java.io.IOException):int");
    }

    @Override // t8.j0
    public void b(Format format) {
        this.f389695r.post(this.f389694q);
    }

    @Override // h9.c0
    public void d(e0 e0Var, long j16, long j17, boolean z16) {
        u8.a aVar = (u8.a) e0Var;
        this.f389691n.b(aVar.f371286a, aVar.f371287b, this.f389684d, aVar.f371288c, aVar.f371289d, aVar.f371290e, aVar.f371291f, aVar.f371292g, j16, j17, aVar.d());
        if (z16) {
            return;
        }
        w();
        if (this.f389700w > 0) {
            ((j) this.f389685e).d(this);
        }
    }

    @Override // h9.f0
    public void g() {
        w();
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00bd  */
    @Override // t8.n0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean h(long r36) {
        /*
            Method dump skipped, instructions count: 810
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: w8.o.h(long):boolean");
    }

    @Override // g8.g
    public void i() {
        this.f389698u = true;
        this.f389695r.post(this.f389694q);
    }

    /*  JADX ERROR: NullPointerException in pass: LoopRegionVisitor
        java.lang.NullPointerException
        */
    @Override // t8.n0
    public long l() {
        /*
            r8 = this;
            boolean r0 = r8.I
            if (r0 == 0) goto L7
            r0 = -9223372036854775808
            return r0
        L7:
            boolean r0 = r8.u()
            if (r0 == 0) goto L10
            long r0 = r8.F
            return r0
        L10:
            long r0 = r8.E
            java.util.LinkedList r2 = r8.f389693p
            java.lang.Object r2 = r2.getLast()
            w8.i r2 = (w8.i) r2
            boolean r3 = r2.F
            if (r3 == 0) goto L1f
            goto L38
        L1f:
            java.util.LinkedList r2 = r8.f389693p
            int r2 = r2.size()
            r3 = 1
            if (r2 <= r3) goto L37
            java.util.LinkedList r2 = r8.f389693p
            int r3 = r2.size()
            int r3 = r3 + (-2)
            java.lang.Object r2 = r2.get(r3)
            w8.i r2 = (w8.i) r2
            goto L38
        L37:
            r2 = 0
        L38:
            if (r2 == 0) goto L40
            long r2 = r2.f371292g
            long r0 = java.lang.Math.max(r0, r2)
        L40:
            t8.k0[] r2 = r8.f389696s
            int r3 = r2.length
            r4 = 0
        L44:
            if (r4 >= r3) goto L58
            r5 = r2[r4]
            t8.h0 r5 = r5.f362176c
            monitor-enter(r5)
            long r6 = r5.f362158n     // Catch: java.lang.Throwable -> L55
            monitor-exit(r5)
            long r0 = java.lang.Math.max(r0, r6)
            int r4 = r4 + 1
            goto L44
        L55:
            r0 = move-exception
            monitor-exit(r5)
            throw r0
        L58:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: w8.o.l():long");
    }

    @Override // t8.n0
    public long m() {
        if (u()) {
            return this.F;
        }
        if (this.I) {
            return Long.MIN_VALUE;
        }
        return ((i) this.f389693p.getLast()).f371292g;
    }

    @Override // g8.g
    public void n(g8.m mVar) {
    }

    @Override // h9.c0
    public void o(e0 e0Var, long j16, long j17) {
        u8.a aVar = (u8.a) e0Var;
        f fVar = this.f389686f;
        fVar.getClass();
        if (aVar instanceof c) {
            c cVar = (c) aVar;
            fVar.f389634i = cVar.f371294i;
            fVar.a(cVar.f371286a.f259990a, cVar.f389620l, cVar.f389621m);
        }
        this.f389691n.d(aVar.f371286a, aVar.f371287b, this.f389684d, aVar.f371288c, aVar.f371289d, aVar.f371290e, aVar.f371291f, aVar.f371292g, j16, j17, aVar.d());
        if (this.f389699v) {
            ((j) this.f389685e).d(this);
        } else {
            h(this.E);
        }
    }

    public final boolean u() {
        return this.F != -9223372036854775807L;
    }

    public final void v() {
        if (this.f389702y || this.f389699v || !this.f389698u) {
            return;
        }
        for (k0 k0Var : this.f389696s) {
            if (k0Var.i() == null) {
                return;
            }
        }
        int length = this.f389696s.length;
        int i16 = -1;
        int i17 = 0;
        char c16 = 0;
        while (true) {
            char c17 = 1;
            if (i17 >= length) {
                break;
            }
            String str = this.f389696s[i17].i().f25709i;
            if (j9.k.e(str)) {
                c17 = 3;
            } else if (j9.k.d(str)) {
                c17 = 2;
            } else if (!MimeTypes.BASE_TYPE_TEXT.equals(j9.k.b(str))) {
                c17 = 0;
            }
            if (c17 > c16) {
                i16 = i17;
                c16 = c17;
            } else if (c17 == c16 && i16 != -1) {
                i16 = -1;
            }
            i17++;
        }
        p0 p0Var = this.f389686f.f389631f;
        int i18 = p0Var.f362204a;
        this.A = -1;
        this.C = new boolean[length];
        this.D = new boolean[length];
        p0[] p0VarArr = new p0[length];
        for (int i19 = 0; i19 < length; i19++) {
            Format formatI = this.f389696s[i19].i();
            String str2 = formatI.f25709i;
            boolean z16 = j9.k.e(str2) || j9.k.d(str2);
            this.D[i19] = z16;
            this.B = z16 | this.B;
            if (i19 == i16) {
                Format[] formatArr = new Format[i18];
                for (int i26 = 0; i26 < i18; i26++) {
                    formatArr[i26] = s(p0Var.f362205b[i26], formatI);
                }
                p0VarArr[i19] = new p0(formatArr);
                this.A = i19;
            } else {
                p0VarArr[i19] = new p0(s((c16 == 3 && j9.k.d(formatI.f25709i)) ? this.f389688h : null, formatI));
            }
        }
        this.f389703z = new q0(p0VarArr);
        this.f389699v = true;
        j jVar = (j) this.f389685e;
        int i27 = jVar.f389669p - 1;
        jVar.f389669p = i27;
        if (i27 > 0) {
            return;
        }
        int i28 = 0;
        for (o oVar : jVar.f389671r) {
            i28 += oVar.f389703z.f362218a;
        }
        p0[] p0VarArr2 = new p0[i28];
        int i29 = 0;
        for (o oVar2 : jVar.f389671r) {
            int i36 = oVar2.f389703z.f362218a;
            int i37 = 0;
            while (i37 < i36) {
                p0VarArr2[i29] = oVar2.f389703z.f362219b[i37];
                i37++;
                i29++;
            }
        }
        jVar.f389670q = new q0(p0VarArr2);
        jVar.f389668o.b(jVar);
    }

    public final void w() {
        for (k0 k0Var : this.f389696s) {
            k0Var.m(this.G);
        }
        this.G = false;
    }

    public boolean x(long j16, boolean z16) {
        boolean z17;
        long jA;
        this.E = j16;
        if (!z16 && !u()) {
            int length = this.f389696s.length;
            for (int i16 = 0; i16 < length; i16++) {
                k0 k0Var = this.f389696s[i16];
                k0Var.n();
                if (!k0Var.e(j16, true, false) && (this.D[i16] || !this.B)) {
                    z17 = false;
                    break;
                }
                h0 h0Var = k0Var.f362176c;
                synchronized (h0Var) {
                    int i17 = h0Var.f362156l;
                    if (i17 == 0) {
                        jA = -1;
                    } else {
                        jA = h0Var.a(i17);
                    }
                }
                k0Var.f(jA);
            }
            z17 = true;
            if (z17) {
                return false;
            }
        }
        this.F = j16;
        this.I = false;
        this.f389693p.clear();
        i0 i0Var = this.f389690m;
        if (i0Var.a()) {
            i0Var.f259973b.b(false);
        } else {
            w();
        }
        return true;
    }

    @Override // g8.g
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public k0 k(int i16, int i17) {
        int length = this.f389696s.length;
        for (int i18 = 0; i18 < length; i18++) {
            if (this.f389697t[i18] == i16) {
                return this.f389696s[i18];
            }
        }
        k0 k0Var = new k0(this.f389687g);
        k0Var.f362185l = this;
        int i19 = length + 1;
        int[] iArrCopyOf = Arrays.copyOf(this.f389697t, i19);
        this.f389697t = iArrCopyOf;
        iArrCopyOf[length] = i16;
        k0[] k0VarArr = (k0[]) Arrays.copyOf(this.f389696s, i19);
        this.f389696s = k0VarArr;
        k0VarArr[length] = k0Var;
        return k0Var;
    }
}
