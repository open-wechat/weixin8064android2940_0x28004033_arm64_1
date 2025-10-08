package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Bundle;
import com.tencent.mm.autogen.events.JsApiOfflineUserBindQueryResultCallBackEvent;
import dl.vh;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
class l8 implements com.tencent.mm.ipcinvoker.j {
    private l8() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        Bundle bundle = (Bundle) obj;
        Bundle bundle2 = new Bundle();
        if (bundle == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCLoadPayOfflineUserBindQuery", "data is null", null);
            if (rVar != null) {
                bundle2.putString("errMsg", "fail:IPCLoadPayOfflineUserBindQuery data is null");
                rVar.a(bundle2);
                return;
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCLoadPayOfflineUserBindQuery", "data != null", null);
        JsApiOfflineUserBindQueryResultCallBackEvent jsApiOfflineUserBindQueryResultCallBackEvent = new JsApiOfflineUserBindQueryResultCallBackEvent();
        String string = bundle.getString("appId", "");
        vh vhVar = jsApiOfflineUserBindQueryResultCallBackEvent.f51792g;
        vhVar.f214359a = string;
        vhVar.f214360b = bundle.getString("appName", "");
        vhVar.f214361c = bundle.getString("appPath", "");
        vhVar.f214362d = bundle.getString("nonceStr");
        vhVar.f214363e = bundle.getString("timeStamp");
        vhVar.f214365g = bundle.getString("paySign");
        vhVar.f214366h = bundle.getString("signType");
        vhVar.f214364f = bundle.getString("packageInfo");
        String string2 = bundle.getString("packageInfo");
        if (com.tencent.mm.sdk.platformtools.x8.K0(string2)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.IPCLoadPayOfflineUserBindQuery", "fail:packageInfo is null", null);
            if (rVar != null) {
                bundle2.putString("errMsg", "fail:packageInfo is null");
                rVar.a(bundle2);
                return;
            }
            return;
        }
        String[] strArrSplit = string2.split("=");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strArrSplit[1])) {
            try {
                JSONArray jSONArrayOptJSONArray = new JSONObject(strArrSplit[1]).optJSONArray("busi_data");
                if (jSONArrayOptJSONArray != null) {
                    for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
                        JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i16);
                        if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("new_card_info")) != null) {
                            vhVar.f214367i = jSONObjectOptJSONObject.optString("bank_type");
                            vhVar.f214368j = jSONObjectOptJSONObject.optString("bind_serial");
                            vhVar.f214369k = jSONObjectOptJSONObject.optString("open_success");
                        }
                    }
                }
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.IPCLoadPayOfflineUserBindQuery", "parseTextViewData Exception:%s", e16.getMessage());
            }
        }
        vhVar.f214370l = new k8(this, jsApiOfflineUserBindQueryResultCallBackEvent, bundle2, rVar);
        jsApiOfflineUserBindQueryResultCallBackEvent.e();
    }
}
