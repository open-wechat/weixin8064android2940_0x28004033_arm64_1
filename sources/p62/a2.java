package p62;

import org.json.JSONObject;
import qb2.nc;

/* loaded from: classes3.dex */
public final class a2 {

    /* renamed from: a */
    public static final a2 f324612a = new a2();

    public final void a(int i16) {
        nc ncVar = nc.f334681a;
        tb2.e eVar = nc.E;
        boolean z16 = false;
        if (eVar != null && ((zd2.v0) eVar.a(zd2.v0.class)).W4()) {
            z16 = true;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        if (z16) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa.L6((pp2.qa) mVarC, yc2.i4.f434017r1, jSONObject.toString(), null, 4, null);
        } else {
            bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            yc2.a1 a1Var = yc2.a1.f433727e;
            pp2.qa.wf((pp2.qa) mVarC2, 35L, jSONObject.toString(), null, 4, null);
        }
    }
}
