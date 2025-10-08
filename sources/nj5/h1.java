package nj5;

/* loaded from: classes14.dex */
public final class h1 extends uj5.p implements uj5.i0 {

    /* renamed from: e, reason: collision with root package name */
    public int f312061e;

    /* renamed from: f, reason: collision with root package name */
    public i1 f312062f = i1.INV;

    /* renamed from: g, reason: collision with root package name */
    public l1 f312063g = l1.f312154z;

    /* renamed from: h, reason: collision with root package name */
    public int f312064h;

    @Override // uj5.p
    public /* bridge */ /* synthetic */ uj5.p b(uj5.v vVar) {
        d((j1) vVar);
        return this;
    }

    @Override // uj5.g0
    public uj5.h0 build() {
        j1 j1VarC = c();
        if (j1VarC.isInitialized()) {
            return j1VarC;
        }
        throw new uj5.x0(j1VarC);
    }

    public j1 c() {
        j1 j1Var = new j1(this, null);
        int i16 = this.f312061e;
        int i17 = (i16 & 1) != 1 ? 0 : 1;
        j1Var.f312122f = this.f312062f;
        if ((i16 & 2) == 2) {
            i17 |= 2;
        }
        j1Var.f312123g = this.f312063g;
        if ((i16 & 4) == 4) {
            i17 |= 4;
        }
        j1Var.f312124h = this.f312064h;
        j1Var.f312121e = i17;
        return j1Var;
    }

    public Object clone() {
        h1 h1Var = new h1();
        h1Var.d(c());
        return h1Var;
    }

    public h1 d(j1 j1Var) {
        l1 l1Var;
        if (j1Var == j1.f312118n) {
            return this;
        }
        if ((j1Var.f312121e & 1) == 1) {
            i1 i1Var = j1Var.f312122f;
            i1Var.getClass();
            this.f312061e |= 1;
            this.f312062f = i1Var;
        }
        if ((j1Var.f312121e & 2) == 2) {
            l1 l1Var2 = j1Var.f312123g;
            if ((this.f312061e & 2) != 2 || (l1Var = this.f312063g) == l1.f312154z) {
                this.f312063g = l1Var2;
            } else {
                k1 k1VarM = l1.m(l1Var);
                k1VarM.b(l1Var2);
                this.f312063g = k1VarM.d();
            }
            this.f312061e |= 2;
        }
        if ((j1Var.f312121e & 4) == 4) {
            int i16 = j1Var.f312124h;
            this.f312061e |= 4;
            this.f312064h = i16;
        }
        this.f373507d = this.f373507d.e(j1Var.f312120d);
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
            uj5.j0 r0 = nj5.j1.f312119o     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            nj5.g1 r0 = (nj5.g1) r0     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            java.lang.Object r2 = r0.a(r2, r3)     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            nj5.j1 r2 = (nj5.j1) r2     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            r1.d(r2)
            return r1
        Le:
            r2 = move-exception
            goto L18
        L10:
            r2 = move-exception
            uj5.h0 r3 = r2.f373541d     // Catch: java.lang.Throwable -> Le
            nj5.j1 r3 = (nj5.j1) r3     // Catch: java.lang.Throwable -> Le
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
        throw new UnsupportedOperationException("Method not decompiled: nj5.h1.q(uj5.h, uj5.l):uj5.g0");
    }
}
