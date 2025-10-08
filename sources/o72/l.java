package o72;

import android.view.View;
import org.json.JSONException;
import org.json.JSONObject;
import s65.n0;
import yc2.p0;
import yc2.q3;

/* loaded from: classes.dex */
public final class l extends n0 {
    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", 1);
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            bv4.m mVarC = bv4.n0.c(p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            p0.Ma((p0) mVarC, q3.H1, string, 0L, null, null, null, null, null, 252, null);
        }
    }
}
