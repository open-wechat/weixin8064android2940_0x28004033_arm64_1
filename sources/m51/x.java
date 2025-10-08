package m51;

import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.widget.input.g6;
import com.tencent.mm.plugin.appbrand.widget.input.k4;
import org.json.JSONException;
import org.json.JSONObject;
import zc1.k0;

/* loaded from: classes12.dex */
public class x extends a {
    private static final int CTRL_INDEX = 112;
    private static final String NAME = "updateInput";

    @Override // m51.a
    public boolean C() {
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    /* renamed from: H, reason: merged with bridge method [inline-methods] */
    public void A(p5 p5Var, JSONObject jSONObject, int i16) throws JSONException {
        ge1.i iVar = new ge1.i();
        if (G(iVar, jSONObject, p5Var, i16)) {
            try {
                int i17 = jSONObject.getInt("inputId");
                Integer num = iVar.f237701b;
                if (num != null && num.intValue() < 0) {
                    iVar.f237701b = 0;
                }
                Integer num2 = iVar.f237702c;
                if (num2 != null && num2.intValue() < 0) {
                    iVar.f237702c = 0;
                }
                Object objOpt = jSONObject.opt("data");
                if (objOpt != null && JSONObject.NULL != objOpt) {
                    E(i17, objOpt.toString());
                }
                g6.c(jSONObject, iVar);
                k4.c(jSONObject, iVar);
                k0.b(new w(this, p5Var, i17, iVar, i16));
            } catch (JSONException unused) {
                p5Var.a(i16, o("fail:invalid data"));
            }
        }
    }
}
