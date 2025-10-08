package com.tencent.mm.plugin.appbrand.jsapi.ecs.jsapi;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class v extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1501;
    public static final String NAME = "openEcsGiftReceivePage";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        if (lVar == null) {
            int i17 = uk.b.f373543a;
            m2.e("MicroMsg.OpenEcsGiftReceivePage", "env is null", null);
            return;
        }
        String strOptString = jSONObject != null ? jSONObject.optString("orderId") : null;
        if (!(strOptString == null || strOptString.length() == 0)) {
            Context context = lVar.getContext();
            JsApiOpenEcsGiftReceivePage$OpenEcsGiftReceivePageRequest jsApiOpenEcsGiftReceivePage$OpenEcsGiftReceivePageRequest = new JsApiOpenEcsGiftReceivePage$OpenEcsGiftReceivePageRequest(strOptString);
            u uVar = new u(lVar, i16, this);
            Map map = com.tencent.mm.plugin.appbrand.ipc.d.f73986a;
            AppBrandProcessProxyUI.N6(context, AppBrandProcessProxyUI.class, jsApiOpenEcsGiftReceivePage$OpenEcsGiftReceivePageRequest, uVar, null);
            return;
        }
        int i18 = uk.b.f373543a;
        m2.e("MicroMsg.OpenEcsGiftReceivePage", "order id invalid", null);
        String str = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
        if (str == null) {
            str = "";
        }
        String str2 = z.f182616a;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("errno", 101);
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        lVar.a(i16, u(str, jSONObject2));
    }
}
