package fe2;

import com.tencent.mm.plugin.finder.live.plugin.nr;
import com.tencent.mm.sdk.platformtools.x8;
import qb2.nc;
import wq4.al2;
import wq4.th1;

/* loaded from: classes3.dex */
public final class g5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228096d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g5(l5 l5Var) {
        super(1);
        this.f228096d = l5Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws NumberFormatException {
        l5 l5Var;
        nr nrVar;
        xd2.q qVar;
        xd2.q qVar2;
        if (((Boolean) obj).booleanValue() && (nrVar = (l5Var = this.f228096d).f228209w) != null) {
            int iJ3 = ((zd2.b2) l5Var.c(zd2.b2.class)).J3();
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveInputPlugin", "resend comment:" + nrVar.X + ",floatType:" + iJ3, null);
            if (!x8.K0(nrVar.X)) {
                th1 th1Var = nrVar.Y;
                if (th1Var != null) {
                    al2 al2Var = new al2();
                    xd2.n nVar = nc.D;
                    int i16 = 0;
                    al2Var.set(7, Integer.valueOf((nVar == null || (qVar2 = nVar.f422707c) == null) ? 0 : qVar2.f422755k));
                    xd2.n nVar2 = nc.D;
                    if (nVar2 != null && (qVar = nVar2.f422707c) != null) {
                        i16 = qVar.f422755k;
                    }
                    al2Var.set(5, Integer.valueOf(i16));
                    i62.l0 l0Var = i62.m0.f267338w;
                    tb2.e eVarS0 = nrVar.S0();
                    long j16 = nrVar.Z;
                    String str = nrVar.X;
                    vh0.e eVarA = sh0.w.f356154a.a();
                    new i62.m0(l0Var.c(eVarS0, th1Var, j16, str, eVarA != null ? eVarA.B : null, iJ3, ((zd2.b2) nrVar.P0(zd2.b2.class)).K3()), nrVar.S0(), al2Var, null).j();
                } else {
                    qb2.d4.f334257a.f(nrVar.T, nrVar.S0(), rb2.j0.f343977y.a(nrVar.X, 1, iJ3, ((zd2.b2) nrVar.P0(zd2.b2.class)).K3()), md2.j4.f304079a.m(), null);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
