package nj5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class u1 extends uj5.p implements uj5.i0 {

    /* renamed from: e */
    public int f312354e;

    /* renamed from: f */
    public List f312355f = Collections.emptyList();

    /* renamed from: g */
    public int f312356g = -1;

    @Override // uj5.p
    public /* bridge */ /* synthetic */ uj5.p b(uj5.v vVar) {
        d((v1) vVar);
        return this;
    }

    @Override // uj5.g0
    public uj5.h0 build() {
        v1 v1VarC = c();
        if (v1VarC.isInitialized()) {
            return v1VarC;
        }
        throw new uj5.x0(v1VarC);
    }

    public v1 c() {
        v1 v1Var = new v1(this, null);
        int i16 = this.f312354e;
        if ((i16 & 1) == 1) {
            this.f312355f = Collections.unmodifiableList(this.f312355f);
            this.f312354e &= -2;
        }
        v1Var.f312361f = this.f312355f;
        int i17 = (i16 & 2) != 2 ? 0 : 1;
        v1Var.f312362g = this.f312356g;
        v1Var.f312360e = i17;
        return v1Var;
    }

    public Object clone() {
        u1 u1Var = new u1();
        u1Var.d(c());
        return u1Var;
    }

    public u1 d(v1 v1Var) {
        if (v1Var == v1.f312357m) {
            return this;
        }
        if (!v1Var.f312361f.isEmpty()) {
            if (this.f312355f.isEmpty()) {
                this.f312355f = v1Var.f312361f;
                this.f312354e &= -2;
            } else {
                if ((this.f312354e & 1) != 1) {
                    this.f312355f = new ArrayList(this.f312355f);
                    this.f312354e |= 1;
                }
                this.f312355f.addAll(v1Var.f312361f);
            }
        }
        if ((v1Var.f312360e & 1) == 1) {
            int i16 = v1Var.f312362g;
            this.f312354e |= 2;
            this.f312356g = i16;
        }
        this.f373507d = this.f373507d.e(v1Var.f312359d);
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
            uj5.j0 r0 = nj5.v1.f312358n     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            nj5.t1 r0 = (nj5.t1) r0     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            java.lang.Object r2 = r0.a(r2, r3)     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            nj5.v1 r2 = (nj5.v1) r2     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            r1.d(r2)
            return r1
        Le:
            r2 = move-exception
            goto L18
        L10:
            r2 = move-exception
            uj5.h0 r3 = r2.f373541d     // Catch: java.lang.Throwable -> Le
            nj5.v1 r3 = (nj5.v1) r3     // Catch: java.lang.Throwable -> Le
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
        throw new UnsupportedOperationException("Method not decompiled: nj5.u1.q(uj5.h, uj5.l):uj5.g0");
    }
}
