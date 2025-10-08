package qj5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import uj5.h0;
import uj5.i0;
import uj5.v;
import uj5.x0;

/* loaded from: classes14.dex */
public final class l extends uj5.p implements i0 {

    /* renamed from: e */
    public int f337650e;

    /* renamed from: f */
    public List f337651f = Collections.emptyList();

    /* renamed from: g */
    public List f337652g = Collections.emptyList();

    @Override // uj5.p
    public /* bridge */ /* synthetic */ uj5.p b(v vVar) {
        d((q) vVar);
        return this;
    }

    @Override // uj5.g0
    public h0 build() {
        q qVarC = c();
        if (qVarC.isInitialized()) {
            return qVarC;
        }
        throw new x0(qVarC);
    }

    public q c() {
        q qVar = new q(this, null);
        if ((this.f337650e & 1) == 1) {
            this.f337651f = Collections.unmodifiableList(this.f337651f);
            this.f337650e &= -2;
        }
        qVar.f337682e = this.f337651f;
        if ((this.f337650e & 2) == 2) {
            this.f337652g = Collections.unmodifiableList(this.f337652g);
            this.f337650e &= -3;
        }
        qVar.f337683f = this.f337652g;
        return qVar;
    }

    public Object clone() {
        l lVar = new l();
        lVar.d(c());
        return lVar;
    }

    public l d(q qVar) {
        if (qVar == q.f337679m) {
            return this;
        }
        if (!qVar.f337682e.isEmpty()) {
            if (this.f337651f.isEmpty()) {
                this.f337651f = qVar.f337682e;
                this.f337650e &= -2;
            } else {
                if ((this.f337650e & 1) != 1) {
                    this.f337651f = new ArrayList(this.f337651f);
                    this.f337650e |= 1;
                }
                this.f337651f.addAll(qVar.f337682e);
            }
        }
        if (!qVar.f337683f.isEmpty()) {
            if (this.f337652g.isEmpty()) {
                this.f337652g = qVar.f337683f;
                this.f337650e &= -3;
            } else {
                if ((this.f337650e & 2) != 2) {
                    this.f337652g = new ArrayList(this.f337652g);
                    this.f337650e |= 2;
                }
                this.f337652g.addAll(qVar.f337683f);
            }
        }
        this.f373507d = this.f373507d.e(qVar.f337681d);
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
            uj5.j0 r0 = qj5.q.f337680n     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            qj5.k r0 = (qj5.k) r0     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            java.lang.Object r2 = r0.a(r2, r3)     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            qj5.q r2 = (qj5.q) r2     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            r1.d(r2)
            return r1
        Le:
            r2 = move-exception
            goto L18
        L10:
            r2 = move-exception
            uj5.h0 r3 = r2.f373541d     // Catch: java.lang.Throwable -> Le
            qj5.q r3 = (qj5.q) r3     // Catch: java.lang.Throwable -> Le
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
        throw new UnsupportedOperationException("Method not decompiled: qj5.l.q(uj5.h, uj5.l):uj5.g0");
    }
}
