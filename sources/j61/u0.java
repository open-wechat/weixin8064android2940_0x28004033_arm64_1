package j61;

import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class u0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 772;
    public static final String NAME = "setNavigateBackConfirmDialog";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        t8 t8Var = (t8) lVar;
        if (t8Var == null || jSONObject == null) {
            return;
        }
        boolean zOptBoolean = jSONObject.optBoolean("enable", false);
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        h0Var.f292782d = jSONObject.optString("content");
        m2.j("JsApiSetNavigateBackConfirmDialog", "[invoke] enable=" + zOptBoolean + "  content=" + ((String) h0Var.f292782d), null);
        if (x8.K0((String) h0Var.f292782d)) {
            h0Var.f292782d = t8Var.getF139119d().getResources().getString(R.string.gp_);
        }
        t8Var.p(new t0(t8Var, t8Var.getRuntime().d0().getCurrentPage(), zOptBoolean, i16, this, h0Var));
    }
}
