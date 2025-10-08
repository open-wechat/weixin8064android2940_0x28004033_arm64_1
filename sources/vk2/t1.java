package vk2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.in2;
import yc2.q3;

/* loaded from: classes.dex */
public final class t1 extends s65.n0 {

    /* renamed from: a */
    public final /* synthetic */ in2 f383897a;

    public t1(in2 in2Var) {
        this.f383897a = in2Var;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.p0 p0Var = (yc2.p0) mVarC;
            q3 q3Var = q3.f434379s;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("commerceAction", com.tencent.mm.plugin.appbrand.jsapi.auth.v1.CTRL_INDEX);
            in2 in2Var = this.f383897a;
            jSONObject.put("cate_id", in2Var.getLong(2));
            jSONObject.put("tab_name", in2Var.getString(0));
            if (kotlin.jvm.internal.o.b(in2Var.getString(0), a3.f181960a.getString(R.string.ewi))) {
                jSONObject.put("tab_type", 3);
            } else {
                jSONObject.put("tab_type", in2Var.getLong(2) != 0 ? 1 : 2);
            }
            yc2.p0.Ma(p0Var, q3Var, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
        }
    }
}
