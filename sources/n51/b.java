package n51;

import ah0.v;
import com.tencent.mm.plugin.appbrand.jsapi.f;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.report.s0;
import com.tencent.mm.plugin.appbrand.service.c0;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class b extends f {
    private static final int CTRL_INDEX = 1350;
    private static final String NAME = "showSystemSheetMenu";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        c0 c0Var = (c0) lVar;
        if (c0Var == null) {
            return;
        }
        h7 h7VarL0 = c0Var.l0();
        h7VarL0.X1 = jSONObject != null ? jSONObject.optString("sessionBuffer") : null;
        v.V(new a(h7VarL0));
        String str = c0Var.I0().f70470m;
        h7 h7VarG2 = c0Var.I0().g2();
        String strE1 = h7VarG2 != null ? h7VarG2.e1() : null;
        if (strE1 == null) {
            strE1 = "";
        }
        s0.f(str, strE1, jSONObject != null ? jSONObject.optString("sessionBuffer") : null, 2, 2);
    }
}
