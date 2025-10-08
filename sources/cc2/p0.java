package cc2;

import android.view.View;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;

/* loaded from: classes.dex */
public final class p0 extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t0 f22500a;

    public p0(t0 t0Var) {
        this.f22500a = t0Var;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16 && this.f22500a.k()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("element", 6);
            jSONObject.put("type", 1);
            jSONObject.put("sub_element", 6);
            jSONObject.put("sub_type", 1);
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa.L6((qa) mVarC, yc2.i4.f434030x1, jSONObject.toString(), null, 4, null);
        }
    }
}
