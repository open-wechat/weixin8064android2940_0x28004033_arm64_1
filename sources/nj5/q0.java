package nj5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class q0 extends uj5.q {

    /* renamed from: g, reason: collision with root package name */
    public int f312263g;

    /* renamed from: h, reason: collision with root package name */
    public e1 f312264h = e1.f311985h;

    /* renamed from: i, reason: collision with root package name */
    public b1 f312265i = b1.f311937h;

    /* renamed from: m, reason: collision with root package name */
    public o0 f312266m = o0.f312233q;

    /* renamed from: n, reason: collision with root package name */
    public List f312267n = Collections.emptyList();

    @Override // uj5.p
    public /* bridge */ /* synthetic */ uj5.p b(uj5.v vVar) {
        e((r0) vVar);
        return this;
    }

    @Override // uj5.g0
    public uj5.h0 build() {
        r0 r0VarD = d();
        if (r0VarD.isInitialized()) {
            return r0VarD;
        }
        throw new uj5.x0(r0VarD);
    }

    public Object clone() {
        q0 q0Var = new q0();
        q0Var.e(d());
        return q0Var;
    }

    public r0 d() {
        r0 r0Var = new r0(this, null);
        int i16 = this.f312263g;
        int i17 = (i16 & 1) != 1 ? 0 : 1;
        r0Var.f312288g = this.f312264h;
        if ((i16 & 2) == 2) {
            i17 |= 2;
        }
        r0Var.f312289h = this.f312265i;
        if ((i16 & 4) == 4) {
            i17 |= 4;
        }
        r0Var.f312290i = this.f312266m;
        if ((i16 & 8) == 8) {
            this.f312267n = Collections.unmodifiableList(this.f312267n);
            this.f312263g &= -9;
        }
        r0Var.f312291m = this.f312267n;
        r0Var.f312287f = i17;
        return r0Var;
    }

    public q0 e(r0 r0Var) {
        o0 o0Var;
        b1 b1Var;
        e1 e1Var;
        if (r0Var == r0.f312284p) {
            return this;
        }
        if ((r0Var.f312287f & 1) == 1) {
            e1 e1Var2 = r0Var.f312288g;
            if ((this.f312263g & 1) != 1 || (e1Var = this.f312264h) == e1.f311985h) {
                this.f312264h = e1Var2;
            } else {
                d1 d1Var = new d1();
                d1Var.d(e1Var);
                d1Var.d(e1Var2);
                this.f312264h = d1Var.c();
            }
            this.f312263g |= 1;
        }
        if ((r0Var.f312287f & 2) == 2) {
            b1 b1Var2 = r0Var.f312289h;
            if ((this.f312263g & 2) != 2 || (b1Var = this.f312265i) == b1.f311937h) {
                this.f312265i = b1Var2;
            } else {
                w0 w0Var = new w0();
                w0Var.d(b1Var);
                w0Var.d(b1Var2);
                this.f312265i = w0Var.c();
            }
            this.f312263g |= 2;
        }
        if ((r0Var.f312287f & 4) == 4) {
            o0 o0Var2 = r0Var.f312290i;
            if ((this.f312263g & 4) != 4 || (o0Var = this.f312266m) == o0.f312233q) {
                this.f312266m = o0Var2;
            } else {
                n0 n0Var = new n0();
                n0Var.e(o0Var);
                n0Var.e(o0Var2);
                this.f312266m = n0Var.d();
            }
            this.f312263g |= 4;
        }
        if (!r0Var.f312291m.isEmpty()) {
            if (this.f312267n.isEmpty()) {
                this.f312267n = r0Var.f312291m;
                this.f312263g &= -9;
            } else {
                if ((this.f312263g & 8) != 8) {
                    this.f312267n = new ArrayList(this.f312267n);
                    this.f312263g |= 8;
                }
                this.f312267n.addAll(r0Var.f312291m);
            }
        }
        c(r0Var);
        this.f373507d = this.f373507d.e(r0Var.f312286e);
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
            uj5.j0 r0 = nj5.r0.f312285q     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            nj5.p0 r0 = (nj5.p0) r0     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            java.lang.Object r2 = r0.a(r2, r3)     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            nj5.r0 r2 = (nj5.r0) r2     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            r1.e(r2)
            return r1
        Le:
            r2 = move-exception
            goto L18
        L10:
            r2 = move-exception
            uj5.h0 r3 = r2.f373541d     // Catch: java.lang.Throwable -> Le
            nj5.r0 r3 = (nj5.r0) r3     // Catch: java.lang.Throwable -> Le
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
        throw new UnsupportedOperationException("Method not decompiled: nj5.q0.q(uj5.h, uj5.l):uj5.g0");
    }
}
