package nj5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class t extends uj5.p implements uj5.i0 {

    /* renamed from: e */
    public int f312312e;

    /* renamed from: f */
    public List f312313f = Collections.emptyList();

    @Override // uj5.p
    public /* bridge */ /* synthetic */ uj5.p b(uj5.v vVar) {
        d((u) vVar);
        return this;
    }

    @Override // uj5.g0
    public uj5.h0 build() {
        u uVarC = c();
        if (uVarC.isInitialized()) {
            return uVarC;
        }
        throw new uj5.x0(uVarC);
    }

    public u c() {
        u uVar = new u(this, null);
        if ((this.f312312e & 1) == 1) {
            this.f312313f = Collections.unmodifiableList(this.f312313f);
            this.f312312e &= -2;
        }
        uVar.f312332e = this.f312313f;
        return uVar;
    }

    public Object clone() {
        t tVar = new t();
        tVar.d(c());
        return tVar;
    }

    public t d(u uVar) {
        if (uVar == u.f312329h) {
            return this;
        }
        if (!uVar.f312332e.isEmpty()) {
            if (this.f312313f.isEmpty()) {
                this.f312313f = uVar.f312332e;
                this.f312312e &= -2;
            } else {
                if ((this.f312312e & 1) != 1) {
                    this.f312313f = new ArrayList(this.f312313f);
                    this.f312312e |= 1;
                }
                this.f312313f.addAll(uVar.f312332e);
            }
        }
        this.f373507d = this.f373507d.e(uVar.f312331d);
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
            uj5.j0 r0 = nj5.u.f312330i     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            nj5.s r0 = (nj5.s) r0     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            java.lang.Object r2 = r0.a(r2, r3)     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            nj5.u r2 = (nj5.u) r2     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            r1.d(r2)
            return r1
        Le:
            r2 = move-exception
            goto L18
        L10:
            r2 = move-exception
            uj5.h0 r3 = r2.f373541d     // Catch: java.lang.Throwable -> Le
            nj5.u r3 = (nj5.u) r3     // Catch: java.lang.Throwable -> Le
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
        throw new UnsupportedOperationException("Method not decompiled: nj5.t.q(uj5.h, uj5.l):uj5.g0");
    }
}
