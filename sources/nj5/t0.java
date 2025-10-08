package nj5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class t0 extends uj5.q {

    /* renamed from: g */
    public int f312314g;

    /* renamed from: h */
    public int f312315h = i61.d1.CTRL_INDEX;

    /* renamed from: i */
    public int f312316i = 2054;

    /* renamed from: m */
    public int f312317m;

    /* renamed from: n */
    public l1 f312318n;

    /* renamed from: o */
    public int f312319o;

    /* renamed from: p */
    public List f312320p;

    /* renamed from: q */
    public l1 f312321q;

    /* renamed from: r */
    public int f312322r;

    /* renamed from: s */
    public List f312323s;

    /* renamed from: t */
    public List f312324t;

    /* renamed from: u */
    public y1 f312325u;

    /* renamed from: v */
    public int f312326v;

    /* renamed from: w */
    public int f312327w;

    /* renamed from: x */
    public List f312328x;

    public t0() {
        l1 l1Var = l1.f312154z;
        this.f312318n = l1Var;
        this.f312320p = Collections.emptyList();
        this.f312321q = l1Var;
        this.f312323s = Collections.emptyList();
        this.f312324t = Collections.emptyList();
        this.f312325u = y1.f312393r;
        this.f312328x = Collections.emptyList();
    }

    @Override // uj5.p
    public /* bridge */ /* synthetic */ uj5.p b(uj5.v vVar) {
        e((u0) vVar);
        return this;
    }

    @Override // uj5.g0
    public uj5.h0 build() {
        u0 u0VarD = d();
        if (u0VarD.isInitialized()) {
            return u0VarD;
        }
        throw new uj5.x0(u0VarD);
    }

    public Object clone() {
        t0 t0Var = new t0();
        t0Var.e(d());
        return t0Var;
    }

    public u0 d() {
        u0 u0Var = new u0(this, null);
        int i16 = this.f312314g;
        int i17 = (i16 & 1) != 1 ? 0 : 1;
        u0Var.f312337g = this.f312315h;
        if ((i16 & 2) == 2) {
            i17 |= 2;
        }
        u0Var.f312338h = this.f312316i;
        if ((i16 & 4) == 4) {
            i17 |= 4;
        }
        u0Var.f312339i = this.f312317m;
        if ((i16 & 8) == 8) {
            i17 |= 8;
        }
        u0Var.f312340m = this.f312318n;
        if ((i16 & 16) == 16) {
            i17 |= 16;
        }
        u0Var.f312341n = this.f312319o;
        if ((i16 & 32) == 32) {
            this.f312320p = Collections.unmodifiableList(this.f312320p);
            this.f312314g &= -33;
        }
        u0Var.f312342o = this.f312320p;
        if ((i16 & 64) == 64) {
            i17 |= 32;
        }
        u0Var.f312343p = this.f312321q;
        if ((i16 & 128) == 128) {
            i17 |= 64;
        }
        u0Var.f312344q = this.f312322r;
        if ((this.f312314g & 256) == 256) {
            this.f312323s = Collections.unmodifiableList(this.f312323s);
            this.f312314g &= -257;
        }
        u0Var.f312345r = this.f312323s;
        if ((this.f312314g & 512) == 512) {
            this.f312324t = Collections.unmodifiableList(this.f312324t);
            this.f312314g &= -513;
        }
        u0Var.f312346s = this.f312324t;
        if ((i16 & 1024) == 1024) {
            i17 |= 128;
        }
        u0Var.f312348u = this.f312325u;
        if ((i16 & 2048) == 2048) {
            i17 |= 256;
        }
        u0Var.f312349v = this.f312326v;
        if ((i16 & 4096) == 4096) {
            i17 |= 512;
        }
        u0Var.f312350w = this.f312327w;
        if ((this.f312314g & 8192) == 8192) {
            this.f312328x = Collections.unmodifiableList(this.f312328x);
            this.f312314g &= -8193;
        }
        u0Var.f312351x = this.f312328x;
        u0Var.f312336f = i17;
        return u0Var;
    }

    public t0 e(u0 u0Var) {
        y1 y1Var;
        l1 l1Var;
        l1 l1Var2;
        if (u0Var == u0.A) {
            return this;
        }
        int i16 = u0Var.f312336f;
        if ((i16 & 1) == 1) {
            int i17 = u0Var.f312337g;
            this.f312314g |= 1;
            this.f312315h = i17;
        }
        if ((i16 & 2) == 2) {
            int i18 = u0Var.f312338h;
            this.f312314g = 2 | this.f312314g;
            this.f312316i = i18;
        }
        if ((i16 & 4) == 4) {
            int i19 = u0Var.f312339i;
            this.f312314g = 4 | this.f312314g;
            this.f312317m = i19;
        }
        if ((i16 & 8) == 8) {
            l1 l1Var3 = u0Var.f312340m;
            if ((this.f312314g & 8) != 8 || (l1Var2 = this.f312318n) == l1.f312154z) {
                this.f312318n = l1Var3;
            } else {
                k1 k1VarM = l1.m(l1Var2);
                k1VarM.b(l1Var3);
                this.f312318n = k1VarM.d();
            }
            this.f312314g |= 8;
        }
        if ((u0Var.f312336f & 16) == 16) {
            int i26 = u0Var.f312341n;
            this.f312314g = 16 | this.f312314g;
            this.f312319o = i26;
        }
        if (!u0Var.f312342o.isEmpty()) {
            if (this.f312320p.isEmpty()) {
                this.f312320p = u0Var.f312342o;
                this.f312314g &= -33;
            } else {
                if ((this.f312314g & 32) != 32) {
                    this.f312320p = new ArrayList(this.f312320p);
                    this.f312314g |= 32;
                }
                this.f312320p.addAll(u0Var.f312342o);
            }
        }
        if ((u0Var.f312336f & 32) == 32) {
            l1 l1Var4 = u0Var.f312343p;
            if ((this.f312314g & 64) != 64 || (l1Var = this.f312321q) == l1.f312154z) {
                this.f312321q = l1Var4;
            } else {
                k1 k1VarM2 = l1.m(l1Var);
                k1VarM2.b(l1Var4);
                this.f312321q = k1VarM2.d();
            }
            this.f312314g |= 64;
        }
        if ((u0Var.f312336f & 64) == 64) {
            int i27 = u0Var.f312344q;
            this.f312314g |= 128;
            this.f312322r = i27;
        }
        if (!u0Var.f312345r.isEmpty()) {
            if (this.f312323s.isEmpty()) {
                this.f312323s = u0Var.f312345r;
                this.f312314g &= -257;
            } else {
                if ((this.f312314g & 256) != 256) {
                    this.f312323s = new ArrayList(this.f312323s);
                    this.f312314g |= 256;
                }
                this.f312323s.addAll(u0Var.f312345r);
            }
        }
        if (!u0Var.f312346s.isEmpty()) {
            if (this.f312324t.isEmpty()) {
                this.f312324t = u0Var.f312346s;
                this.f312314g &= -513;
            } else {
                if ((this.f312314g & 512) != 512) {
                    this.f312324t = new ArrayList(this.f312324t);
                    this.f312314g |= 512;
                }
                this.f312324t.addAll(u0Var.f312346s);
            }
        }
        if ((u0Var.f312336f & 128) == 128) {
            y1 y1Var2 = u0Var.f312348u;
            if ((this.f312314g & 1024) != 1024 || (y1Var = this.f312325u) == y1.f312393r) {
                this.f312325u = y1Var2;
            } else {
                x1 x1Var = new x1();
                x1Var.e(y1Var);
                x1Var.e(y1Var2);
                this.f312325u = x1Var.d();
            }
            this.f312314g |= 1024;
        }
        int i28 = u0Var.f312336f;
        if ((i28 & 256) == 256) {
            int i29 = u0Var.f312349v;
            this.f312314g |= 2048;
            this.f312326v = i29;
        }
        if ((i28 & 512) == 512) {
            int i36 = u0Var.f312350w;
            this.f312314g |= 4096;
            this.f312327w = i36;
        }
        if (!u0Var.f312351x.isEmpty()) {
            if (this.f312328x.isEmpty()) {
                this.f312328x = u0Var.f312351x;
                this.f312314g &= -8193;
            } else {
                if ((this.f312314g & 8192) != 8192) {
                    this.f312328x = new ArrayList(this.f312328x);
                    this.f312314g |= 8192;
                }
                this.f312328x.addAll(u0Var.f312351x);
            }
        }
        c(u0Var);
        this.f373507d = this.f373507d.e(u0Var.f312335e);
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x001b  */
    @Override // uj5.g0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public uj5.g0 q(uj5.h r2, uj5.l r3) throws java.lang.Throwable {
        /*
            r1 = this;
            uj5.j0 r0 = nj5.u0.B     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            nj5.s0 r0 = (nj5.s0) r0     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            java.lang.Object r2 = r0.a(r2, r3)     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            nj5.u0 r2 = (nj5.u0) r2     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            r1.e(r2)
            return r1
        Le:
            r2 = move-exception
            goto L18
        L10:
            r2 = move-exception
            uj5.h0 r3 = r2.f373541d     // Catch: java.lang.Throwable -> Le
            nj5.u0 r3 = (nj5.u0) r3     // Catch: java.lang.Throwable -> Le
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
        throw new UnsupportedOperationException("Method not decompiled: nj5.t0.q(uj5.h, uj5.l):uj5.g0");
    }
}
