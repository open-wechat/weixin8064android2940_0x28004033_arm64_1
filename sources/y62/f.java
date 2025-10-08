package y62;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f430591d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar) {
        super(0);
        this.f430591d = gVar;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        g gVar = this.f430591d;
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        ld2.u.p(gVar, kotlinx.coroutines.internal.b0.f293133a, null, new e(gVar, null), 2, null);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        yc2.i4 i4Var = yc2.i4.P1;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", 2);
        pp2.qa.L6(qaVar, i4Var, jSONObject.toString(), null, 4, null);
        return oh5.f0.f319900a;
    }
}
