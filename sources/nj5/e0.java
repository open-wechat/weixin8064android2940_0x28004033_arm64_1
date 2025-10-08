package nj5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class e0 extends uj5.p implements uj5.i0 {

    /* renamed from: e */
    public int f311977e;

    /* renamed from: f */
    public int f311978f;

    /* renamed from: g */
    public int f311979g;

    /* renamed from: m */
    public int f311982m;

    /* renamed from: h */
    public f0 f311980h = f0.TRUE;

    /* renamed from: i */
    public l1 f311981i = l1.f312154z;

    /* renamed from: n */
    public List f311983n = Collections.emptyList();

    /* renamed from: o */
    public List f311984o = Collections.emptyList();

    @Override // uj5.p
    public /* bridge */ /* synthetic */ uj5.p b(uj5.v vVar) {
        d((g0) vVar);
        return this;
    }

    @Override // uj5.g0
    public uj5.h0 build() {
        g0 g0VarC = c();
        if (g0VarC.isInitialized()) {
            return g0VarC;
        }
        throw new uj5.x0(g0VarC);
    }

    public g0 c() {
        g0 g0Var = new g0(this, null);
        int i16 = this.f311977e;
        int i17 = (i16 & 1) != 1 ? 0 : 1;
        g0Var.f312029f = this.f311978f;
        if ((i16 & 2) == 2) {
            i17 |= 2;
        }
        g0Var.f312030g = this.f311979g;
        if ((i16 & 4) == 4) {
            i17 |= 4;
        }
        g0Var.f312031h = this.f311980h;
        if ((i16 & 8) == 8) {
            i17 |= 8;
        }
        g0Var.f312032i = this.f311981i;
        if ((i16 & 16) == 16) {
            i17 |= 16;
        }
        g0Var.f312033m = this.f311982m;
        if ((i16 & 32) == 32) {
            this.f311983n = Collections.unmodifiableList(this.f311983n);
            this.f311977e &= -33;
        }
        g0Var.f312034n = this.f311983n;
        if ((this.f311977e & 64) == 64) {
            this.f311984o = Collections.unmodifiableList(this.f311984o);
            this.f311977e &= -65;
        }
        g0Var.f312035o = this.f311984o;
        g0Var.f312028e = i17;
        return g0Var;
    }

    public Object clone() {
        e0 e0Var = new e0();
        e0Var.d(c());
        return e0Var;
    }

    public e0 d(g0 g0Var) {
        l1 l1Var;
        if (g0Var == g0.f312025r) {
            return this;
        }
        int i16 = g0Var.f312028e;
        if ((i16 & 1) == 1) {
            int i17 = g0Var.f312029f;
            this.f311977e |= 1;
            this.f311978f = i17;
        }
        if ((i16 & 2) == 2) {
            int i18 = g0Var.f312030g;
            this.f311977e = 2 | this.f311977e;
            this.f311979g = i18;
        }
        if ((i16 & 4) == 4) {
            f0 f0Var = g0Var.f312031h;
            f0Var.getClass();
            this.f311977e = 4 | this.f311977e;
            this.f311980h = f0Var;
        }
        if ((g0Var.f312028e & 8) == 8) {
            l1 l1Var2 = g0Var.f312032i;
            if ((this.f311977e & 8) != 8 || (l1Var = this.f311981i) == l1.f312154z) {
                this.f311981i = l1Var2;
            } else {
                k1 k1VarM = l1.m(l1Var);
                k1VarM.b(l1Var2);
                this.f311981i = k1VarM.d();
            }
            this.f311977e |= 8;
        }
        if ((g0Var.f312028e & 16) == 16) {
            int i19 = g0Var.f312033m;
            this.f311977e = 16 | this.f311977e;
            this.f311982m = i19;
        }
        if (!g0Var.f312034n.isEmpty()) {
            if (this.f311983n.isEmpty()) {
                this.f311983n = g0Var.f312034n;
                this.f311977e &= -33;
            } else {
                if ((this.f311977e & 32) != 32) {
                    this.f311983n = new ArrayList(this.f311983n);
                    this.f311977e |= 32;
                }
                this.f311983n.addAll(g0Var.f312034n);
            }
        }
        if (!g0Var.f312035o.isEmpty()) {
            if (this.f311984o.isEmpty()) {
                this.f311984o = g0Var.f312035o;
                this.f311977e &= -65;
            } else {
                if ((this.f311977e & 64) != 64) {
                    this.f311984o = new ArrayList(this.f311984o);
                    this.f311977e |= 64;
                }
                this.f311984o.addAll(g0Var.f312035o);
            }
        }
        this.f373507d = this.f373507d.e(g0Var.f312027d);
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
            uj5.j0 r0 = nj5.g0.f312026s     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            nj5.d0 r0 = (nj5.d0) r0     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            java.lang.Object r2 = r0.a(r2, r3)     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            nj5.g0 r2 = (nj5.g0) r2     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            r1.d(r2)
            return r1
        Le:
            r2 = move-exception
            goto L18
        L10:
            r2 = move-exception
            uj5.h0 r3 = r2.f373541d     // Catch: java.lang.Throwable -> Le
            nj5.g0 r3 = (nj5.g0) r3     // Catch: java.lang.Throwable -> Le
            throw r2     // Catch: java.lang.Throwable -> L16
        L16:
            r2 = move-exception
            goto L19
        L18:
            r3 = 0
        L19:
            if (r3 == 0) goto L1e
            r1.d(r3)
        L1e:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: nj5.e0.q(uj5.h, uj5.l):uj5.g0");
    }
}
