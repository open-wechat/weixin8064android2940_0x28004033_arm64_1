package nj5;

/* loaded from: classes14.dex */
public final class y0 extends uj5.p implements uj5.i0 {

    /* renamed from: e */
    public int f312389e;

    /* renamed from: g */
    public int f312391g;

    /* renamed from: f */
    public int f312390f = -1;

    /* renamed from: h */
    public z0 f312392h = z0.PACKAGE;

    @Override // uj5.p
    public /* bridge */ /* synthetic */ uj5.p b(uj5.v vVar) {
        d((a1) vVar);
        return this;
    }

    @Override // uj5.g0
    public uj5.h0 build() {
        a1 a1VarC = c();
        if (a1VarC.isInitialized()) {
            return a1VarC;
        }
        throw new uj5.x0(a1VarC);
    }

    public a1 c() {
        a1 a1Var = new a1(this, null);
        int i16 = this.f312389e;
        int i17 = (i16 & 1) != 1 ? 0 : 1;
        a1Var.f311923f = this.f312390f;
        if ((i16 & 2) == 2) {
            i17 |= 2;
        }
        a1Var.f311924g = this.f312391g;
        if ((i16 & 4) == 4) {
            i17 |= 4;
        }
        a1Var.f311925h = this.f312392h;
        a1Var.f311922e = i17;
        return a1Var;
    }

    public Object clone() {
        y0 y0Var = new y0();
        y0Var.d(c());
        return y0Var;
    }

    public y0 d(a1 a1Var) {
        if (a1Var == a1.f311919n) {
            return this;
        }
        int i16 = a1Var.f311922e;
        if ((i16 & 1) == 1) {
            int i17 = a1Var.f311923f;
            this.f312389e |= 1;
            this.f312390f = i17;
        }
        if ((i16 & 2) == 2) {
            int i18 = a1Var.f311924g;
            this.f312389e = 2 | this.f312389e;
            this.f312391g = i18;
        }
        if ((i16 & 4) == 4) {
            z0 z0Var = a1Var.f311925h;
            z0Var.getClass();
            this.f312389e = 4 | this.f312389e;
            this.f312392h = z0Var;
        }
        this.f373507d = this.f373507d.e(a1Var.f311921d);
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
            uj5.j0 r0 = nj5.a1.f311920o     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            nj5.x0 r0 = (nj5.x0) r0     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            java.lang.Object r2 = r0.a(r2, r3)     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            nj5.a1 r2 = (nj5.a1) r2     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            r1.d(r2)
            return r1
        Le:
            r2 = move-exception
            goto L18
        L10:
            r2 = move-exception
            uj5.h0 r3 = r2.f373541d     // Catch: java.lang.Throwable -> Le
            nj5.a1 r3 = (nj5.a1) r3     // Catch: java.lang.Throwable -> Le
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
        throw new UnsupportedOperationException("Method not decompiled: nj5.y0.q(uj5.h, uj5.l):uj5.g0");
    }
}
