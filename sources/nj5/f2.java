package nj5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class f2 extends uj5.p implements uj5.i0 {

    /* renamed from: e, reason: collision with root package name */
    public int f312008e;

    /* renamed from: f, reason: collision with root package name */
    public List f312009f = Collections.emptyList();

    @Override // uj5.p
    public /* bridge */ /* synthetic */ uj5.p b(uj5.v vVar) {
        d((g2) vVar);
        return this;
    }

    @Override // uj5.g0
    public uj5.h0 build() {
        g2 g2VarC = c();
        if (g2VarC.isInitialized()) {
            return g2VarC;
        }
        throw new uj5.x0(g2VarC);
    }

    public g2 c() {
        g2 g2Var = new g2(this, null);
        if ((this.f312008e & 1) == 1) {
            this.f312009f = Collections.unmodifiableList(this.f312009f);
            this.f312008e &= -2;
        }
        g2Var.f312041e = this.f312009f;
        return g2Var;
    }

    public Object clone() {
        f2 f2Var = new f2();
        f2Var.d(c());
        return f2Var;
    }

    public f2 d(g2 g2Var) {
        if (g2Var == g2.f312038h) {
            return this;
        }
        if (!g2Var.f312041e.isEmpty()) {
            if (this.f312009f.isEmpty()) {
                this.f312009f = g2Var.f312041e;
                this.f312008e &= -2;
            } else {
                if ((this.f312008e & 1) != 1) {
                    this.f312009f = new ArrayList(this.f312009f);
                    this.f312008e |= 1;
                }
                this.f312009f.addAll(g2Var.f312041e);
            }
        }
        this.f373507d = this.f373507d.e(g2Var.f312040d);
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
            uj5.j0 r0 = nj5.g2.f312039i     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            nj5.e2 r0 = (nj5.e2) r0     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            java.lang.Object r2 = r0.a(r2, r3)     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            nj5.g2 r2 = (nj5.g2) r2     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            r1.d(r2)
            return r1
        Le:
            r2 = move-exception
            goto L18
        L10:
            r2 = move-exception
            uj5.h0 r3 = r2.f373541d     // Catch: java.lang.Throwable -> Le
            nj5.g2 r3 = (nj5.g2) r3     // Catch: java.lang.Throwable -> Le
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
        throw new UnsupportedOperationException("Method not decompiled: nj5.f2.q(uj5.h, uj5.l):uj5.g0");
    }
}
