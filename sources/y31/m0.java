package y31;

import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONObject;
import wq4.og3;
import wq4.pg3;

/* loaded from: classes4.dex */
public class m0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 204;
    public static final String NAME = "getUserAutoFillData";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        p5 p5Var = (p5) lVar;
        if (jSONObject == null) {
            m2.e("MicroMsg.JsApiGetUserAutoFillData", "getUserAutoFillData data is invalid", null);
            p5Var.a(i16, o("fail:data is invalid"));
            return;
        }
        LinkedList linkedList = new LinkedList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("fields");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            for (int i17 = 0; i17 < jSONArrayOptJSONArray.length(); i17++) {
                linkedList.add(jSONArrayOptJSONArray.optString(i17));
            }
        }
        if (linkedList.size() == 0) {
            m2.e("MicroMsg.JsApiGetUserAutoFillData", "getUserAutoFillData fields is empty", null);
            p5Var.a(i16, o("fail:fields is empty"));
            return;
        }
        String appId = p5Var.getAppId();
        int iOptInt = jSONObject.optInt("clientVersion", 0);
        m2.j("MicroMsg.JsApiGetUserAutoFillData", "getUserAutoFillData appId:%s, clientVersion:%s data:%s", appId, Integer.valueOf(iOptInt), jSONObject.toString());
        og3 og3Var = new og3();
        og3Var.f406540f = linkedList;
        og3Var.f406538d = appId;
        og3Var.f406539e = jSONObject.optBoolean("getAllInfo", false);
        og3Var.f406541g = 1;
        og3Var.f406542h = iOptInt;
        ((com.tencent.mm.plugin.appbrand.networking.c0) p5Var.B(com.tencent.mm.plugin.appbrand.networking.c0.class)).z0("/cgi-bin/mmbiz-bin/wxaapp/autofill/getinfo", appId, og3Var, pg3.class).u(new l0(this, p5Var, i16));
    }
}
