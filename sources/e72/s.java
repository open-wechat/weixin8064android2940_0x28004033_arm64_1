package e72;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;
import wk5.i0;
import yc2.p0;
import yc2.q3;

/* loaded from: classes.dex */
public final class s {
    public s(kotlin.jvm.internal.i iVar) {
    }

    public final void a(int i16, int i17) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("event", 2);
        jSONObject.put("pos", i16);
        jSONObject.put("num", i17);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String strR = i0.r(string, ",", ";", false);
        m2.j("LiveVisitorBottomEntranceController", "[report-click] json: " + jSONObject, null);
        bv4.m mVarC = n0.c(p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        p0.Ma((p0) mVarC, q3.f434350e2, strR, 0L, null, null, null, null, null, 252, null);
    }

    public final void b(int i16, int i17) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("event", 1);
        jSONObject.put("pos", i16);
        jSONObject.put("num", i17);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String strR = i0.r(string, ",", ";", false);
        m2.j("LiveVisitorBottomEntranceController", "[report-exposed] json: " + jSONObject, null);
        bv4.m mVarC = n0.c(p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        p0.Ma((p0) mVarC, q3.f434350e2, strR, 0L, null, null, null, null, null, 252, null);
    }
}
