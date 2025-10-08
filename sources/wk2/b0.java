package wk2;

import android.view.View;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.gu2;
import wq4.ks5;

/* loaded from: classes.dex */
public final class b0 extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ks5 f392788a;

    public b0(ks5 ks5Var) {
        this.f392788a = ks5Var;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        String string;
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.p0 p0Var = (yc2.p0) mVarC;
            yc2.q3 q3Var = yc2.q3.f434379s;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("commerceAction", 1075);
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "live");
            yc2.p0.Ma(p0Var, q3Var, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
            bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            yc2.p0 p0Var2 = (yc2.p0) mVarC2;
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("commerceAction", 1034);
            gu2 gu2Var = (gu2) this.f392788a.getCustom(3);
            if (gu2Var == null || (string = gu2Var.getString(1)) == null) {
                string = "";
            }
            jSONObject2.put("url", string);
            yc2.p0.Ma(p0Var2, q3Var, jSONObject2.toString(), 0L, null, null, null, null, null, 252, null);
        }
    }
}
