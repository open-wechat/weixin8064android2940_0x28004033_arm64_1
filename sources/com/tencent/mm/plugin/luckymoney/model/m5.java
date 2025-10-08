package com.tencent.mm.plugin.luckymoney.model;

import com.tencent.mm.sdk.platformtools.x8;
import java.net.URLEncoder;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class m5 extends p5 {

    /* renamed from: h, reason: collision with root package name */
    public String f136798h;

    public m5(int i16, long j16, long j17, int i17, String str, String str2, String str3, String str4, int i18) {
        HashMap map = new HashMap();
        map.put("totalNum", i16 + "");
        map.put("totalAmount", j16 + "");
        map.put("perValue", j17 + "");
        map.put("hbType", i17 + "");
        boolean z16 = x8.f182599a;
        map.put("wishing", URLEncoder.encode(str == null ? "" : str));
        map.put(oa.b.CURRENCY, i18 + "");
        if (!x8.K0(str3)) {
            map.put("headImg", URLEncoder.encode(str3));
        }
        map.put("nickName", URLEncoder.encode(str4 == null ? "" : str4));
        if (!x8.K0(str2)) {
            map.put(gl.d4.COL_USERNAME, URLEncoder.encode(str2));
            if (com.tencent.mm.storage.d3.E4(str2)) {
                map.put("chatroomUserCnt", ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).aa(str2) + "");
            }
        }
        setRequestData(map);
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.b5
    public String K() {
        return "/cgi-bin/mmpay-bin/h5requestwxhb";
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.b5
    public int L() {
        return 0;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1647;
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.b5
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneLuckyMoneyH5Request", "NetSceneLuckyMoneyH5Request response errCode=" + i16 + " content:" + jSONObject.toString(), null);
        if (i16 == 0) {
            this.f136798h = jSONObject.optString("payUrl");
        }
    }
}
