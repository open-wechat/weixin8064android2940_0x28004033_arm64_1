package xb2;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;
import wk5.i0;
import yc2.p0;
import yc2.q3;

/* loaded from: classes.dex */
public final class e {
    public e(kotlin.jvm.internal.i iVar) {
    }

    public final void a(int i16) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String strR = i0.r(string, ",", ";", false);
        m2.j("LiveSquareGuidePanel", "[report] json: " + jSONObject, null);
        bv4.m mVarC = n0.c(p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        p0.Ma((p0) mVarC, q3.f434346b2, strR, 0L, null, null, null, null, null, 252, null);
    }
}
