package nj5;

/* loaded from: classes14.dex */
public final class d extends uj5.p implements uj5.i0 {

    /* renamed from: e, reason: collision with root package name */
    public int f311960e;

    /* renamed from: f, reason: collision with root package name */
    public int f311961f;

    /* renamed from: g, reason: collision with root package name */
    public h f311962g = h.f312044v;

    @Override // uj5.p
    public /* bridge */ /* synthetic */ uj5.p b(uj5.v vVar) {
        d((i) vVar);
        return this;
    }

    @Override // uj5.g0
    public uj5.h0 build() {
        i iVarC = c();
        if (iVarC.isInitialized()) {
            return iVarC;
        }
        throw new uj5.x0(iVarC);
    }

    public i c() {
        i iVar = new i(this, null);
        int i16 = this.f311960e;
        int i17 = (i16 & 1) != 1 ? 0 : 1;
        iVar.f312071f = this.f311961f;
        if ((i16 & 2) == 2) {
            i17 |= 2;
        }
        iVar.f312072g = this.f311962g;
        iVar.f312070e = i17;
        return iVar;
    }

    public Object clone() {
        d dVar = new d();
        dVar.d(c());
        return dVar;
    }

    public d d(i iVar) {
        h hVar;
        if (iVar == i.f312067m) {
            return this;
        }
        int i16 = iVar.f312070e;
        if ((i16 & 1) == 1) {
            int i17 = iVar.f312071f;
            this.f311960e |= 1;
            this.f311961f = i17;
        }
        if ((i16 & 2) == 2) {
            h hVar2 = iVar.f312072g;
            if ((this.f311960e & 2) != 2 || (hVar = this.f311962g) == h.f312044v) {
                this.f311962g = hVar2;
            } else {
                f fVar = new f();
                fVar.d(hVar);
                fVar.d(hVar2);
                this.f311962g = fVar.c();
            }
            this.f311960e |= 2;
        }
        this.f373507d = this.f373507d.e(iVar.f312069d);
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
    @Override // uj5.g0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public uj5.g0 q(uj5.h r2, uj5.l r3) throws java.lang.Throwable {
        /*
            r1 = this;
            uj5.j0 r0 = nj5.i.f312068n     // Catch: java.lang.Throwable -> L10 uj5.z -> L12
            nj5.c r0 = (nj5.c) r0     // Catch: java.lang.Throwable -> L10 uj5.z -> L12
            java.lang.Object r2 = r0.a(r2, r3)     // Catch: java.lang.Throwable -> L10 uj5.z -> L12
            nj5.i r2 = (nj5.i) r2     // Catch: java.lang.Throwable -> L10 uj5.z -> L12
            if (r2 == 0) goto Lf
            r1.d(r2)
        Lf:
            return r1
        L10:
            r2 = move-exception
            goto L1a
        L12:
            r2 = move-exception
            uj5.h0 r3 = r2.f373541d     // Catch: java.lang.Throwable -> L10
            nj5.i r3 = (nj5.i) r3     // Catch: java.lang.Throwable -> L10
            throw r2     // Catch: java.lang.Throwable -> L18
        L18:
            r2 = move-exception
            goto L1b
        L1a:
            r3 = 0
        L1b:
            if (r3 == 0) goto L20
            r1.d(r3)
        L20:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: nj5.d.q(uj5.h, uj5.l):uj5.g0");
    }
}
