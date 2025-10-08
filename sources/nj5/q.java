package nj5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class q extends uj5.q {

    /* renamed from: g */
    public int f312259g;

    /* renamed from: h */
    public int f312260h = 6;

    /* renamed from: i */
    public List f312261i = Collections.emptyList();

    /* renamed from: m */
    public List f312262m = Collections.emptyList();

    @Override // uj5.p
    public /* bridge */ /* synthetic */ uj5.p b(uj5.v vVar) {
        e((r) vVar);
        return this;
    }

    @Override // uj5.g0
    public uj5.h0 build() {
        r rVarD = d();
        if (rVarD.isInitialized()) {
            return rVarD;
        }
        throw new uj5.x0(rVarD);
    }

    public Object clone() {
        q qVar = new q();
        qVar.e(d());
        return qVar;
    }

    public r d() {
        r rVar = new r(this, null);
        int i16 = this.f312259g;
        int i17 = (i16 & 1) != 1 ? 0 : 1;
        rVar.f312279g = this.f312260h;
        if ((i16 & 2) == 2) {
            this.f312261i = Collections.unmodifiableList(this.f312261i);
            this.f312259g &= -3;
        }
        rVar.f312280h = this.f312261i;
        if ((this.f312259g & 4) == 4) {
            this.f312262m = Collections.unmodifiableList(this.f312262m);
            this.f312259g &= -5;
        }
        rVar.f312281i = this.f312262m;
        rVar.f312278f = i17;
        return rVar;
    }

    public q e(r rVar) {
        if (rVar == r.f312275o) {
            return this;
        }
        if ((rVar.f312278f & 1) == 1) {
            int i16 = rVar.f312279g;
            this.f312259g = 1 | this.f312259g;
            this.f312260h = i16;
        }
        if (!rVar.f312280h.isEmpty()) {
            if (this.f312261i.isEmpty()) {
                this.f312261i = rVar.f312280h;
                this.f312259g &= -3;
            } else {
                if ((this.f312259g & 2) != 2) {
                    this.f312261i = new ArrayList(this.f312261i);
                    this.f312259g |= 2;
                }
                this.f312261i.addAll(rVar.f312280h);
            }
        }
        if (!rVar.f312281i.isEmpty()) {
            if (this.f312262m.isEmpty()) {
                this.f312262m = rVar.f312281i;
                this.f312259g &= -5;
            } else {
                if ((this.f312259g & 4) != 4) {
                    this.f312262m = new ArrayList(this.f312262m);
                    this.f312259g |= 4;
                }
                this.f312262m.addAll(rVar.f312281i);
            }
        }
        c(rVar);
        this.f373507d = this.f373507d.e(rVar.f312277e);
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
            uj5.j0 r0 = nj5.r.f312276p     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            nj5.p r0 = (nj5.p) r0     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            java.lang.Object r2 = r0.a(r2, r3)     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            nj5.r r2 = (nj5.r) r2     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            r1.e(r2)
            return r1
        Le:
            r2 = move-exception
            goto L18
        L10:
            r2 = move-exception
            uj5.h0 r3 = r2.f373541d     // Catch: java.lang.Throwable -> Le
            nj5.r r3 = (nj5.r) r3     // Catch: java.lang.Throwable -> Le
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
        throw new UnsupportedOperationException("Method not decompiled: nj5.q.q(uj5.h, uj5.l):uj5.g0");
    }
}
