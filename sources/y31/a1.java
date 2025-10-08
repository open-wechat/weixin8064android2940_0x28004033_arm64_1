package y31;

import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;
import wq4.ai5;
import wq4.bi5;

/* loaded from: classes8.dex */
public class a1 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 205;
    public static final String NAME = "setUserAutoFillData";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        p5 p5Var = (p5) lVar;
        if (jSONObject == null) {
            m2.e("MicroMsg.JsApiSetUserAutoFillData", "setUserAutoFillData data is invalid", null);
            p5Var.a(i16, o("fail:data is invalid"));
            return;
        }
        String strOptString = jSONObject.optString("dataList");
        String appId = p5Var.getAppId();
        int iOptInt = jSONObject.optInt("clientVersion", 0);
        m2.j("MicroMsg.JsApiSetUserAutoFillData", "setUserAutoFillData appId:%s, clientVersion:%s, dataList:%s", appId, Integer.valueOf(iOptInt), strOptString);
        ai5 ai5Var = new ai5();
        ai5Var.f394824d = appId;
        ai5Var.f394825e = strOptString;
        ai5Var.f394826f = 1;
        ai5Var.f394827g = iOptInt;
        ((com.tencent.mm.plugin.appbrand.networking.c0) p5Var.B(com.tencent.mm.plugin.appbrand.networking.c0.class)).z0("/cgi-bin/mmbiz-bin/wxaapp/autofill/saveinfo", appId, ai5Var, bi5.class).u(new z0(this, p5Var, i16));
    }
}
