package com.tencent.mm.plugin.luckymoney.model;

import com.tencent.mm.sdk.platformtools.x8;
import java.net.URLEncoder;
import java.util.HashMap;

/* loaded from: classes10.dex */
public class j5 extends i5 {
    public j5(String str, int i16, int i17, String str2, String str3) {
        this(str, i16, i17, str2, str3, "");
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.i5, com.tencent.mm.plugin.luckymoney.model.b5
    public String K() {
        return "/cgi-bin/mmpay-bin/unionhb/qrydetailunionhb";
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.i5, com.tencent.mm.modelbase.n1
    public int getType() {
        return 4395;
    }

    public j5(String str, int i16, int i17, String str2, long j16, String str3, String str4) {
        HashMap map = new HashMap();
        map.put("sendId", str);
        map.put("limit", i16 + "");
        map.put("offset", i17 + "");
        if (!x8.K0(str2)) {
            map.put("nativeUrl", URLEncoder.encode(str2));
        }
        map.put("befortTimestamp", j16 + "");
        map.put("ver", str3);
        map.put("processContent", str4);
        map.put("union_source", "0");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneLuckyMoneyDetailUnion", "sendId: %s, limit: %s\uff0coffet: %s, nativeUrl: %s\uff0cprocessContent: %s", str, Integer.valueOf(i16), Integer.valueOf(i17), str2, str4);
        setRequestData(map);
    }

    public j5(String str, int i16, int i17, String str2, String str3, String str4) {
        HashMap map = new HashMap();
        map.put("sendId", str);
        map.put("limit", i16 + "");
        map.put("offset", i17 + "");
        if (!x8.K0(str2)) {
            map.put("nativeUrl", URLEncoder.encode(str2));
        }
        map.put("ver", str3);
        map.put("processContent", str4);
        map.put("union_source", "0");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneLuckyMoneyDetailUnion", "sendId: %s, limit: %s\uff0coffet: %s, nativeUrl: %s\uff0cprocessContent: %s", str, Integer.valueOf(i16), Integer.valueOf(i17), str2, str4);
        setRequestData(map);
    }
}
