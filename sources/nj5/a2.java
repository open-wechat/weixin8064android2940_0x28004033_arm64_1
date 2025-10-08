package nj5;

/* loaded from: classes14.dex */
public final class a2 extends uj5.p implements uj5.i0 {

    /* renamed from: e */
    public int f311928e;

    /* renamed from: f */
    public int f311929f;

    /* renamed from: g */
    public int f311930g;

    /* renamed from: i */
    public int f311932i;

    /* renamed from: m */
    public int f311933m;

    /* renamed from: h */
    public b2 f311931h = b2.ERROR;

    /* renamed from: n */
    public c2 f311934n = c2.LANGUAGE_VERSION;

    @Override // uj5.p
    public /* bridge */ /* synthetic */ uj5.p b(uj5.v vVar) {
        d((d2) vVar);
        return this;
    }

    @Override // uj5.g0
    public uj5.h0 build() {
        d2 d2VarC = c();
        if (d2VarC.isInitialized()) {
            return d2VarC;
        }
        throw new uj5.x0(d2VarC);
    }

    public d2 c() {
        d2 d2Var = new d2(this, null);
        int i16 = this.f311928e;
        int i17 = (i16 & 1) != 1 ? 0 : 1;
        d2Var.f311969f = this.f311929f;
        if ((i16 & 2) == 2) {
            i17 |= 2;
        }
        d2Var.f311970g = this.f311930g;
        if ((i16 & 4) == 4) {
            i17 |= 4;
        }
        d2Var.f311971h = this.f311931h;
        if ((i16 & 8) == 8) {
            i17 |= 8;
        }
        d2Var.f311972i = this.f311932i;
        if ((i16 & 16) == 16) {
            i17 |= 16;
        }
        d2Var.f311973m = this.f311933m;
        if ((i16 & 32) == 32) {
            i17 |= 32;
        }
        d2Var.f311974n = this.f311934n;
        d2Var.f311968e = i17;
        return d2Var;
    }

    public Object clone() {
        a2 a2Var = new a2();
        a2Var.d(c());
        return a2Var;
    }

    public a2 d(d2 d2Var) {
        if (d2Var == d2.f311965q) {
            return this;
        }
        int i16 = d2Var.f311968e;
        if ((i16 & 1) == 1) {
            int i17 = d2Var.f311969f;
            this.f311928e |= 1;
            this.f311929f = i17;
        }
        if ((i16 & 2) == 2) {
            int i18 = d2Var.f311970g;
            this.f311928e = 2 | this.f311928e;
            this.f311930g = i18;
        }
        if ((i16 & 4) == 4) {
            b2 b2Var = d2Var.f311971h;
            b2Var.getClass();
            this.f311928e = 4 | this.f311928e;
            this.f311931h = b2Var;
        }
        int i19 = d2Var.f311968e;
        if ((i19 & 8) == 8) {
            int i26 = d2Var.f311972i;
            this.f311928e = 8 | this.f311928e;
            this.f311932i = i26;
        }
        if ((i19 & 16) == 16) {
            int i27 = d2Var.f311973m;
            this.f311928e = 16 | this.f311928e;
            this.f311933m = i27;
        }
        if ((i19 & 32) == 32) {
            c2 c2Var = d2Var.f311974n;
            c2Var.getClass();
            this.f311928e = 32 | this.f311928e;
            this.f311934n = c2Var;
        }
        this.f373507d = this.f373507d.e(d2Var.f311967d);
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
            uj5.j0 r0 = nj5.d2.f311966r     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            nj5.z1 r0 = (nj5.z1) r0     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            java.lang.Object r2 = r0.a(r2, r3)     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            nj5.d2 r2 = (nj5.d2) r2     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            r1.d(r2)
            return r1
        Le:
            r2 = move-exception
            goto L18
        L10:
            r2 = move-exception
            uj5.h0 r3 = r2.f373541d     // Catch: java.lang.Throwable -> Le
            nj5.d2 r3 = (nj5.d2) r3     // Catch: java.lang.Throwable -> Le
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
        throw new UnsupportedOperationException("Method not decompiled: nj5.a2.q(uj5.h, uj5.l):uj5.g0");
    }
}
