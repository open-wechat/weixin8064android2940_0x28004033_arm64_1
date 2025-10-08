package p62;

import android.os.Bundle;
import java.util.UUID;
import org.json.JSONException;
import qb2.nc;
import x52.nl;

/* loaded from: classes3.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ l f324662d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(l lVar) {
        super(0);
        this.f324662d = lVar;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        byte[] bytes;
        boolean zA1 = md2.k4.f304092a.A1();
        l lVar = this.f324662d;
        if (zA1) {
            lVar.getClass();
            aj0.c.e(lVar.f324901g, aj0.b.G4, null, 2, null);
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa qaVar = (pp2.qa) mVarC;
            yc2.i4 i4Var = yc2.i4.R;
            yc2.b2[] b2VarArr = yc2.b2.f433759d;
            pp2.qa.L6(qaVar, i4Var, String.valueOf(2), null, 4, null);
        } else {
            b bVar = lVar.f324905n;
            if (bVar != null) {
                ((o) bVar).a();
            }
            kotlinx.coroutines.q2 q2Var = lVar.f324904m;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
            nc ncVar = nc.f334681a;
            zd2.v0 v0Var = (zd2.v0) ncVar.i(zd2.v0.class);
            boolean z16 = v0Var != null && v0Var.D1;
            aj0.c cVar = lVar.f324901g;
            if (z16) {
                zd2.v0 v0Var2 = (zd2.v0) ncVar.i(zd2.v0.class);
                if (v0Var2 != null) {
                    v0Var2.D1 = false;
                }
                Bundle bundle = new Bundle();
                bundle.putBoolean("PARAM_FINDER_LIVE_SCREEN_CLEAR", false);
                cVar.statusChange(aj0.b.S2, bundle);
            }
            if (((Number) ((o32.g) ((oh5.n) nl.f420542r3).getValue()).p()).intValue() == 1) {
                qb2.w6 w6Var = qb2.w6.f335063a;
                z52.h hVarE = w6Var.e("MMFinderLiveGift100001");
                aj0.b bVar2 = aj0.b.E4;
                Bundle bundle2 = new Bundle();
                if (!w6Var.g(hVarE)) {
                    String str = hVarE != null ? hVarE.field_thumbnailFileUrl : null;
                    if (str == null) {
                        str = "";
                    }
                    bundle2.putString("PARAM_FINDER_LIVE_ALLOWANCE_GIFT_ICON_URL", str);
                }
                cVar.statusChange(bVar2, bundle2);
                StringBuilder sb6 = new StringBuilder();
                String strS = nt0.w1.s();
                if (strS != null) {
                    bytes = strS.getBytes(wk5.c.f393260a);
                    kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                } else {
                    bytes = null;
                }
                sb6.append(rj.k.g(bytes));
                sb6.append('_');
                sb6.append(UUID.randomUUID());
                kotlinx.coroutines.l.d(lVar.f324906o, null, null, new d(lVar, hVarE, sb6.toString(), null), 3, null);
            } else {
                kotlinx.coroutines.l.d(lVar.f324903i, null, null, new j(lVar, null), 3, null);
            }
            bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            ((yc2.p0) mVarC2).Ed(yc2.c2.f433770f, "");
        }
        return oh5.f0.f319900a;
    }
}
