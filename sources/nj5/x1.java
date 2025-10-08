package nj5;

/* loaded from: classes14.dex */
public final class x1 extends uj5.q {

    /* renamed from: g */
    public int f312377g;

    /* renamed from: h */
    public int f312378h;

    /* renamed from: i */
    public int f312379i;

    /* renamed from: m */
    public l1 f312380m;

    /* renamed from: n */
    public int f312381n;

    /* renamed from: o */
    public l1 f312382o;

    /* renamed from: p */
    public int f312383p;

    public x1() {
        l1 l1Var = l1.f312154z;
        this.f312380m = l1Var;
        this.f312382o = l1Var;
    }

    @Override // uj5.p
    public /* bridge */ /* synthetic */ uj5.p b(uj5.v vVar) {
        e((y1) vVar);
        return this;
    }

    @Override // uj5.g0
    public uj5.h0 build() {
        y1 y1VarD = d();
        if (y1VarD.isInitialized()) {
            return y1VarD;
        }
        throw new uj5.x0(y1VarD);
    }

    public Object clone() {
        x1 x1Var = new x1();
        x1Var.e(d());
        return x1Var;
    }

    public y1 d() {
        y1 y1Var = new y1(this, null);
        int i16 = this.f312377g;
        int i17 = (i16 & 1) != 1 ? 0 : 1;
        y1Var.f312397g = this.f312378h;
        if ((i16 & 2) == 2) {
            i17 |= 2;
        }
        y1Var.f312398h = this.f312379i;
        if ((i16 & 4) == 4) {
            i17 |= 4;
        }
        y1Var.f312399i = this.f312380m;
        if ((i16 & 8) == 8) {
            i17 |= 8;
        }
        y1Var.f312400m = this.f312381n;
        if ((i16 & 16) == 16) {
            i17 |= 16;
        }
        y1Var.f312401n = this.f312382o;
        if ((i16 & 32) == 32) {
            i17 |= 32;
        }
        y1Var.f312402o = this.f312383p;
        y1Var.f312396f = i17;
        return y1Var;
    }

    public x1 e(y1 y1Var) {
        l1 l1Var;
        l1 l1Var2;
        if (y1Var == y1.f312393r) {
            return this;
        }
        int i16 = y1Var.f312396f;
        if ((i16 & 1) == 1) {
            int i17 = y1Var.f312397g;
            this.f312377g |= 1;
            this.f312378h = i17;
        }
        if ((i16 & 2) == 2) {
            int i18 = y1Var.f312398h;
            this.f312377g = 2 | this.f312377g;
            this.f312379i = i18;
        }
        if ((i16 & 4) == 4) {
            l1 l1Var3 = y1Var.f312399i;
            if ((this.f312377g & 4) != 4 || (l1Var2 = this.f312380m) == l1.f312154z) {
                this.f312380m = l1Var3;
            } else {
                k1 k1VarM = l1.m(l1Var2);
                k1VarM.b(l1Var3);
                this.f312380m = k1VarM.d();
            }
            this.f312377g |= 4;
        }
        int i19 = y1Var.f312396f;
        if ((i19 & 8) == 8) {
            int i26 = y1Var.f312400m;
            this.f312377g = 8 | this.f312377g;
            this.f312381n = i26;
        }
        if ((i19 & 16) == 16) {
            l1 l1Var4 = y1Var.f312401n;
            if ((this.f312377g & 16) != 16 || (l1Var = this.f312382o) == l1.f312154z) {
                this.f312382o = l1Var4;
            } else {
                k1 k1VarM2 = l1.m(l1Var);
                k1VarM2.b(l1Var4);
                this.f312382o = k1VarM2.d();
            }
            this.f312377g |= 16;
        }
        if ((y1Var.f312396f & 32) == 32) {
            int i27 = y1Var.f312402o;
            this.f312377g = 32 | this.f312377g;
            this.f312383p = i27;
        }
        c(y1Var);
        this.f373507d = this.f373507d.e(y1Var.f312395e);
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
            uj5.j0 r0 = nj5.y1.f312394s     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            nj5.w1 r0 = (nj5.w1) r0     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            java.lang.Object r2 = r0.a(r2, r3)     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            nj5.y1 r2 = (nj5.y1) r2     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            r1.e(r2)
            return r1
        Le:
            r2 = move-exception
            goto L18
        L10:
            r2 = move-exception
            uj5.h0 r3 = r2.f373541d     // Catch: java.lang.Throwable -> Le
            nj5.y1 r3 = (nj5.y1) r3     // Catch: java.lang.Throwable -> Le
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
        throw new UnsupportedOperationException("Method not decompiled: nj5.x1.q(uj5.h, uj5.l):uj5.g0");
    }
}
