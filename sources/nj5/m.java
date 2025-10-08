package nj5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class m extends uj5.q {
    public int B;

    /* renamed from: g, reason: collision with root package name */
    public int f312173g;

    /* renamed from: i, reason: collision with root package name */
    public int f312175i;

    /* renamed from: m, reason: collision with root package name */
    public int f312176m;

    /* renamed from: z, reason: collision with root package name */
    public int f312189z;

    /* renamed from: h, reason: collision with root package name */
    public int f312174h = 6;

    /* renamed from: n, reason: collision with root package name */
    public List f312177n = Collections.emptyList();

    /* renamed from: o, reason: collision with root package name */
    public List f312178o = Collections.emptyList();

    /* renamed from: p, reason: collision with root package name */
    public List f312179p = Collections.emptyList();

    /* renamed from: q, reason: collision with root package name */
    public List f312180q = Collections.emptyList();

    /* renamed from: r, reason: collision with root package name */
    public List f312181r = Collections.emptyList();

    /* renamed from: s, reason: collision with root package name */
    public List f312182s = Collections.emptyList();

    /* renamed from: t, reason: collision with root package name */
    public List f312183t = Collections.emptyList();

    /* renamed from: u, reason: collision with root package name */
    public List f312184u = Collections.emptyList();

    /* renamed from: v, reason: collision with root package name */
    public List f312185v = Collections.emptyList();

    /* renamed from: w, reason: collision with root package name */
    public List f312186w = Collections.emptyList();

    /* renamed from: x, reason: collision with root package name */
    public List f312187x = Collections.emptyList();

    /* renamed from: y, reason: collision with root package name */
    public List f312188y = Collections.emptyList();
    public l1 A = l1.f312154z;
    public List C = Collections.emptyList();
    public List D = Collections.emptyList();
    public List E = Collections.emptyList();
    public v1 F = v1.f312357m;
    public List G = Collections.emptyList();
    public g2 H = g2.f312038h;

    @Override // uj5.p
    public /* bridge */ /* synthetic */ uj5.p b(uj5.v vVar) {
        e((o) vVar);
        return this;
    }

    @Override // uj5.g0
    public uj5.h0 build() {
        o oVarD = d();
        if (oVarD.isInitialized()) {
            return oVarD;
        }
        throw new uj5.x0(oVarD);
    }

    public Object clone() {
        m mVar = new m();
        mVar.e(d());
        return mVar;
    }

    public o d() {
        o oVar = new o(this, (a) null);
        int i16 = this.f312173g;
        int i17 = (i16 & 1) != 1 ? 0 : 1;
        oVar.f312216g = this.f312174h;
        if ((i16 & 2) == 2) {
            i17 |= 2;
        }
        oVar.f312217h = this.f312175i;
        if ((i16 & 4) == 4) {
            i17 |= 4;
        }
        oVar.f312218i = this.f312176m;
        if ((i16 & 8) == 8) {
            this.f312177n = Collections.unmodifiableList(this.f312177n);
            this.f312173g &= -9;
        }
        oVar.f312219m = this.f312177n;
        if ((this.f312173g & 16) == 16) {
            this.f312178o = Collections.unmodifiableList(this.f312178o);
            this.f312173g &= -17;
        }
        oVar.f312220n = this.f312178o;
        if ((this.f312173g & 32) == 32) {
            this.f312179p = Collections.unmodifiableList(this.f312179p);
            this.f312173g &= -33;
        }
        oVar.f312221o = this.f312179p;
        if ((this.f312173g & 64) == 64) {
            this.f312180q = Collections.unmodifiableList(this.f312180q);
            this.f312173g &= -65;
        }
        oVar.f312223q = this.f312180q;
        if ((this.f312173g & 128) == 128) {
            this.f312181r = Collections.unmodifiableList(this.f312181r);
            this.f312173g &= -129;
        }
        oVar.f312225s = this.f312181r;
        if ((this.f312173g & 256) == 256) {
            this.f312182s = Collections.unmodifiableList(this.f312182s);
            this.f312173g &= -257;
        }
        oVar.f312226t = this.f312182s;
        if ((this.f312173g & 512) == 512) {
            this.f312183t = Collections.unmodifiableList(this.f312183t);
            this.f312173g &= -513;
        }
        oVar.f312228v = this.f312183t;
        if ((this.f312173g & 1024) == 1024) {
            this.f312184u = Collections.unmodifiableList(this.f312184u);
            this.f312173g &= -1025;
        }
        oVar.f312229w = this.f312184u;
        if ((this.f312173g & 2048) == 2048) {
            this.f312185v = Collections.unmodifiableList(this.f312185v);
            this.f312173g &= -2049;
        }
        oVar.f312230x = this.f312185v;
        if ((this.f312173g & 4096) == 4096) {
            this.f312186w = Collections.unmodifiableList(this.f312186w);
            this.f312173g &= -4097;
        }
        oVar.f312231y = this.f312186w;
        if ((this.f312173g & 8192) == 8192) {
            this.f312187x = Collections.unmodifiableList(this.f312187x);
            this.f312173g &= -8193;
        }
        oVar.f312232z = this.f312187x;
        if ((this.f312173g & 16384) == 16384) {
            this.f312188y = Collections.unmodifiableList(this.f312188y);
            this.f312173g &= -16385;
        }
        oVar.A = this.f312188y;
        if ((i16 & 32768) == 32768) {
            i17 |= 8;
        }
        oVar.C = this.f312189z;
        if ((i16 & 65536) == 65536) {
            i17 |= 16;
        }
        oVar.D = this.A;
        if ((i16 & 131072) == 131072) {
            i17 |= 32;
        }
        oVar.E = this.B;
        if ((this.f312173g & 262144) == 262144) {
            this.C = Collections.unmodifiableList(this.C);
            this.f312173g &= -262145;
        }
        oVar.F = this.C;
        if ((this.f312173g & 524288) == 524288) {
            this.D = Collections.unmodifiableList(this.D);
            this.f312173g &= -524289;
        }
        oVar.H = this.D;
        if ((this.f312173g & 1048576) == 1048576) {
            this.E = Collections.unmodifiableList(this.E);
            this.f312173g &= -1048577;
        }
        oVar.I = this.E;
        if ((i16 & 2097152) == 2097152) {
            i17 |= 64;
        }
        oVar.K = this.F;
        if ((this.f312173g & 4194304) == 4194304) {
            this.G = Collections.unmodifiableList(this.G);
            this.f312173g &= -4194305;
        }
        oVar.L = this.G;
        if ((i16 & 8388608) == 8388608) {
            i17 |= 128;
        }
        oVar.M = this.H;
        oVar.f312215f = i17;
        return oVar;
    }

    public m e(o oVar) {
        g2 g2Var;
        v1 v1Var;
        l1 l1Var;
        if (oVar == o.Q) {
            return this;
        }
        int i16 = oVar.f312215f;
        if ((i16 & 1) == 1) {
            int i17 = oVar.f312216g;
            this.f312173g |= 1;
            this.f312174h = i17;
        }
        if ((i16 & 2) == 2) {
            int i18 = oVar.f312217h;
            this.f312173g = 2 | this.f312173g;
            this.f312175i = i18;
        }
        if ((i16 & 4) == 4) {
            int i19 = oVar.f312218i;
            this.f312173g = 4 | this.f312173g;
            this.f312176m = i19;
        }
        if (!oVar.f312219m.isEmpty()) {
            if (this.f312177n.isEmpty()) {
                this.f312177n = oVar.f312219m;
                this.f312173g &= -9;
            } else {
                if ((this.f312173g & 8) != 8) {
                    this.f312177n = new ArrayList(this.f312177n);
                    this.f312173g |= 8;
                }
                this.f312177n.addAll(oVar.f312219m);
            }
        }
        if (!oVar.f312220n.isEmpty()) {
            if (this.f312178o.isEmpty()) {
                this.f312178o = oVar.f312220n;
                this.f312173g &= -17;
            } else {
                if ((this.f312173g & 16) != 16) {
                    this.f312178o = new ArrayList(this.f312178o);
                    this.f312173g |= 16;
                }
                this.f312178o.addAll(oVar.f312220n);
            }
        }
        if (!oVar.f312221o.isEmpty()) {
            if (this.f312179p.isEmpty()) {
                this.f312179p = oVar.f312221o;
                this.f312173g &= -33;
            } else {
                if ((this.f312173g & 32) != 32) {
                    this.f312179p = new ArrayList(this.f312179p);
                    this.f312173g |= 32;
                }
                this.f312179p.addAll(oVar.f312221o);
            }
        }
        if (!oVar.f312223q.isEmpty()) {
            if (this.f312180q.isEmpty()) {
                this.f312180q = oVar.f312223q;
                this.f312173g &= -65;
            } else {
                if ((this.f312173g & 64) != 64) {
                    this.f312180q = new ArrayList(this.f312180q);
                    this.f312173g |= 64;
                }
                this.f312180q.addAll(oVar.f312223q);
            }
        }
        if (!oVar.f312225s.isEmpty()) {
            if (this.f312181r.isEmpty()) {
                this.f312181r = oVar.f312225s;
                this.f312173g &= -129;
            } else {
                if ((this.f312173g & 128) != 128) {
                    this.f312181r = new ArrayList(this.f312181r);
                    this.f312173g |= 128;
                }
                this.f312181r.addAll(oVar.f312225s);
            }
        }
        if (!oVar.f312226t.isEmpty()) {
            if (this.f312182s.isEmpty()) {
                this.f312182s = oVar.f312226t;
                this.f312173g &= -257;
            } else {
                if ((this.f312173g & 256) != 256) {
                    this.f312182s = new ArrayList(this.f312182s);
                    this.f312173g |= 256;
                }
                this.f312182s.addAll(oVar.f312226t);
            }
        }
        if (!oVar.f312228v.isEmpty()) {
            if (this.f312183t.isEmpty()) {
                this.f312183t = oVar.f312228v;
                this.f312173g &= -513;
            } else {
                if ((this.f312173g & 512) != 512) {
                    this.f312183t = new ArrayList(this.f312183t);
                    this.f312173g |= 512;
                }
                this.f312183t.addAll(oVar.f312228v);
            }
        }
        if (!oVar.f312229w.isEmpty()) {
            if (this.f312184u.isEmpty()) {
                this.f312184u = oVar.f312229w;
                this.f312173g &= -1025;
            } else {
                if ((this.f312173g & 1024) != 1024) {
                    this.f312184u = new ArrayList(this.f312184u);
                    this.f312173g |= 1024;
                }
                this.f312184u.addAll(oVar.f312229w);
            }
        }
        if (!oVar.f312230x.isEmpty()) {
            if (this.f312185v.isEmpty()) {
                this.f312185v = oVar.f312230x;
                this.f312173g &= -2049;
            } else {
                if ((this.f312173g & 2048) != 2048) {
                    this.f312185v = new ArrayList(this.f312185v);
                    this.f312173g |= 2048;
                }
                this.f312185v.addAll(oVar.f312230x);
            }
        }
        if (!oVar.f312231y.isEmpty()) {
            if (this.f312186w.isEmpty()) {
                this.f312186w = oVar.f312231y;
                this.f312173g &= -4097;
            } else {
                if ((this.f312173g & 4096) != 4096) {
                    this.f312186w = new ArrayList(this.f312186w);
                    this.f312173g |= 4096;
                }
                this.f312186w.addAll(oVar.f312231y);
            }
        }
        if (!oVar.f312232z.isEmpty()) {
            if (this.f312187x.isEmpty()) {
                this.f312187x = oVar.f312232z;
                this.f312173g &= -8193;
            } else {
                if ((this.f312173g & 8192) != 8192) {
                    this.f312187x = new ArrayList(this.f312187x);
                    this.f312173g |= 8192;
                }
                this.f312187x.addAll(oVar.f312232z);
            }
        }
        if (!oVar.A.isEmpty()) {
            if (this.f312188y.isEmpty()) {
                this.f312188y = oVar.A;
                this.f312173g &= -16385;
            } else {
                if ((this.f312173g & 16384) != 16384) {
                    this.f312188y = new ArrayList(this.f312188y);
                    this.f312173g |= 16384;
                }
                this.f312188y.addAll(oVar.A);
            }
        }
        int i26 = oVar.f312215f;
        if ((i26 & 8) == 8) {
            int i27 = oVar.C;
            this.f312173g |= 32768;
            this.f312189z = i27;
        }
        if ((i26 & 16) == 16) {
            l1 l1Var2 = oVar.D;
            if ((this.f312173g & 65536) != 65536 || (l1Var = this.A) == l1.f312154z) {
                this.A = l1Var2;
            } else {
                k1 k1VarM = l1.m(l1Var);
                k1VarM.b(l1Var2);
                this.A = k1VarM.d();
            }
            this.f312173g |= 65536;
        }
        if ((oVar.f312215f & 32) == 32) {
            int i28 = oVar.E;
            this.f312173g |= 131072;
            this.B = i28;
        }
        if (!oVar.F.isEmpty()) {
            if (this.C.isEmpty()) {
                this.C = oVar.F;
                this.f312173g &= -262145;
            } else {
                if ((this.f312173g & 262144) != 262144) {
                    this.C = new ArrayList(this.C);
                    this.f312173g |= 262144;
                }
                this.C.addAll(oVar.F);
            }
        }
        if (!oVar.H.isEmpty()) {
            if (this.D.isEmpty()) {
                this.D = oVar.H;
                this.f312173g &= -524289;
            } else {
                if ((this.f312173g & 524288) != 524288) {
                    this.D = new ArrayList(this.D);
                    this.f312173g |= 524288;
                }
                this.D.addAll(oVar.H);
            }
        }
        if (!oVar.I.isEmpty()) {
            if (this.E.isEmpty()) {
                this.E = oVar.I;
                this.f312173g &= -1048577;
            } else {
                if ((this.f312173g & 1048576) != 1048576) {
                    this.E = new ArrayList(this.E);
                    this.f312173g |= 1048576;
                }
                this.E.addAll(oVar.I);
            }
        }
        if ((oVar.f312215f & 64) == 64) {
            v1 v1Var2 = oVar.K;
            if ((this.f312173g & 2097152) != 2097152 || (v1Var = this.F) == v1.f312357m) {
                this.F = v1Var2;
            } else {
                u1 u1VarD = v1.d(v1Var);
                u1VarD.d(v1Var2);
                this.F = u1VarD.c();
            }
            this.f312173g |= 2097152;
        }
        if (!oVar.L.isEmpty()) {
            if (this.G.isEmpty()) {
                this.G = oVar.L;
                this.f312173g &= -4194305;
            } else {
                if ((this.f312173g & 4194304) != 4194304) {
                    this.G = new ArrayList(this.G);
                    this.f312173g |= 4194304;
                }
                this.G.addAll(oVar.L);
            }
        }
        if ((oVar.f312215f & 128) == 128) {
            g2 g2Var2 = oVar.M;
            if ((this.f312173g & 8388608) != 8388608 || (g2Var = this.H) == g2.f312038h) {
                this.H = g2Var2;
            } else {
                f2 f2Var = new f2();
                f2Var.d(g2Var);
                f2Var.d(g2Var2);
                this.H = f2Var.c();
            }
            this.f312173g |= 8388608;
        }
        c(oVar);
        this.f373507d = this.f373507d.e(oVar.f312214e);
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001d  */
    @Override // uj5.g0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public uj5.g0 q(uj5.h r2, uj5.l r3) throws java.lang.Throwable {
        /*
            r1 = this;
            uj5.j0 r0 = nj5.o.R     // Catch: java.lang.Throwable -> L10 uj5.z -> L12
            nj5.l r0 = (nj5.l) r0     // Catch: java.lang.Throwable -> L10 uj5.z -> L12
            r0.getClass()     // Catch: java.lang.Throwable -> L10 uj5.z -> L12
            nj5.o r0 = new nj5.o     // Catch: java.lang.Throwable -> L10 uj5.z -> L12
            r0.<init>(r2, r3)     // Catch: java.lang.Throwable -> L10 uj5.z -> L12
            r1.e(r0)
            return r1
        L10:
            r2 = move-exception
            goto L1a
        L12:
            r2 = move-exception
            uj5.h0 r3 = r2.f373541d     // Catch: java.lang.Throwable -> L10
            nj5.o r3 = (nj5.o) r3     // Catch: java.lang.Throwable -> L10
            throw r2     // Catch: java.lang.Throwable -> L18
        L18:
            r2 = move-exception
            goto L1b
        L1a:
            r3 = 0
        L1b:
            if (r3 == 0) goto L20
            r1.e(r3)
        L20:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: nj5.m.q(uj5.h, uj5.l):uj5.g0");
    }
}
