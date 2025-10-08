package y31;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.ui.autofill.AppBrandIDCardUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class o0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 402;
    public static final String NAME = "openRealnameAuth";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        p5 p5Var = (p5) lVar;
        if (jSONObject == null) {
            m2.e("MicroMsg.JsApiOpenRealnameAuth", "getIDCardInfo data is null", null);
            p5Var.a(i16, o("fail:data is null"));
            return;
        }
        Activity activityU = p5Var.getRuntime().U();
        if (activityU == null) {
            p5Var.a(i16, o("fail"));
            m2.e("MicroMsg.JsApiOpenRealnameAuth", "mmActivity is null, invoke fail!", null);
            return;
        }
        String strOptString = jSONObject.optString("categoryId", "");
        if (x8.K0(strOptString)) {
            m2.e("MicroMsg.JsApiOpenRealnameAuth", "category_id is null", null);
            HashMap map = new HashMap();
            map.put("errCode", 40003);
            p5Var.a(i16, r("fail:category_id is empty", map));
            return;
        }
        String appId = p5Var.getAppId();
        int iOptInt = jSONObject.optInt("authType", 1);
        m2.j("MicroMsg.JsApiOpenRealnameAuth", "getIDCardInfo category_id:%s, appId:%s, authType:%d", strOptString, appId, Integer.valueOf(iOptInt));
        Intent intent = new Intent(activityU, (Class<?>) AppBrandIDCardUI.class);
        intent.putExtra("intent_appid", appId);
        intent.putExtra("intent_category_id", strOptString);
        intent.putExtra("intent_auth_type", iOptInt);
        intent.putExtra("id_ui_theme", 1);
        ue.h.a(activityU).j(intent, new n0(this, p5Var, i16));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14943, appId, 1, "");
    }
}
