package nj5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class j extends uj5.p implements uj5.i0 {

    /* renamed from: e */
    public int f312096e;

    /* renamed from: f */
    public int f312097f;

    /* renamed from: g */
    public List f312098g = Collections.emptyList();

    @Override // uj5.p
    public /* bridge */ /* synthetic */ uj5.p b(uj5.v vVar) {
        d((k) vVar);
        return this;
    }

    @Override // uj5.g0
    public uj5.h0 build() {
        k kVarC = c();
        if (kVarC.isInitialized()) {
            return kVarC;
        }
        throw new uj5.x0(kVarC);
    }

    public k c() {
        k kVar = new k(this, null);
        int i16 = this.f312096e;
        int i17 = (i16 & 1) != 1 ? 0 : 1;
        kVar.f312131f = this.f312097f;
        if ((i16 & 2) == 2) {
            this.f312098g = Collections.unmodifiableList(this.f312098g);
            this.f312096e &= -3;
        }
        kVar.f312132g = this.f312098g;
        kVar.f312130e = i17;
        return kVar;
    }

    public Object clone() {
        j jVar = new j();
        jVar.d(c());
        return jVar;
    }

    public j d(k kVar) {
        if (kVar == k.f312127m) {
            return this;
        }
        if ((kVar.f312130e & 1) == 1) {
            int i16 = kVar.f312131f;
            this.f312096e = 1 | this.f312096e;
            this.f312097f = i16;
        }
        if (!kVar.f312132g.isEmpty()) {
            if (this.f312098g.isEmpty()) {
                this.f312098g = kVar.f312132g;
                this.f312096e &= -3;
            } else {
                if ((this.f312096e & 2) != 2) {
                    this.f312098g = new ArrayList(this.f312098g);
                    this.f312096e |= 2;
                }
                this.f312098g.addAll(kVar.f312132g);
            }
        }
        this.f373507d = this.f373507d.e(kVar.f312129d);
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x001d  */
    @Override // uj5.g0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public uj5.g0 q(uj5.h r2, uj5.l r3) throws java.lang.Throwable {
        /*
            r1 = this;
            uj5.j0 r0 = nj5.k.f312128n     // Catch: java.lang.Throwable -> L10 uj5.z -> L12
            nj5.b r0 = (nj5.b) r0     // Catch: java.lang.Throwable -> L10 uj5.z -> L12
            java.lang.Object r2 = r0.a(r2, r3)     // Catch: java.lang.Throwable -> L10 uj5.z -> L12
            nj5.k r2 = (nj5.k) r2     // Catch: java.lang.Throwable -> L10 uj5.z -> L12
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
            nj5.k r3 = (nj5.k) r3     // Catch: java.lang.Throwable -> L10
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
        throw new UnsupportedOperationException("Method not decompiled: nj5.j.q(uj5.h, uj5.l):uj5.g0");
    }
}
