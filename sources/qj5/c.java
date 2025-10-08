package qj5;

import uj5.h0;
import uj5.i0;
import uj5.v;
import uj5.x0;

/* loaded from: classes14.dex */
public final class c extends uj5.p implements i0 {

    /* renamed from: e */
    public int f337611e;

    /* renamed from: f */
    public int f337612f;

    /* renamed from: g */
    public int f337613g;

    @Override // uj5.p
    public /* bridge */ /* synthetic */ uj5.p b(v vVar) {
        d((d) vVar);
        return this;
    }

    @Override // uj5.g0
    public h0 build() {
        d dVarC = c();
        if (dVarC.isInitialized()) {
            return dVarC;
        }
        throw new x0(dVarC);
    }

    public d c() {
        d dVar = new d(this, null);
        int i16 = this.f337611e;
        int i17 = (i16 & 1) != 1 ? 0 : 1;
        dVar.f337618f = this.f337612f;
        if ((i16 & 2) == 2) {
            i17 |= 2;
        }
        dVar.f337619g = this.f337613g;
        dVar.f337617e = i17;
        return dVar;
    }

    public Object clone() {
        c cVar = new c();
        cVar.d(c());
        return cVar;
    }

    public c d(d dVar) {
        if (dVar == d.f337614m) {
            return this;
        }
        int i16 = dVar.f337617e;
        if ((i16 & 1) == 1) {
            int i17 = dVar.f337618f;
            this.f337611e |= 1;
            this.f337612f = i17;
        }
        if ((i16 & 2) == 2) {
            int i18 = dVar.f337619g;
            this.f337611e = 2 | this.f337611e;
            this.f337613g = i18;
        }
        this.f373507d = this.f373507d.e(dVar.f337616d);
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
            uj5.j0 r0 = qj5.d.f337615n     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            qj5.b r0 = (qj5.b) r0     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            java.lang.Object r2 = r0.a(r2, r3)     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            qj5.d r2 = (qj5.d) r2     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            r1.d(r2)
            return r1
        Le:
            r2 = move-exception
            goto L18
        L10:
            r2 = move-exception
            uj5.h0 r3 = r2.f373541d     // Catch: java.lang.Throwable -> Le
            qj5.d r3 = (qj5.d) r3     // Catch: java.lang.Throwable -> Le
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
        throw new UnsupportedOperationException("Method not decompiled: qj5.c.q(uj5.h, uj5.l):uj5.g0");
    }
}
