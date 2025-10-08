package nj5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class n0 extends uj5.q {

    /* renamed from: g, reason: collision with root package name */
    public int f312197g;

    /* renamed from: h, reason: collision with root package name */
    public List f312198h = Collections.emptyList();

    /* renamed from: i, reason: collision with root package name */
    public List f312199i = Collections.emptyList();

    /* renamed from: m, reason: collision with root package name */
    public List f312200m = Collections.emptyList();

    /* renamed from: n, reason: collision with root package name */
    public v1 f312201n = v1.f312357m;

    /* renamed from: o, reason: collision with root package name */
    public g2 f312202o = g2.f312038h;

    @Override // uj5.p
    public /* bridge */ /* synthetic */ uj5.p b(uj5.v vVar) {
        e((o0) vVar);
        return this;
    }

    @Override // uj5.g0
    public uj5.h0 build() {
        o0 o0VarD = d();
        if (o0VarD.isInitialized()) {
            return o0VarD;
        }
        throw new uj5.x0(o0VarD);
    }

    public Object clone() {
        n0 n0Var = new n0();
        n0Var.e(d());
        return n0Var;
    }

    public o0 d() {
        o0 o0Var = new o0(this, null);
        int i16 = this.f312197g;
        if ((i16 & 1) == 1) {
            this.f312198h = Collections.unmodifiableList(this.f312198h);
            this.f312197g &= -2;
        }
        o0Var.f312237g = this.f312198h;
        if ((this.f312197g & 2) == 2) {
            this.f312199i = Collections.unmodifiableList(this.f312199i);
            this.f312197g &= -3;
        }
        o0Var.f312238h = this.f312199i;
        if ((this.f312197g & 4) == 4) {
            this.f312200m = Collections.unmodifiableList(this.f312200m);
            this.f312197g &= -5;
        }
        o0Var.f312239i = this.f312200m;
        int i17 = (i16 & 8) != 8 ? 0 : 1;
        o0Var.f312240m = this.f312201n;
        if ((i16 & 16) == 16) {
            i17 |= 2;
        }
        o0Var.f312241n = this.f312202o;
        o0Var.f312236f = i17;
        return o0Var;
    }

    public n0 e(o0 o0Var) {
        g2 g2Var;
        v1 v1Var;
        if (o0Var == o0.f312233q) {
            return this;
        }
        if (!o0Var.f312237g.isEmpty()) {
            if (this.f312198h.isEmpty()) {
                this.f312198h = o0Var.f312237g;
                this.f312197g &= -2;
            } else {
                if ((this.f312197g & 1) != 1) {
                    this.f312198h = new ArrayList(this.f312198h);
                    this.f312197g |= 1;
                }
                this.f312198h.addAll(o0Var.f312237g);
            }
        }
        if (!o0Var.f312238h.isEmpty()) {
            if (this.f312199i.isEmpty()) {
                this.f312199i = o0Var.f312238h;
                this.f312197g &= -3;
            } else {
                if ((this.f312197g & 2) != 2) {
                    this.f312199i = new ArrayList(this.f312199i);
                    this.f312197g |= 2;
                }
                this.f312199i.addAll(o0Var.f312238h);
            }
        }
        if (!o0Var.f312239i.isEmpty()) {
            if (this.f312200m.isEmpty()) {
                this.f312200m = o0Var.f312239i;
                this.f312197g &= -5;
            } else {
                if ((this.f312197g & 4) != 4) {
                    this.f312200m = new ArrayList(this.f312200m);
                    this.f312197g |= 4;
                }
                this.f312200m.addAll(o0Var.f312239i);
            }
        }
        if ((o0Var.f312236f & 1) == 1) {
            v1 v1Var2 = o0Var.f312240m;
            if ((this.f312197g & 8) != 8 || (v1Var = this.f312201n) == v1.f312357m) {
                this.f312201n = v1Var2;
            } else {
                u1 u1VarD = v1.d(v1Var);
                u1VarD.d(v1Var2);
                this.f312201n = u1VarD.c();
            }
            this.f312197g |= 8;
        }
        if ((o0Var.f312236f & 2) == 2) {
            g2 g2Var2 = o0Var.f312241n;
            if ((this.f312197g & 16) != 16 || (g2Var = this.f312202o) == g2.f312038h) {
                this.f312202o = g2Var2;
            } else {
                f2 f2Var = new f2();
                f2Var.d(g2Var);
                f2Var.d(g2Var2);
                this.f312202o = f2Var.c();
            }
            this.f312197g |= 16;
        }
        c(o0Var);
        this.f373507d = this.f373507d.e(o0Var.f312235e);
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
            uj5.j0 r0 = nj5.o0.f312234r     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            nj5.m0 r0 = (nj5.m0) r0     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            java.lang.Object r2 = r0.a(r2, r3)     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            nj5.o0 r2 = (nj5.o0) r2     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            r1.e(r2)
            return r1
        Le:
            r2 = move-exception
            goto L18
        L10:
            r2 = move-exception
            uj5.h0 r3 = r2.f373541d     // Catch: java.lang.Throwable -> Le
            nj5.o0 r3 = (nj5.o0) r3     // Catch: java.lang.Throwable -> Le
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
        throw new UnsupportedOperationException("Method not decompiled: nj5.n0.q(uj5.h, uj5.l):uj5.g0");
    }
}
