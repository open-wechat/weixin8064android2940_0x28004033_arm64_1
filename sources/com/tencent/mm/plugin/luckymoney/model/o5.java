package com.tencent.mm.plugin.luckymoney.model;

import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class o5 extends p5 {
    public o5(String str, String str2, int i16, int i17, String str3) {
        HashMap map = new HashMap();
        map.put("sendId", str + "");
        map.put("offset", i17 + "");
        map.put("type", i16 + "");
        map.put("receiveId", str2);
        map.put("ver", str3);
        setRequestData(map);
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.b5
    public String K() {
        return "/cgi-bin/mmpay-bin/deletelistwxhb";
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1612;
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.b5
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        com.tencent.mm.sdk.platformtools.m2.j("NetSceneLuckyMoneyMyRecordDelete", "onGYNetEnd", null);
    }
}
