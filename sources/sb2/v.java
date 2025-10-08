package sb2;

import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;
import yc2.i4;
import yc2.q3;

/* loaded from: classes3.dex */
public final class v {
    public v(kotlin.jvm.internal.i iVar) {
    }

    public final void a(boolean z16, String str, String str2, int i16) throws JSONException {
        if (z16) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa qaVar = (qa) mVarC;
            i4 i4Var = i4.f434015q1;
            JSONObject jSONObject = new JSONObject();
            yc2.c1[] c1VarArr = yc2.c1.f433768d;
            jSONObject.put("type", "6");
            jSONObject.put("music_name", str != null ? str : "");
            qa.L6(qaVar, i4Var, jSONObject.toString(), null, 4, null);
            return;
        }
        bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC2;
        q3 q3Var = q3.f434386u1;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("type", "5");
        jSONObject2.put("music_name", str != null ? str : "");
        jSONObject2.put("gift_id", str2);
        jSONObject2.put("gift_count", String.valueOf(i16));
        yc2.p0.Ma(p0Var, q3Var, jSONObject2.toString(), 0L, null, null, null, null, null, 252, null);
    }

    public final void b(boolean z16, String str, String str2, int i16) {
        if (z16) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa qaVar = (qa) mVarC;
            i4 i4Var = i4.f434015q1;
            JSONObject jSONObject = new JSONObject();
            yc2.c1[] c1VarArr = yc2.c1.f433768d;
            jSONObject.put("type", "5");
            jSONObject.put("music_name", str != null ? str : "");
            qa.L6(qaVar, i4Var, jSONObject.toString(), null, 4, null);
            return;
        }
        bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC2;
        q3 q3Var = q3.f434386u1;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("type", "4");
        jSONObject2.put("music_name", str != null ? str : "");
        jSONObject2.put("gift_id", str2);
        jSONObject2.put("gift_count", String.valueOf(i16));
        yc2.p0.Ma(p0Var, q3Var, jSONObject2.toString(), 0L, null, null, null, null, null, 252, null);
    }
}
