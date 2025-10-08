package nj5;

/* loaded from: classes14.dex */
public final class d1 extends uj5.p implements uj5.i0 {

    /* renamed from: e, reason: collision with root package name */
    public int f311963e;

    /* renamed from: f, reason: collision with root package name */
    public uj5.c0 f311964f = uj5.b0.f373440e;

    @Override // uj5.p
    public /* bridge */ /* synthetic */ uj5.p b(uj5.v vVar) {
        d((e1) vVar);
        return this;
    }

    @Override // uj5.g0
    public uj5.h0 build() {
        e1 e1VarC = c();
        if (e1VarC.isInitialized()) {
            return e1VarC;
        }
        throw new uj5.x0(e1VarC);
    }

    public e1 c() {
        e1 e1Var = new e1(this, null);
        if ((this.f311963e & 1) == 1) {
            this.f311964f = this.f311964f.b();
            this.f311963e &= -2;
        }
        e1Var.f311988e = this.f311964f;
        return e1Var;
    }

    public Object clone() {
        d1 d1Var = new d1();
        d1Var.d(c());
        return d1Var;
    }

    public d1 d(e1 e1Var) {
        if (e1Var == e1.f311985h) {
            return this;
        }
        if (!e1Var.f311988e.isEmpty()) {
            if (this.f311964f.isEmpty()) {
                this.f311964f = e1Var.f311988e;
                this.f311963e &= -2;
            } else {
                if ((this.f311963e & 1) != 1) {
                    this.f311964f = new uj5.b0(this.f311964f);
                    this.f311963e |= 1;
                }
                this.f311964f.addAll(e1Var.f311988e);
            }
        }
        this.f373507d = this.f373507d.e(e1Var.f311987d);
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
            uj5.j0 r0 = nj5.e1.f311986i     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            nj5.c1 r0 = (nj5.c1) r0     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            java.lang.Object r2 = r0.a(r2, r3)     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            nj5.e1 r2 = (nj5.e1) r2     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            r1.d(r2)
            return r1
        Le:
            r2 = move-exception
            goto L18
        L10:
            r2 = move-exception
            uj5.h0 r3 = r2.f373541d     // Catch: java.lang.Throwable -> Le
            nj5.e1 r3 = (nj5.e1) r3     // Catch: java.lang.Throwable -> Le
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
        throw new UnsupportedOperationException("Method not decompiled: nj5.d1.q(uj5.h, uj5.l):uj5.g0");
    }
}
