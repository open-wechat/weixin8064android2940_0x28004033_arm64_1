package a23;

import com.tencent.mm.plugin.luckymoney.model.s5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class b extends s5 {
    public int B;
    public int C;
    public final Map D;

    public b(int i16, int i17, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i18) {
        this.B = 0;
        this.C = 0;
        this.D = null;
        this.f136884i = str;
        this.f136885m = str2;
        this.f136886n = str5;
        HashMap map = new HashMap();
        this.D = map;
        map.put("msgType", i16 + "");
        map.put(AssistantStore.DownloadInfos.DownloadInfoColumns.CHANNELID, i17 + "");
        map.put("sendId", str);
        if (!x8.K0(str2)) {
            map.put("nativeUrl", URLEncoder.encode(str2));
        }
        if (!x8.K0(str3)) {
            map.put("headImg", URLEncoder.encode(str3));
            map.put("nickName", URLEncoder.encode(str4 != null ? str4 : ""));
        }
        map.put("ver", str6);
        map.put("timingIdentifier", str7);
        map.put("left_button_continue", str8);
        map.put("liveid", str9);
        map.put("liveattach", str10);
        if (i18 > 0) {
            map.put("channellive_sender_flag", String.valueOf(i18));
        }
        m2.j("MicroMsg.NetSceneLiveOpenLuckyMoney", "NetSceneOpenLuckyMoney request", null);
        setRequestData(map);
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.s5, com.tencent.mm.plugin.luckymoney.model.b5
    public String K() {
        return "/cgi-bin/mmpay-bin/ftfhb/channelliveopenwxhb";
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.b5
    public void M(int i16, JSONObject jSONObject) {
        int i17;
        if (i16 == 0 || jSONObject == null) {
            m2.j("MicroMsg.NetSceneLiveOpenLuckyMoney", "needCallbackWhenError error ok or json null", null);
            this.B = 0;
            this.C = 0;
            return;
        }
        int iOptInt = jSONObject.optInt("tryafterms");
        m2.j("MicroMsg.NetSceneLiveOpenLuckyMoney", "needCallbackWhenError delayTimeMS: %s, retryTimes: %s, errCode: %s", Integer.valueOf(iOptInt), Integer.valueOf(this.B), Integer.valueOf(i16));
        if (iOptInt <= 0 || (i17 = this.B) >= 1) {
            this.B = 0;
            this.C = 0;
        } else {
            this.B = i17 + 1;
            this.C = Math.min(iOptInt, 5000);
        }
    }

    public b O() {
        Map map = this.D;
        if (map == null) {
            return null;
        }
        ((HashMap) map).put("policy_retry", String.valueOf(1));
        b bVar = new b(map);
        bVar.f136884i = this.f136884i;
        bVar.f136885m = this.f136885m;
        bVar.f136886n = this.f136886n;
        bVar.B = this.B;
        return bVar;
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.s5, com.tencent.mm.modelbase.n1
    public int getType() {
        return 4595;
    }

    public b(Map map) {
        this.B = 0;
        this.C = 0;
        this.D = null;
        setRequestData(map);
    }
}
