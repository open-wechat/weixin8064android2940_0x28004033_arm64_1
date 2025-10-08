package kk5;

/* loaded from: classes14.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f291131a = new d();

    public final boolean a(nk5.o oVar, nk5.j jVar, nk5.j jVar2) {
        if (oVar.q(jVar) == oVar.q(jVar2) && oVar.r0(jVar) == oVar.r0(jVar2)) {
            if ((oVar.t(jVar) == null) == (oVar.t(jVar2) == null) && oVar.q0(oVar.x(jVar), oVar.x(jVar2))) {
                if (oVar.c(jVar, jVar2)) {
                    return true;
                }
                int iQ = oVar.q(jVar);
                for (int i16 = 0; i16 < iQ; i16++) {
                    nk5.l lVarY = oVar.Y(jVar, i16);
                    nk5.l lVarY2 = oVar.Y(jVar2, i16);
                    if (oVar.U(lVarY) != oVar.U(lVarY2)) {
                        return false;
                    }
                    if (!oVar.U(lVarY) && (oVar.Z(lVarY) != oVar.Z(lVarY2) || !b(oVar, oVar.M(lVarY), oVar.M(lVarY2)))) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final boolean b(nk5.o oVar, nk5.i iVar, nk5.i iVar2) {
        if (iVar == iVar2) {
            return true;
        }
        nk5.j jVarP0 = oVar.p0(iVar);
        nk5.j jVarP02 = oVar.p0(iVar2);
        if (jVarP0 != null && jVarP02 != null) {
            return a(oVar, jVarP0, jVarP02);
        }
        nk5.g gVarW = oVar.W(iVar);
        nk5.g gVarW2 = oVar.W(iVar2);
        if (gVarW == null || gVarW2 == null) {
            return false;
        }
        return a(oVar, oVar.b(gVarW), oVar.b(gVarW2)) && a(oVar, oVar.V(gVarW), oVar.V(gVarW2));
    }
}
