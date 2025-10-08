package nj5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class w0 extends uj5.p implements uj5.i0 {

    /* renamed from: e, reason: collision with root package name */
    public int f312370e;

    /* renamed from: f, reason: collision with root package name */
    public List f312371f = Collections.emptyList();

    @Override // uj5.p
    public /* bridge */ /* synthetic */ uj5.p b(uj5.v vVar) {
        d((b1) vVar);
        return this;
    }

    @Override // uj5.g0
    public uj5.h0 build() {
        b1 b1VarC = c();
        if (b1VarC.isInitialized()) {
            return b1VarC;
        }
        throw new uj5.x0(b1VarC);
    }

    public b1 c() {
        b1 b1Var = new b1(this, null);
        if ((this.f312370e & 1) == 1) {
            this.f312371f = Collections.unmodifiableList(this.f312371f);
            this.f312370e &= -2;
        }
        b1Var.f311940e = this.f312371f;
        return b1Var;
    }

    public Object clone() {
        w0 w0Var = new w0();
        w0Var.d(c());
        return w0Var;
    }

    public w0 d(b1 b1Var) {
        if (b1Var == b1.f311937h) {
            return this;
        }
        if (!b1Var.f311940e.isEmpty()) {
            if (this.f312371f.isEmpty()) {
                this.f312371f = b1Var.f311940e;
                this.f312370e &= -2;
            } else {
                if ((this.f312370e & 1) != 1) {
                    this.f312371f = new ArrayList(this.f312371f);
                    this.f312370e |= 1;
                }
                this.f312371f.addAll(b1Var.f311940e);
            }
        }
        this.f373507d = this.f373507d.e(b1Var.f311939d);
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
            uj5.j0 r0 = nj5.b1.f311938i     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            nj5.v0 r0 = (nj5.v0) r0     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            java.lang.Object r2 = r0.a(r2, r3)     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            nj5.b1 r2 = (nj5.b1) r2     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            r1.d(r2)
            return r1
        Le:
            r2 = move-exception
            goto L18
        L10:
            r2 = move-exception
            uj5.h0 r3 = r2.f373541d     // Catch: java.lang.Throwable -> Le
            nj5.b1 r3 = (nj5.b1) r3     // Catch: java.lang.Throwable -> Le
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
        throw new UnsupportedOperationException("Method not decompiled: nj5.w0.q(uj5.h, uj5.l):uj5.g0");
    }
}
