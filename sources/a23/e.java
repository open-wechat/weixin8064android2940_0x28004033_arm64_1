package a23;

import com.tencent.mm.plugin.luckymoney.model.y5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.net.URLEncoder;
import java.util.HashMap;
import rg0.j1;

/* loaded from: classes10.dex */
public class e extends y5 {
    public e(int i16, int i17, String str, String str2, int i18, String str3, String str4, String str5, String str6, int i19) {
        this.f137004h = i16;
        this.f137005i = i17;
        this.f137006m = str;
        this.f137007n = str2;
        HashMap map = new HashMap();
        map.put("msgType", i16 + "");
        map.put(AssistantStore.DownloadInfos.DownloadInfoColumns.CHANNELID, i17 + "");
        map.put("sendId", str);
        map.put("inWay", i18 + "");
        map.put("ver", str3);
        j1.i();
        long jLongValue = ((Long) j1.u().d().m(y2.USERINFO_WALLET_REALNAME_DISCLAIMER_QUERY_EXPIRED_TIME_LONG_SYNC, 0L)).longValue();
        if (jLongValue > 0) {
            if (System.currentTimeMillis() < jLongValue) {
                map.put("agreeDuty", "0");
            } else {
                StringBuilder sb6 = new StringBuilder();
                j1.i();
                sb6.append((Integer) j1.u().d().m(y2.USERINFO_WALLET_DISCLAIMER_NEED_AGERR_INT_SYNC, 1));
                sb6.append("");
                map.put("agreeDuty", sb6.toString());
            }
        }
        if (!x8.K0(str2)) {
            map.put("nativeUrl", URLEncoder.encode(str2));
        }
        map.put("group_name", str4);
        map.put("liveid", str5);
        map.put("liveattach", str6);
        if (i19 > 0) {
            map.put("channellive_sender_flag", String.valueOf(i19));
        }
        m2.j("MicroMsg.NetSceneLiveReceiveLuckyMoney", "NetSceneReceiveLuckyMoney request", null);
        setRequestData(map);
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.y5, com.tencent.mm.plugin.luckymoney.model.b5
    public String K() {
        return "/cgi-bin/mmpay-bin/ftfhb/channellivereceivewxhb";
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.y5, com.tencent.mm.modelbase.n1
    public int getType() {
        return 4717;
    }
}
