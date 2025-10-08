package vk2;

import android.view.View;
import org.json.JSONException;
import org.json.JSONObject;
import yc2.q3;

/* loaded from: classes.dex */
public final class v extends s65.n0 {
    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.p0 p0Var = (yc2.p0) mVarC;
            q3 q3Var = q3.f434379s;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("commerceAction", 1065);
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            yc2.p0.Ma(p0Var, q3Var, wk5.i0.r(string, ",", ";", false), 0L, null, null, null, null, null, 252, null);
        }
    }
}
