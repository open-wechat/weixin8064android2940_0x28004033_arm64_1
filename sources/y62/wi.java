package y62;

import android.view.View;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.c42;

/* loaded from: classes7.dex */
public final class wi extends qb2.y8 {

    /* renamed from: b */
    public final /* synthetic */ kj f432072b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wi(kj kjVar, Class cls) {
        super(cls);
        this.f432072b = kjVar;
    }

    @Override // qb2.y8
    public void b(com.tencent.mm.protobuf.f fVar) throws JSONException {
        c42 result = (c42) fVar;
        kotlin.jvm.internal.o.g(result, "result");
        kj kjVar = this.f432072b;
        kjVar.getClass();
        StringBuilder sb6 = new StringBuilder("updateAnchorHeatTips ");
        boolean z16 = false;
        sb6.append(result.getInteger(0));
        sb6.append(", lastStatus:");
        sb6.append(kjVar.f431120o);
        com.tencent.mm.sdk.platformtools.m2.j(kjVar.f431118m, sb6.toString(), null);
        if (result.getInteger(0) == 0) {
            ah0.v.V(new yi(kjVar));
            return;
        }
        if (result.getInteger(0) == kjVar.f431120o) {
            return;
        }
        View viewP3 = kjVar.P3();
        if (viewP3 != null && viewP3.getVisibility() == 8) {
            z16 = true;
        }
        if (z16) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa qaVar = (pp2.qa) mVarC;
            yc2.i4 i4Var = yc2.i4.D1;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", 1);
            pp2.qa.L6(qaVar, i4Var, jSONObject.toString(), null, 4, null);
        }
        kotlinx.coroutines.q2 q2Var = kjVar.f431121p;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        kjVar.f431121p = null;
        ah0.v.V(new dj(kjVar, result));
    }
}
