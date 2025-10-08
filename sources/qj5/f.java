package qj5;

import uj5.h0;
import uj5.i0;
import uj5.v;
import uj5.x0;

/* loaded from: classes14.dex */
public final class f extends uj5.p implements i0 {

    /* renamed from: e */
    public int f337622e;

    /* renamed from: f */
    public int f337623f;

    /* renamed from: g */
    public int f337624g;

    @Override // uj5.p
    public /* bridge */ /* synthetic */ uj5.p b(v vVar) {
        d((g) vVar);
        return this;
    }

    @Override // uj5.g0
    public h0 build() {
        g gVarC = c();
        if (gVarC.isInitialized()) {
            return gVarC;
        }
        throw new x0(gVarC);
    }

    public g c() {
        g gVar = new g(this, null);
        int i16 = this.f337622e;
        int i17 = (i16 & 1) != 1 ? 0 : 1;
        gVar.f337629f = this.f337623f;
        if ((i16 & 2) == 2) {
            i17 |= 2;
        }
        gVar.f337630g = this.f337624g;
        gVar.f337628e = i17;
        return gVar;
    }

    public Object clone() {
        f fVar = new f();
        fVar.d(c());
        return fVar;
    }

    public f d(g gVar) {
        if (gVar == g.f337625m) {
            return this;
        }
        int i16 = gVar.f337628e;
        if ((i16 & 1) == 1) {
            int i17 = gVar.f337629f;
            this.f337622e |= 1;
            this.f337623f = i17;
        }
        if ((i16 & 2) == 2) {
            int i18 = gVar.f337630g;
            this.f337622e = 2 | this.f337622e;
            this.f337624g = i18;
        }
        this.f373507d = this.f373507d.e(gVar.f337627d);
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
            uj5.j0 r0 = qj5.g.f337626n     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            qj5.e r0 = (qj5.e) r0     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            java.lang.Object r2 = r0.a(r2, r3)     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            qj5.g r2 = (qj5.g) r2     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            r1.d(r2)
            return r1
        Le:
            r2 = move-exception
            goto L18
        L10:
            r2 = move-exception
            uj5.h0 r3 = r2.f373541d     // Catch: java.lang.Throwable -> Le
            qj5.g r3 = (qj5.g) r3     // Catch: java.lang.Throwable -> Le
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
        throw new UnsupportedOperationException("Method not decompiled: qj5.f.q(uj5.h, uj5.l):uj5.g0");
    }
}
