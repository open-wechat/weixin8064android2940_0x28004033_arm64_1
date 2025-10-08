package ne2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.regex.Pattern;
import qb2.dd;
import qb2.nc;
import y45.u1;
import zd2.v0;
import zd2.x0;

/* loaded from: classes.dex */
public final class k implements u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f310764a;

    public k(p pVar) {
        this.f310764a = pVar;
    }

    @Override // y45.u1
    public final void onStatusChange(boolean z16) {
        dd ddVarJ;
        p pVar = this.f310764a;
        pVar.getClass();
        nc ncVar = nc.f334681a;
        tb2.e eVar = nc.E;
        if (eVar != null) {
            int i16 = ((v0) eVar.a(v0.class)).f444195p;
            m2.j("WishEditPanelWidget", "optGiftWall anchorStatusFlag: " + i16 + " enable:" + z16, null);
            if (z16) {
                v0 v0Var = (v0) eVar.a(v0.class);
                Pattern pattern = ah0.v.f3296a;
                v0Var.n5((-4194305) & i16);
            } else {
                v0 v0Var2 = (v0) eVar.a(v0.class);
                Pattern pattern2 = ah0.v.f3296a;
                v0Var2.n5(i16 | 4194304);
            }
            tb2.e eVar2 = nc.E;
            if (eVar2 != null && ((v0) eVar2.a(v0.class)).W4()) {
                tb2.e eVar3 = nc.E;
                if (!((eVar3 == null || ((v0) eVar3.a(v0.class)).Q4()) ? false : true) || (ddVarJ = ncVar.j(pVar.f310776p)) == null) {
                    return;
                }
                dd.a(ddVarJ, ((x0) eVar.a(x0.class)).f444317q.getLong(0), ((x0) eVar.a(x0.class)).f444313m, ((v0) eVar.a(v0.class)).f444195p, 4194304, 0, new o(eVar, 4194304, z16, i16, pVar), 16, null);
            }
        }
    }
}
