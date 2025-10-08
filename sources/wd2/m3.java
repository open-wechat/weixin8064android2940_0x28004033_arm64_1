package wd2;

import com.tencent.mm.R;
import qb2.nc;

/* loaded from: classes.dex */
public final class m3 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x3 f390962d;

    public m3(x3 x3Var) {
        this.f390962d = x3Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        x3 x3Var = this.f390962d;
        x3Var.getClass();
        boolean z16 = false;
        g4Var.f(0, x3Var.getString(R.string.e0u));
        md2.j4 j4Var = md2.j4.f304079a;
        zd2.v0 v0Var = (zd2.v0) nc.f334681a.i(zd2.v0.class);
        if (v0Var != null && v0Var.P4) {
            z16 = true;
        }
        if (j4Var.F(z16) && !x3Var.D1) {
            g4Var.f(x3Var.T1, x3Var.getString(R.string.e0w));
        }
        if (x3Var.D3()) {
            g4Var.f(x3Var.U1, x3Var.getString(R.string.e0v));
        }
    }
}
