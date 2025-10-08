package nj5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class i0 extends uj5.q {

    /* renamed from: g, reason: collision with root package name */
    public int f312075g;

    /* renamed from: h, reason: collision with root package name */
    public int f312076h = 6;

    /* renamed from: i, reason: collision with root package name */
    public int f312077i = 6;

    /* renamed from: m, reason: collision with root package name */
    public int f312078m;

    /* renamed from: n, reason: collision with root package name */
    public l1 f312079n;

    /* renamed from: o, reason: collision with root package name */
    public int f312080o;

    /* renamed from: p, reason: collision with root package name */
    public List f312081p;

    /* renamed from: q, reason: collision with root package name */
    public l1 f312082q;

    /* renamed from: r, reason: collision with root package name */
    public int f312083r;

    /* renamed from: s, reason: collision with root package name */
    public List f312084s;

    /* renamed from: t, reason: collision with root package name */
    public List f312085t;

    /* renamed from: u, reason: collision with root package name */
    public List f312086u;

    /* renamed from: v, reason: collision with root package name */
    public v1 f312087v;

    /* renamed from: w, reason: collision with root package name */
    public List f312088w;

    /* renamed from: x, reason: collision with root package name */
    public u f312089x;

    public i0() {
        l1 l1Var = l1.f312154z;
        this.f312079n = l1Var;
        this.f312081p = Collections.emptyList();
        this.f312082q = l1Var;
        this.f312084s = Collections.emptyList();
        this.f312085t = Collections.emptyList();
        this.f312086u = Collections.emptyList();
        this.f312087v = v1.f312357m;
        this.f312088w = Collections.emptyList();
        this.f312089x = u.f312329h;
    }

    @Override // uj5.p
    public /* bridge */ /* synthetic */ uj5.p b(uj5.v vVar) {
        e((j0) vVar);
        return this;
    }

    @Override // uj5.g0
    public uj5.h0 build() {
        j0 j0VarD = d();
        if (j0VarD.isInitialized()) {
            return j0VarD;
        }
        throw new uj5.x0(j0VarD);
    }

    public Object clone() {
        i0 i0Var = new i0();
        i0Var.e(d());
        return i0Var;
    }

    public j0 d() {
        j0 j0Var = new j0(this, null);
        int i16 = this.f312075g;
        int i17 = (i16 & 1) != 1 ? 0 : 1;
        j0Var.f312101g = this.f312076h;
        if ((i16 & 2) == 2) {
            i17 |= 2;
        }
        j0Var.f312102h = this.f312077i;
        if ((i16 & 4) == 4) {
            i17 |= 4;
        }
        j0Var.f312103i = this.f312078m;
        if ((i16 & 8) == 8) {
            i17 |= 8;
        }
        j0Var.f312104m = this.f312079n;
        if ((i16 & 16) == 16) {
            i17 |= 16;
        }
        j0Var.f312105n = this.f312080o;
        if ((i16 & 32) == 32) {
            this.f312081p = Collections.unmodifiableList(this.f312081p);
            this.f312075g &= -33;
        }
        j0Var.f312106o = this.f312081p;
        if ((i16 & 64) == 64) {
            i17 |= 32;
        }
        j0Var.f312107p = this.f312082q;
        if ((i16 & 128) == 128) {
            i17 |= 64;
        }
        j0Var.f312108q = this.f312083r;
        if ((this.f312075g & 256) == 256) {
            this.f312084s = Collections.unmodifiableList(this.f312084s);
            this.f312075g &= -257;
        }
        j0Var.f312109r = this.f312084s;
        if ((this.f312075g & 512) == 512) {
            this.f312085t = Collections.unmodifiableList(this.f312085t);
            this.f312075g &= -513;
        }
        j0Var.f312110s = this.f312085t;
        if ((this.f312075g & 1024) == 1024) {
            this.f312086u = Collections.unmodifiableList(this.f312086u);
            this.f312075g &= -1025;
        }
        j0Var.f312112u = this.f312086u;
        if ((i16 & 2048) == 2048) {
            i17 |= 128;
        }
        j0Var.f312113v = this.f312087v;
        if ((this.f312075g & 4096) == 4096) {
            this.f312088w = Collections.unmodifiableList(this.f312088w);
            this.f312075g &= -4097;
        }
        j0Var.f312114w = this.f312088w;
        if ((i16 & 8192) == 8192) {
            i17 |= 256;
        }
        j0Var.f312115x = this.f312089x;
        j0Var.f312100f = i17;
        return j0Var;
    }

    public i0 e(j0 j0Var) {
        u uVar;
        v1 v1Var;
        l1 l1Var;
        l1 l1Var2;
        if (j0Var == j0.A) {
            return this;
        }
        int i16 = j0Var.f312100f;
        if ((i16 & 1) == 1) {
            int i17 = j0Var.f312101g;
            this.f312075g |= 1;
            this.f312076h = i17;
        }
        if ((i16 & 2) == 2) {
            int i18 = j0Var.f312102h;
            this.f312075g = 2 | this.f312075g;
            this.f312077i = i18;
        }
        if ((i16 & 4) == 4) {
            int i19 = j0Var.f312103i;
            this.f312075g = 4 | this.f312075g;
            this.f312078m = i19;
        }
        if ((i16 & 8) == 8) {
            l1 l1Var3 = j0Var.f312104m;
            if ((this.f312075g & 8) != 8 || (l1Var2 = this.f312079n) == l1.f312154z) {
                this.f312079n = l1Var3;
            } else {
                k1 k1VarM = l1.m(l1Var2);
                k1VarM.b(l1Var3);
                this.f312079n = k1VarM.d();
            }
            this.f312075g |= 8;
        }
        if ((j0Var.f312100f & 16) == 16) {
            int i26 = j0Var.f312105n;
            this.f312075g = 16 | this.f312075g;
            this.f312080o = i26;
        }
        if (!j0Var.f312106o.isEmpty()) {
            if (this.f312081p.isEmpty()) {
                this.f312081p = j0Var.f312106o;
                this.f312075g &= -33;
            } else {
                if ((this.f312075g & 32) != 32) {
                    this.f312081p = new ArrayList(this.f312081p);
                    this.f312075g |= 32;
                }
                this.f312081p.addAll(j0Var.f312106o);
            }
        }
        if ((j0Var.f312100f & 32) == 32) {
            l1 l1Var4 = j0Var.f312107p;
            if ((this.f312075g & 64) != 64 || (l1Var = this.f312082q) == l1.f312154z) {
                this.f312082q = l1Var4;
            } else {
                k1 k1VarM2 = l1.m(l1Var);
                k1VarM2.b(l1Var4);
                this.f312082q = k1VarM2.d();
            }
            this.f312075g |= 64;
        }
        if ((j0Var.f312100f & 64) == 64) {
            int i27 = j0Var.f312108q;
            this.f312075g |= 128;
            this.f312083r = i27;
        }
        if (!j0Var.f312109r.isEmpty()) {
            if (this.f312084s.isEmpty()) {
                this.f312084s = j0Var.f312109r;
                this.f312075g &= -257;
            } else {
                if ((this.f312075g & 256) != 256) {
                    this.f312084s = new ArrayList(this.f312084s);
                    this.f312075g |= 256;
                }
                this.f312084s.addAll(j0Var.f312109r);
            }
        }
        if (!j0Var.f312110s.isEmpty()) {
            if (this.f312085t.isEmpty()) {
                this.f312085t = j0Var.f312110s;
                this.f312075g &= -513;
            } else {
                if ((this.f312075g & 512) != 512) {
                    this.f312085t = new ArrayList(this.f312085t);
                    this.f312075g |= 512;
                }
                this.f312085t.addAll(j0Var.f312110s);
            }
        }
        if (!j0Var.f312112u.isEmpty()) {
            if (this.f312086u.isEmpty()) {
                this.f312086u = j0Var.f312112u;
                this.f312075g &= -1025;
            } else {
                if ((this.f312075g & 1024) != 1024) {
                    this.f312086u = new ArrayList(this.f312086u);
                    this.f312075g |= 1024;
                }
                this.f312086u.addAll(j0Var.f312112u);
            }
        }
        if ((j0Var.f312100f & 128) == 128) {
            v1 v1Var2 = j0Var.f312113v;
            if ((this.f312075g & 2048) != 2048 || (v1Var = this.f312087v) == v1.f312357m) {
                this.f312087v = v1Var2;
            } else {
                u1 u1VarD = v1.d(v1Var);
                u1VarD.d(v1Var2);
                this.f312087v = u1VarD.c();
            }
            this.f312075g |= 2048;
        }
        if (!j0Var.f312114w.isEmpty()) {
            if (this.f312088w.isEmpty()) {
                this.f312088w = j0Var.f312114w;
                this.f312075g &= -4097;
            } else {
                if ((this.f312075g & 4096) != 4096) {
                    this.f312088w = new ArrayList(this.f312088w);
                    this.f312075g |= 4096;
                }
                this.f312088w.addAll(j0Var.f312114w);
            }
        }
        if ((j0Var.f312100f & 256) == 256) {
            u uVar2 = j0Var.f312115x;
            if ((this.f312075g & 8192) != 8192 || (uVar = this.f312089x) == u.f312329h) {
                this.f312089x = uVar2;
            } else {
                t tVar = new t();
                tVar.d(uVar);
                tVar.d(uVar2);
                this.f312089x = tVar.c();
            }
            this.f312075g |= 8192;
        }
        c(j0Var);
        this.f373507d = this.f373507d.e(j0Var.f312099e);
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001b  */
    @Override // uj5.g0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public uj5.g0 q(uj5.h r2, uj5.l r3) throws java.lang.Throwable {
        /*
            r1 = this;
            uj5.j0 r0 = nj5.j0.B     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            nj5.h0 r0 = (nj5.h0) r0     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            java.lang.Object r2 = r0.a(r2, r3)     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            nj5.j0 r2 = (nj5.j0) r2     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            r1.e(r2)
            return r1
        Le:
            r2 = move-exception
            goto L18
        L10:
            r2 = move-exception
            uj5.h0 r3 = r2.f373541d     // Catch: java.lang.Throwable -> Le
            nj5.j0 r3 = (nj5.j0) r3     // Catch: java.lang.Throwable -> Le
            throw r2     // Catch: java.lang.Throwable -> L16
        L16:
            r2 = move-exception
            goto L19
        L18:
            r3 = 0
        L19:
            if (r3 == 0) goto L1e
            r1.e(r3)
        L1e:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: nj5.i0.q(uj5.h, uj5.l):uj5.g0");
    }
}
