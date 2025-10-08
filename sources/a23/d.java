package a23;

import com.tencent.mm.plugin.luckymoney.model.i5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.net.URLEncoder;
import java.util.HashMap;

/* loaded from: classes10.dex */
public class d extends i5 {
    public d(String str, int i16, int i17, String str2, String str3, String str4, String str5, int i18) {
        this(str, i16, i17, str2, str3, "", str4, str5, i18);
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.i5, com.tencent.mm.plugin.luckymoney.model.b5
    public String K() {
        return "/cgi-bin/mmpay-bin/ftfhb/channelliveqrydetailwxhb";
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.i5, com.tencent.mm.modelbase.n1
    public int getType() {
        return 4339;
    }

    public d(String str, int i16, int i17, String str2, long j16, String str3, String str4, String str5, String str6, int i18) {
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
        map.put("liveid", str5);
        map.put("liveattach", str6);
        if (i18 > 0) {
            map.put("channellive_sender_flag", String.valueOf(i18));
        }
        m2.j("MicroMsg.NetSceneLiveQryLuckyMoneyDetail", "sendId: %s, limit: %s\uff0coffet: %s, nativeUrl: %s\uff0cprocessContent: %s", str, Integer.valueOf(i16), Integer.valueOf(i17), str2, str4);
        setRequestData(map);
    }

    public d(String str, int i16, int i17, String str2, String str3, String str4, String str5, String str6, int i18) {
        HashMap map = new HashMap();
        map.put("sendId", str);
        map.put("limit", i16 + "");
        map.put("offset", i17 + "");
        if (!x8.K0(str2)) {
            map.put("nativeUrl", URLEncoder.encode(str2));
        }
        map.put("ver", str3);
        map.put("processContent", str4);
        map.put("liveid", str5);
        map.put("liveattach", str6);
        if (i18 > 0) {
            map.put("channellive_sender_flag", String.valueOf(i18));
        }
        m2.j("MicroMsg.NetSceneLiveQryLuckyMoneyDetail", "sendId: %s, limit: %s\uff0coffet: %s, nativeUrl: %s\uff0cprocessContent: %s", str, Integer.valueOf(i16), Integer.valueOf(i17), str2, str4);
        setRequestData(map);
    }
}
