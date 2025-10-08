package t61;

import com.tencent.mm.plugin.appbrand.jsapi.f;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import ib1.e;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class a extends f {
    public static final int CTRL_INDEX = 1003;
    public static final String NAME = "showSalesDrivingMenu";

    public a() {
        e.a(NAME);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        t8 t8Var = (t8) lVar;
        p5 p5VarL0 = t8Var.l0();
        if (p5VarL0 != null) {
            p5VarL0.I0(31, false);
        }
        m2.j("MicroMsg.JsApiShowSalesDrivingMenu", "show sales menu", null);
        t8Var.a(i16, o("ok"));
    }
}
