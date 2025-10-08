package nj5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class n1 extends uj5.q {

    /* renamed from: g */
    public int f312203g;

    /* renamed from: i */
    public int f312205i;

    /* renamed from: n */
    public l1 f312207n;

    /* renamed from: o */
    public int f312208o;

    /* renamed from: p */
    public l1 f312209p;

    /* renamed from: q */
    public int f312210q;

    /* renamed from: r */
    public List f312211r;

    /* renamed from: s */
    public List f312212s;

    /* renamed from: h */
    public int f312204h = 6;

    /* renamed from: m */
    public List f312206m = Collections.emptyList();

    public n1() {
        l1 l1Var = l1.f312154z;
        this.f312207n = l1Var;
        this.f312209p = l1Var;
        this.f312211r = Collections.emptyList();
        this.f312212s = Collections.emptyList();
    }

    @Override // uj5.p
    public /* bridge */ /* synthetic */ uj5.p b(uj5.v vVar) {
        e((o1) vVar);
        return this;
    }

    @Override // uj5.g0
    public uj5.h0 build() {
        o1 o1VarD = d();
        if (o1VarD.isInitialized()) {
            return o1VarD;
        }
        throw new uj5.x0(o1VarD);
    }

    public Object clone() {
        n1 n1Var = new n1();
        n1Var.e(d());
        return n1Var;
    }

    public o1 d() {
        o1 o1Var = new o1(this, null);
        int i16 = this.f312203g;
        int i17 = (i16 & 1) != 1 ? 0 : 1;
        o1Var.f312248g = this.f312204h;
        if ((i16 & 2) == 2) {
            i17 |= 2;
        }
        o1Var.f312249h = this.f312205i;
        if ((i16 & 4) == 4) {
            this.f312206m = Collections.unmodifiableList(this.f312206m);
            this.f312203g &= -5;
        }
        o1Var.f312250i = this.f312206m;
        if ((i16 & 8) == 8) {
            i17 |= 4;
        }
        o1Var.f312251m = this.f312207n;
        if ((i16 & 16) == 16) {
            i17 |= 8;
        }
        o1Var.f312252n = this.f312208o;
        if ((i16 & 32) == 32) {
            i17 |= 16;
        }
        o1Var.f312253o = this.f312209p;
        if ((i16 & 64) == 64) {
            i17 |= 32;
        }
        o1Var.f312254p = this.f312210q;
        if ((this.f312203g & 128) == 128) {
            this.f312211r = Collections.unmodifiableList(this.f312211r);
            this.f312203g &= -129;
        }
        o1Var.f312255q = this.f312211r;
        if ((this.f312203g & 256) == 256) {
            this.f312212s = Collections.unmodifiableList(this.f312212s);
            this.f312203g &= -257;
        }
        o1Var.f312256r = this.f312212s;
        o1Var.f312247f = i17;
        return o1Var;
    }

    public n1 e(o1 o1Var) {
        l1 l1Var;
        l1 l1Var2;
        if (o1Var == o1.f312244u) {
            return this;
        }
        int i16 = o1Var.f312247f;
        if ((i16 & 1) == 1) {
            int i17 = o1Var.f312248g;
            this.f312203g |= 1;
            this.f312204h = i17;
        }
        if ((i16 & 2) == 2) {
            int i18 = o1Var.f312249h;
            this.f312203g = 2 | this.f312203g;
            this.f312205i = i18;
        }
        if (!o1Var.f312250i.isEmpty()) {
            if (this.f312206m.isEmpty()) {
                this.f312206m = o1Var.f312250i;
                this.f312203g &= -5;
            } else {
                if ((this.f312203g & 4) != 4) {
                    this.f312206m = new ArrayList(this.f312206m);
                    this.f312203g |= 4;
                }
                this.f312206m.addAll(o1Var.f312250i);
            }
        }
        if ((o1Var.f312247f & 4) == 4) {
            l1 l1Var3 = o1Var.f312251m;
            if ((this.f312203g & 8) != 8 || (l1Var2 = this.f312207n) == l1.f312154z) {
                this.f312207n = l1Var3;
            } else {
                k1 k1VarM = l1.m(l1Var2);
                k1VarM.b(l1Var3);
                this.f312207n = k1VarM.d();
            }
            this.f312203g |= 8;
        }
        int i19 = o1Var.f312247f;
        if ((i19 & 8) == 8) {
            int i26 = o1Var.f312252n;
            this.f312203g |= 16;
            this.f312208o = i26;
        }
        if ((i19 & 16) == 16) {
            l1 l1Var4 = o1Var.f312253o;
            if ((this.f312203g & 32) != 32 || (l1Var = this.f312209p) == l1.f312154z) {
                this.f312209p = l1Var4;
            } else {
                k1 k1VarM2 = l1.m(l1Var);
                k1VarM2.b(l1Var4);
                this.f312209p = k1VarM2.d();
            }
            this.f312203g |= 32;
        }
        if ((o1Var.f312247f & 32) == 32) {
            int i27 = o1Var.f312254p;
            this.f312203g |= 64;
            this.f312210q = i27;
        }
        if (!o1Var.f312255q.isEmpty()) {
            if (this.f312211r.isEmpty()) {
                this.f312211r = o1Var.f312255q;
                this.f312203g &= -129;
            } else {
                if ((this.f312203g & 128) != 128) {
                    this.f312211r = new ArrayList(this.f312211r);
                    this.f312203g |= 128;
                }
                this.f312211r.addAll(o1Var.f312255q);
            }
        }
        if (!o1Var.f312256r.isEmpty()) {
            if (this.f312212s.isEmpty()) {
                this.f312212s = o1Var.f312256r;
                this.f312203g &= -257;
            } else {
                if ((this.f312203g & 256) != 256) {
                    this.f312212s = new ArrayList(this.f312212s);
                    this.f312203g |= 256;
                }
                this.f312212s.addAll(o1Var.f312256r);
            }
        }
        c(o1Var);
        this.f373507d = this.f373507d.e(o1Var.f312246e);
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
            uj5.j0 r0 = nj5.o1.f312245v     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            nj5.m1 r0 = (nj5.m1) r0     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            java.lang.Object r2 = r0.a(r2, r3)     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            nj5.o1 r2 = (nj5.o1) r2     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            r1.e(r2)
            return r1
        Le:
            r2 = move-exception
            goto L18
        L10:
            r2 = move-exception
            uj5.h0 r3 = r2.f373541d     // Catch: java.lang.Throwable -> Le
            nj5.o1 r3 = (nj5.o1) r3     // Catch: java.lang.Throwable -> Le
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
        throw new UnsupportedOperationException("Method not decompiled: nj5.n1.q(uj5.h, uj5.l):uj5.g0");
    }
}
