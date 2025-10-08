package j61;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.jsapi.pf;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class f1 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 238;
    private static final String NAME = "setNavigationBarRightButton";

    public f1() {
        ib1.e.a(NAME);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var = (com.tencent.mm.plugin.appbrand.jsapi.c0) lVar;
        p5 p5VarL0 = c0Var instanceof p5 ? (p5) c0Var : ((t8) c0Var).l0();
        t8 t8VarB = pf.b(c0Var);
        boolean zOptBoolean = jSONObject.optBoolean("hide", false);
        if (p5VarL0 == null) {
            c0Var.a(i16, o("fail:page don't exist"));
            m2.s("JsApiSetNavigationBarRightButton", "onInvoke: page not exist", null);
            return;
        }
        if (t8VarB == null) {
            c0Var.a(i16, o("fail:internal error invalid js component"));
            m2.s("JsApiSetNavigationBarRightButton", "onInvoke: service not AppBrandService", null);
            return;
        }
        m2.j("JsApiSetNavigationBarRightButton", "onInvoke: hide=" + zOptBoolean + ", appId=" + p5VarL0.getAppId(), null);
        p5VarL0.I1(zOptBoolean ^ true, rd1.h0.JsApi);
        if (zOptBoolean || !(!(this instanceof i2))) {
            c0Var.a(i16, o("ok"));
            return;
        }
        String strOptString = jSONObject.optString("iconPath");
        if (TextUtils.isEmpty(strOptString)) {
            c0Var.a(i16, o("ok"));
            return;
        }
        qe1.f0 f0Var = new qe1.f0(strOptString, new c1(this, c0Var, i16), t8VarB);
        f0Var.f336070f = new e1(this, p5VarL0, c0Var, i16);
        f0Var.b();
    }
}
