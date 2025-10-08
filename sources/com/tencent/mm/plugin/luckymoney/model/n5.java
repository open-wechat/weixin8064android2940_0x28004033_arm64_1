package com.tencent.mm.plugin.luckymoney.model;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class n5 extends p5 {

    /* renamed from: h */
    public a4 f136809h;

    /* renamed from: i */
    public List f136810i;

    /* renamed from: m */
    public String f136811m;

    /* renamed from: n */
    public String f136812n;

    /* renamed from: o */
    public String f136813o = null;

    public n5(int i16, int i17, int i18, String str, String str2, String str3) {
        HashMap map = new HashMap();
        map.put("limit", i16 + "");
        map.put("offset", i17 + "");
        map.put("type", i18 + "");
        map.put("year", str);
        map.put("ver", str2);
        map.put("processContent", str3);
        setRequestData(map);
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.b5
    public String K() {
        return "/cgi-bin/mmpay-bin/qrylistwxhb";
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1514;
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.b5
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        String[] strArrSplit;
        try {
            this.f136809h = t4.f(jSONObject);
            this.f136810i = new ArrayList();
            String strOptString = jSONObject.optString("years");
            if (!x8.K0(strOptString) && (strArrSplit = strOptString.split("\\|")) != null) {
                for (String str2 : strArrSplit) {
                    this.f136810i.add(str2);
                }
            }
            this.f136811m = jSONObject.optString("recordYear");
            this.f136813o = jSONObject.optString("clickedUrl");
            this.f136812n = jSONObject.optString("processContent");
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneLuckyMoneyNormalBase", e16, "", new Object[0]);
        }
    }
}
