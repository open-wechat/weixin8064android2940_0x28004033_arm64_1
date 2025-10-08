package cc2;

import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;
import wq4.ux1;

/* loaded from: classes.dex */
public final class v2 extends dc2.g {

    /* renamed from: h */
    public final int f22695h;

    /* renamed from: i */
    public final String f22696i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v2(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22695h = helper.f22563y;
        this.f22696i = k() ? "anchorlive.more.heatup" : "startlive.more.heatup";
        if (md2.k4.f304092a.t(helper.f22517b)) {
            dc2.g.v(this, k() ? 24036 : 24003, 0, "live_more_heat_up", 2, null);
        }
    }

    @Override // dc2.e
    public String g() {
        return this.f22696i;
    }

    @Override // dc2.e
    public boolean l() {
        p8 p8Var = this.f209953a;
        long jT = ((zd2.v0) p8Var.c(zd2.v0.class)).P4 ? rg0.j1.u().d().t(com.tencent.mm.storage.y2.USERINFO_FINDER_GAME_LIVE_FUNC_SWITCH_FLAG_LONG_SYNC, 0L) : rg0.j1.u().d().t(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_FUNC_SWITCH_FLAG_LONG_SYNC, 0L);
        ux1 ux1Var = ((zd2.v0) p8Var.c(zd2.v0.class)).U;
        return (ux1Var != null && md2.k4.f304092a.m2(ux1Var)) && ah0.v.y((int) jT, 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0051 A[PHI: r1
  0x0051: PHI (r1v23 java.lang.String) = (r1v7 java.lang.String), (r1v26 java.lang.String) binds: [B:70:0x0067, B:61:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00b0  */
    @Override // dc2.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void s(cc2.p8 r15, tw4.g4 r16) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 332
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cc2.v2.s(cc2.p8, tw4.g4):void");
    }

    @Override // dc2.g
    public int u() {
        return this.f22695h;
    }

    @Override // dc2.g
    public void x(p8 p8Var) throws JSONException {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        ((zd2.v0) p8Var.c(zd2.v0.class)).V = true;
        ux1 ux1Var = ((zd2.v0) p8Var.c(zd2.v0.class)).U;
        if (ux1Var != null) {
            md2.k4.f304092a.q2(ux1Var, "clickAnchorPromotionMiniApp", p8Var.f22521d);
        }
        if (!k()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("element", 3);
            jSONObject.put("type", 2);
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.a1 a1Var = yc2.a1.f433727e;
            qa.wf((qa) mVarC, 37L, jSONObject.toString(), null, 4, null);
            return;
        }
        bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        qa qaVar = (qa) mVarC2;
        yc2.i4 i4Var = yc2.i4.f434019s1;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("type", 2);
        qa.L6(qaVar, i4Var, jSONObject2.toString(), null, 4, null);
        c7.a(c7.f22139a, 4, 2, null, 4, null);
    }
}
