package com.tencent.mm.plugin.luckymoney.model;

import java.net.URLEncoder;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class d5 extends c5 {
    public d5(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i16) {
        HashMap map = new HashMap();
        map.put("appId", str);
        map.put("timeStamp", str2);
        map.put("nonceStr", str3);
        if (str4 != null) {
            map.put("package", URLEncoder.encode(str4));
        }
        map.put("signType", str5);
        if (str6 != null) {
            map.put("paySign", URLEncoder.encode(str6));
        }
        map.put("way", i16 + "");
        if (str7 != null) {
            map.put("jsapiH5Url", URLEncoder.encode(str7) + "");
        }
        setRequestData(map);
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.b5
    public int L() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.b5
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
    }

    public d5(String str, String str2, String str3, String str4, String str5, String str6, int i16, String str7, String str8) {
        HashMap map = new HashMap();
        map.put("appId", str);
        map.put("timeStamp", str2);
        map.put("nonceStr", str3);
        if (str4 != null) {
            map.put("package", URLEncoder.encode(str4));
        }
        map.put("signType", str5);
        if (str6 != null) {
            map.put("paySign", URLEncoder.encode(str6));
        }
        map.put("way", i16 + "");
        if (str7 != null) {
            map.put("androidSign", URLEncoder.encode(str7));
        }
        if (str8 != null) {
            map.put("androidPackage", URLEncoder.encode(str8));
        }
        setRequestData(map);
    }
}
