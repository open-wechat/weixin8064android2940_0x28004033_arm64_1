package y31;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;
import wq4.x90;
import wq4.y90;

/* loaded from: classes8.dex */
public class g extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 206;
    public static final String NAME = "deleteUserAutoFillData";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        p5 p5Var = (p5) lVar;
        if (jSONObject == null) {
            m2.e("MicroMsg.JsApiDeleteUserAutoFillData", "deleteUserAutoFillData data is invalid", null);
            p5Var.a(i16, o("fail:data is invalid"));
            return;
        }
        String strOptString = jSONObject.optString("groupKey");
        int iOptInt = jSONObject.optInt("groupId", 0);
        if (TextUtils.isEmpty(strOptString)) {
            m2.e("MicroMsg.JsApiDeleteUserAutoFillData", "deleteUserAutoFillData groupKey is invalid", null);
            p5Var.a(i16, o("fail:groupKey is invalid"));
            return;
        }
        String appId = p5Var.getAppId();
        int iOptInt2 = jSONObject.optInt("clientVersion", 0);
        m2.j("MicroMsg.JsApiDeleteUserAutoFillData", "deleteUserAutoFillData appId:%s, clientVersion:%s, groupId:%d, groupKey:%s", appId, Integer.valueOf(iOptInt2), Integer.valueOf(iOptInt), strOptString);
        x90 x90Var = new x90();
        x90Var.f414118e = strOptString;
        x90Var.f414117d = appId;
        x90Var.f414119f = iOptInt;
        x90Var.f414120g = 1;
        x90Var.f414122i = iOptInt2;
        ((com.tencent.mm.plugin.appbrand.networking.c0) p5Var.B(com.tencent.mm.plugin.appbrand.networking.c0.class)).z0("/cgi-bin/mmbiz-bin/wxaapp/autofill/deleteinfo", appId, x90Var, y90.class).u(new f(this, p5Var, i16));
    }
}
