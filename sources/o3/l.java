package o3;

import java.util.ArrayList;

/* loaded from: classes15.dex */
public class l extends i {

    /* renamed from: i0 */
    public float f316207i0 = -1.0f;

    /* renamed from: j0 */
    public int f316208j0 = -1;

    /* renamed from: k0 */
    public int f316209k0 = -1;

    /* renamed from: l0 */
    public g f316210l0 = this.f316174t;

    /* renamed from: m0 */
    public int f316211m0 = 0;

    public l() {
        this.B.clear();
        this.B.add(this.f316210l0);
        int length = this.A.length;
        for (int i16 = 0; i16 < length; i16++) {
            this.A[i16] = this.f316210l0;
        }
    }

    public void A(int i16) {
        if (this.f316211m0 == i16) {
            return;
        }
        this.f316211m0 = i16;
        ArrayList arrayList = this.B;
        arrayList.clear();
        if (this.f316211m0 == 1) {
            this.f316210l0 = this.f316173s;
        } else {
            this.f316210l0 = this.f316174t;
        }
        arrayList.add(this.f316210l0);
        g[] gVarArr = this.A;
        int length = gVarArr.length;
        for (int i17 = 0; i17 < length; i17++) {
            gVarArr[i17] = this.f316210l0;
        }
    }

    @Override // o3.i
    public void a(n3.f fVar) {
        j jVar = (j) this.D;
        if (jVar == null) {
            return;
        }
        g gVarF = jVar.f(f.LEFT);
        g gVarF2 = jVar.f(f.RIGHT);
        i iVar = this.D;
        h hVar = h.WRAP_CONTENT;
        boolean z16 = iVar != null && iVar.C[0] == hVar;
        if (this.f316211m0 == 0) {
            gVarF = jVar.f(f.TOP);
            gVarF2 = jVar.f(f.BOTTOM);
            i iVar2 = this.D;
            z16 = iVar2 != null && iVar2.C[1] == hVar;
        }
        if (this.f316208j0 != -1) {
            n3.j jVarJ = fVar.j(this.f316210l0);
            fVar.d(jVarJ, fVar.j(gVarF), this.f316208j0, 6);
            if (z16) {
                fVar.f(fVar.j(gVarF2), jVarJ, 0, 5);
                return;
            }
            return;
        }
        if (this.f316209k0 != -1) {
            n3.j jVarJ2 = fVar.j(this.f316210l0);
            n3.j jVarJ3 = fVar.j(gVarF2);
            fVar.d(jVarJ2, jVarJ3, -this.f316209k0, 6);
            if (z16) {
                fVar.f(jVarJ2, fVar.j(gVarF), 0, 5);
                fVar.f(jVarJ3, jVarJ2, 0, 5);
                return;
            }
            return;
        }
        if (this.f316207i0 != -1.0f) {
            n3.j jVarJ4 = fVar.j(this.f316210l0);
            n3.j jVarJ5 = fVar.j(gVarF);
            n3.j jVarJ6 = fVar.j(gVarF2);
            float f16 = this.f316207i0;
            n3.b bVarK = fVar.k();
            n3.a aVar = bVarK.f308551c;
            aVar.f(jVarJ4, -1.0f);
            aVar.f(jVarJ5, 1.0f - f16);
            aVar.f(jVarJ6, f16);
            fVar.c(bVarK);
        }
    }

    @Override // o3.i
    public boolean b() {
        return true;
    }

    @Override // o3.i
    public void c(int i16) {
        i iVar = this.D;
        if (iVar == null) {
            return;
        }
        int i17 = this.f316211m0;
        h hVar = h.FIXED;
        g gVar = this.f316176v;
        g gVar2 = this.f316174t;
        g gVar3 = this.f316175u;
        g gVar4 = this.f316173s;
        h[] hVarArr = iVar.C;
        g gVar5 = iVar.f316174t;
        g gVar6 = iVar.f316173s;
        if (i17 == 1) {
            gVar2.f316132a.g(1, gVar5.f316132a, 0);
            gVar.f316132a.g(1, gVar5.f316132a, 0);
            int i18 = this.f316208j0;
            if (i18 != -1) {
                gVar4.f316132a.g(1, gVar6.f316132a, i18);
                gVar3.f316132a.g(1, gVar6.f316132a, this.f316208j0);
                return;
            }
            int i19 = this.f316209k0;
            if (i19 != -1) {
                o oVar = gVar4.f316132a;
                g gVar7 = iVar.f316175u;
                oVar.g(1, gVar7.f316132a, -i19);
                gVar3.f316132a.g(1, gVar7.f316132a, -this.f316209k0);
                return;
            }
            float f16 = this.f316207i0;
            if (f16 == -1.0f || hVarArr[0] != hVar) {
                return;
            }
            int i26 = (int) (iVar.E * f16);
            gVar4.f316132a.g(1, gVar6.f316132a, i26);
            gVar3.f316132a.g(1, gVar6.f316132a, i26);
            return;
        }
        gVar4.f316132a.g(1, gVar6.f316132a, 0);
        gVar3.f316132a.g(1, gVar6.f316132a, 0);
        int i27 = this.f316208j0;
        if (i27 != -1) {
            gVar2.f316132a.g(1, gVar5.f316132a, i27);
            gVar.f316132a.g(1, gVar5.f316132a, this.f316208j0);
            return;
        }
        int i28 = this.f316209k0;
        if (i28 != -1) {
            o oVar2 = gVar2.f316132a;
            g gVar8 = iVar.f316176v;
            oVar2.g(1, gVar8.f316132a, -i28);
            gVar.f316132a.g(1, gVar8.f316132a, -this.f316209k0);
            return;
        }
        float f17 = this.f316207i0;
        if (f17 == -1.0f || hVarArr[1] != hVar) {
            return;
        }
        int i29 = (int) (iVar.F * f17);
        gVar2.f316132a.g(1, gVar5.f316132a, i29);
        gVar.f316132a.g(1, gVar5.f316132a, i29);
    }

    @Override // o3.i
    public g f(f fVar) {
        switch (fVar) {
            case NONE:
            case BASELINE:
            case CENTER:
            case CENTER_X:
            case CENTER_Y:
                return null;
            case LEFT:
            case RIGHT:
                if (this.f316211m0 == 1) {
                    return this.f316210l0;
                }
                break;
            case TOP:
            case BOTTOM:
                if (this.f316211m0 == 0) {
                    return this.f316210l0;
                }
                break;
        }
        throw new AssertionError(fVar.name());
    }

    @Override // o3.i
    public ArrayList g() {
        return this.B;
    }

    @Override // o3.i
    public void z(n3.f fVar) {
        if (this.D == null) {
            return;
        }
        int iM = fVar.m(this.f316210l0);
        if (this.f316211m0 == 1) {
            this.I = iM;
            this.f316146J = 0;
            t(this.D.h());
            x(0);
            return;
        }
        this.I = 0;
        this.f316146J = iM;
        x(this.D.l());
        t(0);
    }
}
