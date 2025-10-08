package ce2;

import java.util.regex.Pattern;
import md2.j4;
import md2.k4;
import qb2.nc;
import y45.u1;
import zd2.x0;

/* loaded from: classes.dex */
public final class s implements u1 {

    /* renamed from: a */
    public final /* synthetic */ t f23214a;

    /* renamed from: b */
    public final /* synthetic */ boolean f23215b;

    public s(t tVar, boolean z16) {
        this.f23214a = tVar;
        this.f23215b = z16;
    }

    @Override // y45.u1
    public final void onStatusChange(boolean z16) {
        t tVar = this.f23214a;
        if (!z16) {
            tVar.F = false;
            int i16 = tVar.G;
            Pattern pattern = ah0.v.f3296a;
            int i17 = i16 & (-2);
            tVar.G = i17;
            tVar.G = i17 & (-3);
            return;
        }
        j4 j4Var = j4.f304079a;
        k4 k4Var = k4.f304092a;
        x0 x0Var = (x0) nc.f334681a.i(x0.class);
        if (j4Var.F(k4Var.T1(x0Var != null ? x0Var.f444318r : null))) {
            tVar.F = true;
            int i18 = tVar.G;
            Pattern pattern2 = ah0.v.f3296a;
            tVar.G = 1 | i18;
        }
        if (this.f23215b) {
            int i19 = tVar.G;
            Pattern pattern3 = ah0.v.f3296a;
            tVar.G = i19 | 2;
        }
    }
}
