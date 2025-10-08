package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
class q1 implements com.tencent.mm.ipcinvoker.j {
    private q1() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        JSONObject jSONObjectE = com.tencent.mm.plugin.webview.luggage.util.g.e(((IPCString) obj).f64406d);
        Bundle bundle = new Bundle();
        if (jSONObjectE == null) {
            rVar.a(bundle);
        }
        String strOptString = jSONObjectE.optString("current");
        JSONArray jSONArrayOptJSONArray = jSONObjectE.optJSONArray("urls");
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiImagePreview", "fail, urls is null", null);
            rVar.a(bundle);
        }
        for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
            String strOptString2 = jSONArrayOptJSONArray.optString(i16);
            if (x8.K0(strOptString2) || strOptString2.equalsIgnoreCase("null")) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiImagePreview", "null url, i = %d", Integer.valueOf(i16));
            } else if (strOptString2.startsWith("weixin://resourceid/")) {
                WebViewJSSDKFileItem webViewJSSDKFileItemB = com.tencent.mm.plugin.webview.modeltools.z.Ca().b(strOptString2);
                if (webViewJSSDKFileItemB != null) {
                    strOptString2 = webViewJSSDKFileItemB.f172706g;
                    arrayList.add(strOptString2);
                }
            } else {
                arrayList.add(strOptString2);
            }
        }
        String[] strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
        if (x8.K0(strOptString)) {
            strOptString = strArr[0];
        } else if (strOptString.startsWith("weixin://resourceid/")) {
            WebViewJSSDKFileItem webViewJSSDKFileItemB2 = com.tencent.mm.plugin.webview.modeltools.z.Ca().b(strOptString);
            strOptString = webViewJSSDKFileItemB2 != null ? webViewJSSDKFileItemB2.f172706g : "";
        }
        bundle.putString("nowUrl", strOptString);
        bundle.putStringArray("urlList", strArr);
        rVar.a(bundle);
    }
}
