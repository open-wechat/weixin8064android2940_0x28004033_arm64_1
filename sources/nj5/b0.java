package nj5;

/* loaded from: classes14.dex */
public final class b0 extends uj5.q {

    /* renamed from: g */
    public int f311935g;

    /* renamed from: h */
    public int f311936h;

    @Override // uj5.p
    public /* bridge */ /* synthetic */ uj5.p b(uj5.v vVar) {
        d((c0) vVar);
        return this;
    }

    @Override // uj5.g0
    public uj5.h0 build() {
        c0 c0Var = new c0(this, null);
        int i16 = (this.f311935g & 1) != 1 ? 0 : 1;
        c0Var.f311952g = this.f311936h;
        c0Var.f311951f = i16;
        if (c0Var.isInitialized()) {
            return c0Var;
        }
        throw new uj5.x0(c0Var);
    }

    public Object clone() {
        b0 b0Var = new b0();
        c0 c0Var = new c0(this, null);
        int i16 = (this.f311935g & 1) != 1 ? 0 : 1;
        c0Var.f311952g = this.f311936h;
        c0Var.f311951f = i16;
        b0Var.d(c0Var);
        return b0Var;
    }

    public b0 d(c0 c0Var) {
        if (c0Var == c0.f311948m) {
            return this;
        }
        if ((c0Var.f311951f & 1) == 1) {
            int i16 = c0Var.f311952g;
            this.f311935g = 1 | this.f311935g;
            this.f311936h = i16;
        }
        c(c0Var);
        this.f373507d = this.f373507d.e(c0Var.f311950e);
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
            uj5.j0 r0 = nj5.c0.f311949n     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            nj5.a0 r0 = (nj5.a0) r0     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            java.lang.Object r2 = r0.a(r2, r3)     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            nj5.c0 r2 = (nj5.c0) r2     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            r1.d(r2)
            return r1
        Le:
            r2 = move-exception
            goto L18
        L10:
            r2 = move-exception
            uj5.h0 r3 = r2.f373541d     // Catch: java.lang.Throwable -> Le
            nj5.c0 r3 = (nj5.c0) r3     // Catch: java.lang.Throwable -> Le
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
        throw new UnsupportedOperationException("Method not decompiled: nj5.b0.q(uj5.h, uj5.l):uj5.g0");
    }
}
