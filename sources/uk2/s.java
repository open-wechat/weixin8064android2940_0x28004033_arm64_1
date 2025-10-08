package uk2;

import com.tencent.mm.R;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import wk2.d4;
import wq4.in2;
import yc2.u3;

/* loaded from: classes3.dex */
public final class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f373825d;

    public s(h1 h1Var) {
        this.f373825d = h1Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        d4 d4VarM;
        in2 in2Var;
        h1 h1Var = this.f373825d;
        if (h1Var.h().isShowing && (in2Var = (d4VarM = h1Var.m()).f392855g) != null) {
            JSONObject jSONObject = new JSONObject();
            u3 u3Var = u3.U;
            jSONObject.put("commerceAction", u3Var);
            jSONObject.put("cate_id", in2Var.getLong(2));
            jSONObject.put("tab_lv2_name", in2Var.getString(0));
            if (kotlin.jvm.internal.o.b(in2Var.getString(0), d4VarM.f392850b.getContext().getString(R.string.ewi))) {
                jSONObject.put("tab_lv2_type", 3);
            } else {
                jSONObject.put("tab_lv2_type", in2Var.getLong(2) != 0 ? 1 : 2);
            }
            jSONObject.put("tab_lv2_duration", kc.c() - d4VarM.f392857i);
            jSONObject.put("total_duration", kc.c() - d4VarM.f392856h);
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.p0.Zb((yc2.p0) mVarC, u3Var, null, "", null, null, null, 0, 0L, jSONObject, null, null, null, false, null, 16120, null);
            com.tencent.mm.sdk.platformtools.m2.j(d4VarM.f392851c, "onPanelHide json = " + jSONObject, null);
        }
        h1Var.h().a(new r(h1Var));
    }
}
