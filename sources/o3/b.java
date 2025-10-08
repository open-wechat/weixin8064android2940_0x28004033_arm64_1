package o3;

import java.util.ArrayList;

/* loaded from: classes15.dex */
public class b extends m {

    /* renamed from: k0, reason: collision with root package name */
    public int f316100k0 = 0;

    /* renamed from: l0, reason: collision with root package name */
    public final ArrayList f316101l0 = new ArrayList(4);

    /* renamed from: m0, reason: collision with root package name */
    public boolean f316102m0 = true;

    @Override // o3.i
    public void a(n3.f fVar) {
        boolean z16;
        g[] gVarArr = this.A;
        g gVar = this.f316173s;
        gVarArr[0] = gVar;
        int i16 = 2;
        g gVar2 = this.f316174t;
        gVarArr[2] = gVar2;
        g gVar3 = this.f316175u;
        gVarArr[1] = gVar3;
        g gVar4 = this.f316176v;
        gVarArr[3] = gVar4;
        for (g gVar5 : gVarArr) {
            gVar5.f316140i = fVar.j(gVar5);
        }
        int i17 = this.f316100k0;
        if (i17 < 0 || i17 >= 4) {
            return;
        }
        g gVar6 = gVarArr[i17];
        for (int i18 = 0; i18 < this.f316213j0; i18++) {
            i iVar = this.f316212i0[i18];
            if (this.f316102m0 || iVar.b()) {
                int i19 = this.f316100k0;
                h hVar = h.MATCH_CONSTRAINT;
                if (((i19 == 0 || i19 == 1) && iVar.C[0] == hVar) || ((i19 == 2 || i19 == 3) && iVar.C[1] == hVar)) {
                    z16 = true;
                    break;
                }
            }
        }
        z16 = false;
        int i26 = this.f316100k0;
        h hVar2 = h.WRAP_CONTENT;
        if (i26 == 0 || i26 == 1 ? this.D.C[0] == hVar2 : this.D.C[1] == hVar2) {
            z16 = false;
        }
        int i27 = 0;
        while (i27 < this.f316213j0) {
            i iVar2 = this.f316212i0[i27];
            if (this.f316102m0 || iVar2.b()) {
                n3.j jVarJ = fVar.j(iVar2.A[this.f316100k0]);
                int i28 = this.f316100k0;
                iVar2.A[i28].f316140i = jVarJ;
                if (i28 == 0 || i28 == i16) {
                    n3.j jVar = gVar6.f316140i;
                    n3.b bVarK = fVar.k();
                    n3.j jVarL = fVar.l();
                    jVarL.f308580c = 0;
                    bVarK.c(jVar, jVarJ, jVarL, 0);
                    if (z16) {
                        bVarK.f308551c.f(fVar.i(1, null), (int) (r5.c(jVarL) * (-1.0f)));
                    }
                    fVar.c(bVarK);
                } else {
                    n3.j jVar2 = gVar6.f316140i;
                    n3.b bVarK2 = fVar.k();
                    n3.j jVarL2 = fVar.l();
                    jVarL2.f308580c = 0;
                    bVarK2.b(jVar2, jVarJ, jVarL2, 0);
                    if (z16) {
                        bVarK2.f308551c.f(fVar.i(1, null), (int) (r14.c(jVarL2) * (-1.0f)));
                    }
                    fVar.c(bVarK2);
                }
            }
            i27++;
            i16 = 2;
        }
        int i29 = this.f316100k0;
        if (i29 == 0) {
            fVar.d(gVar3.f316140i, gVar.f316140i, 0, 6);
            if (z16) {
                return;
            }
            fVar.d(gVar.f316140i, this.D.f316175u.f316140i, 0, 5);
            return;
        }
        if (i29 == 1) {
            fVar.d(gVar.f316140i, gVar3.f316140i, 0, 6);
            if (z16) {
                return;
            }
            fVar.d(gVar.f316140i, this.D.f316173s.f316140i, 0, 5);
            return;
        }
        if (i29 == 2) {
            fVar.d(gVar4.f316140i, gVar2.f316140i, 0, 6);
            if (z16) {
                return;
            }
            fVar.d(gVar2.f316140i, this.D.f316176v.f316140i, 0, 5);
            return;
        }
        if (i29 == 3) {
            fVar.d(gVar2.f316140i, gVar4.f316140i, 0, 6);
            if (z16) {
                return;
            }
            fVar.d(gVar2.f316140i, this.D.f316174t.f316140i, 0, 5);
        }
    }

    @Override // o3.i
    public boolean b() {
        return true;
    }

    @Override // o3.i
    public void c(int i16) {
        o oVar;
        i iVar = this.D;
        if (iVar != null && ((j) iVar).D(2)) {
            int i17 = this.f316100k0;
            g gVar = this.f316176v;
            g gVar2 = this.f316174t;
            g gVar3 = this.f316175u;
            g gVar4 = this.f316173s;
            if (i17 == 0) {
                oVar = gVar4.f316132a;
            } else if (i17 == 1) {
                oVar = gVar3.f316132a;
            } else if (i17 == 2) {
                oVar = gVar2.f316132a;
            } else if (i17 != 3) {
                return;
            } else {
                oVar = gVar.f316132a;
            }
            oVar.f316220h = 5;
            if (i17 == 0 || i17 == 1) {
                gVar2.f316132a.k(null, 0.0f);
                gVar.f316132a.k(null, 0.0f);
            } else {
                gVar4.f316132a.k(null, 0.0f);
                gVar3.f316132a.k(null, 0.0f);
            }
            ArrayList arrayList = this.f316101l0;
            arrayList.clear();
            for (int i18 = 0; i18 < this.f316213j0; i18++) {
                i iVar2 = this.f316212i0[i18];
                if (this.f316102m0 || iVar2.b()) {
                    int i19 = this.f316100k0;
                    o oVar2 = i19 != 0 ? i19 != 1 ? i19 != 2 ? i19 != 3 ? null : iVar2.f316176v.f316132a : iVar2.f316174t.f316132a : iVar2.f316175u.f316132a : iVar2.f316173s.f316132a;
                    if (oVar2 != null) {
                        arrayList.add(oVar2);
                        oVar2.a(oVar);
                    }
                }
            }
        }
    }

    @Override // o3.i
    public void q() {
        super.q();
        this.f316101l0.clear();
    }

    @Override // o3.i
    public void s() {
        o oVar;
        float f16;
        o oVar2;
        int i16 = this.f316100k0;
        g gVar = this.f316176v;
        g gVar2 = this.f316174t;
        g gVar3 = this.f316175u;
        float f17 = Float.MAX_VALUE;
        g gVar4 = this.f316173s;
        if (i16 != 0) {
            if (i16 == 1) {
                oVar = gVar3.f316132a;
            } else if (i16 == 2) {
                oVar = gVar2.f316132a;
            } else if (i16 != 3) {
                return;
            } else {
                oVar = gVar.f316132a;
            }
            f17 = 0.0f;
        } else {
            oVar = gVar4.f316132a;
        }
        ArrayList arrayList = this.f316101l0;
        int size = arrayList.size();
        o oVar3 = null;
        for (int i17 = 0; i17 < size; i17++) {
            o oVar4 = (o) arrayList.get(i17);
            if (oVar4.f316227b != 1) {
                return;
            }
            int i18 = this.f316100k0;
            if (i18 == 0 || i18 == 2) {
                f16 = oVar4.f316219g;
                if (f16 < f17) {
                    oVar2 = oVar4.f316218f;
                    oVar3 = oVar2;
                    f17 = f16;
                }
            } else {
                f16 = oVar4.f316219g;
                if (f16 > f17) {
                    oVar2 = oVar4.f316218f;
                    oVar3 = oVar2;
                    f17 = f16;
                }
            }
        }
        oVar.f316218f = oVar3;
        oVar.f316219g = f17;
        oVar.b();
        int i19 = this.f316100k0;
        if (i19 == 0) {
            gVar3.f316132a.k(oVar3, f17);
            return;
        }
        if (i19 == 1) {
            gVar4.f316132a.k(oVar3, f17);
        } else if (i19 == 2) {
            gVar.f316132a.k(oVar3, f17);
        } else {
            if (i19 != 3) {
                return;
            }
            gVar2.f316132a.k(oVar3, f17);
        }
    }
}
