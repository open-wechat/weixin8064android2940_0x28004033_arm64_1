package qj5;

import uj5.h0;
import uj5.i0;
import uj5.v;
import uj5.x0;

/* loaded from: classes14.dex */
public final class i extends uj5.p implements i0 {

    /* renamed from: e */
    public int f337633e;

    /* renamed from: f */
    public d f337634f = d.f337614m;

    /* renamed from: g */
    public g f337635g;

    /* renamed from: h */
    public g f337636h;

    /* renamed from: i */
    public g f337637i;

    /* renamed from: m */
    public g f337638m;

    public i() {
        g gVar = g.f337625m;
        this.f337635g = gVar;
        this.f337636h = gVar;
        this.f337637i = gVar;
        this.f337638m = gVar;
    }

    @Override // uj5.p
    public /* bridge */ /* synthetic */ uj5.p b(v vVar) {
        d((j) vVar);
        return this;
    }

    @Override // uj5.g0
    public h0 build() {
        j jVarC = c();
        if (jVarC.isInitialized()) {
            return jVarC;
        }
        throw new x0(jVarC);
    }

    public j c() {
        j jVar = new j(this, null);
        int i16 = this.f337633e;
        int i17 = (i16 & 1) != 1 ? 0 : 1;
        jVar.f337643f = this.f337634f;
        if ((i16 & 2) == 2) {
            i17 |= 2;
        }
        jVar.f337644g = this.f337635g;
        if ((i16 & 4) == 4) {
            i17 |= 4;
        }
        jVar.f337645h = this.f337636h;
        if ((i16 & 8) == 8) {
            i17 |= 8;
        }
        jVar.f337646i = this.f337637i;
        if ((i16 & 16) == 16) {
            i17 |= 16;
        }
        jVar.f337647m = this.f337638m;
        jVar.f337642e = i17;
        return jVar;
    }

    public Object clone() {
        i iVar = new i();
        iVar.d(c());
        return iVar;
    }

    public i d(j jVar) {
        g gVar;
        g gVar2;
        g gVar3;
        g gVar4;
        d dVar;
        if (jVar == j.f337639p) {
            return this;
        }
        if ((jVar.f337642e & 1) == 1) {
            d dVar2 = jVar.f337643f;
            if ((this.f337633e & 1) != 1 || (dVar = this.f337634f) == d.f337614m) {
                this.f337634f = dVar2;
            } else {
                c cVar = new c();
                cVar.d(dVar);
                cVar.d(dVar2);
                this.f337634f = cVar.c();
            }
            this.f337633e |= 1;
        }
        if ((jVar.f337642e & 2) == 2) {
            g gVar5 = jVar.f337644g;
            if ((this.f337633e & 2) != 2 || (gVar4 = this.f337635g) == g.f337625m) {
                this.f337635g = gVar5;
            } else {
                f fVarD = g.d(gVar4);
                fVarD.d(gVar5);
                this.f337635g = fVarD.c();
            }
            this.f337633e |= 2;
        }
        if ((jVar.f337642e & 4) == 4) {
            g gVar6 = jVar.f337645h;
            if ((this.f337633e & 4) != 4 || (gVar3 = this.f337636h) == g.f337625m) {
                this.f337636h = gVar6;
            } else {
                f fVarD2 = g.d(gVar3);
                fVarD2.d(gVar6);
                this.f337636h = fVarD2.c();
            }
            this.f337633e |= 4;
        }
        if ((jVar.f337642e & 8) == 8) {
            g gVar7 = jVar.f337646i;
            if ((this.f337633e & 8) != 8 || (gVar2 = this.f337637i) == g.f337625m) {
                this.f337637i = gVar7;
            } else {
                f fVarD3 = g.d(gVar2);
                fVarD3.d(gVar7);
                this.f337637i = fVarD3.c();
            }
            this.f337633e |= 8;
        }
        if ((jVar.f337642e & 16) == 16) {
            g gVar8 = jVar.f337647m;
            if ((this.f337633e & 16) != 16 || (gVar = this.f337638m) == g.f337625m) {
                this.f337638m = gVar8;
            } else {
                f fVarD4 = g.d(gVar);
                fVarD4.d(gVar8);
                this.f337638m = fVarD4.c();
            }
            this.f337633e |= 16;
        }
        this.f373507d = this.f373507d.e(jVar.f337641d);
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
            uj5.j0 r0 = qj5.j.f337640q     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            qj5.h r0 = (qj5.h) r0     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            java.lang.Object r2 = r0.a(r2, r3)     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            qj5.j r2 = (qj5.j) r2     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            r1.d(r2)
            return r1
        Le:
            r2 = move-exception
            goto L18
        L10:
            r2 = move-exception
            uj5.h0 r3 = r2.f373541d     // Catch: java.lang.Throwable -> Le
            qj5.j r3 = (qj5.j) r3     // Catch: java.lang.Throwable -> Le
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
        throw new UnsupportedOperationException("Method not decompiled: qj5.i.q(uj5.h, uj5.l):uj5.g0");
    }
}
