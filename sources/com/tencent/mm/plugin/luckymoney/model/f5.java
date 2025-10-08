package com.tencent.mm.plugin.luckymoney.model;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.net.URLEncoder;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class f5 extends c5 {
    public d0 B;

    /* renamed from: h */
    public String f136630h;

    /* renamed from: i */
    public String f136631i;

    /* renamed from: m */
    public int f136632m;

    /* renamed from: n */
    public String f136633n;

    /* renamed from: o */
    public String f136634o;

    /* renamed from: p */
    public String f136635p;

    /* renamed from: q */
    public int f136636q;

    /* renamed from: r */
    public int f136637r;

    /* renamed from: s */
    public String f136638s;

    /* renamed from: t */
    public String f136639t;

    /* renamed from: u */
    public int f136640u;

    /* renamed from: v */
    public String f136641v;

    /* renamed from: w */
    public String f136642w;

    /* renamed from: x */
    public int f136643x;

    /* renamed from: y */
    public int f136644y;

    /* renamed from: z */
    public String f136645z = null;
    public long A = 0;

    public f5() {
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.b5
    public int L() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.b5
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneLuckyMoneyBusiBase", "errCode\uff1a%s errMsg\uff1a%s json\uff1a%s", Integer.valueOf(i16), str, jSONObject.toString());
        this.f136645z = jSONObject.toString();
        this.f136633n = jSONObject.optString("spidLogo");
        this.f136634o = jSONObject.optString("spidWishing");
        this.f136635p = jSONObject.optString("spidName");
        this.f136633n = jSONObject.optString("spidLogo");
        this.f136636q = jSONObject.optInt("hbStatus");
        this.f136637r = jSONObject.optInt("receiveStatus");
        this.f136638s = jSONObject.optString("statusMess");
        jSONObject.optString("hintMess");
        this.f136639t = jSONObject.optString("watermark");
        this.f136631i = jSONObject.optString("sendId");
        this.f136640u = jSONObject.optInt("focusFlag");
        this.f136641v = jSONObject.optString("focusWording");
        this.f136642w = jSONObject.optString("focusAppidUserName");
        this.f136643x = jSONObject.optInt("isFocus");
        this.f136644y = jSONObject.optInt("hbType");
        this.B = new d0();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("atomicFunc");
        if (jSONObjectOptJSONObject != null) {
            this.B.f136554d = jSONObjectOptJSONObject.optInt("enable");
            this.B.f136556f = jSONObjectOptJSONObject.optString("fissionContent");
            this.B.f136555e = jSONObjectOptJSONObject.optString("fissionUrl");
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("agree_duty");
        if (jSONObjectOptJSONObject2 != null) {
            jSONObjectOptJSONObject2.optString("agreed_flag", "-1");
            jSONObjectOptJSONObject2.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "");
            jSONObjectOptJSONObject2.optString("service_protocol_wording", "");
            jSONObjectOptJSONObject2.optString("service_protocol_url", "");
            jSONObjectOptJSONObject2.optString("button_wording", "");
            this.A = jSONObjectOptJSONObject2.optLong("delay_expired_time", 0L);
        }
        if (this.A > 0) {
            rg0.j1.i();
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WALLET_REALNAME_DISCLAIMER_QUERY_EXPIRED_TIME_LONG_SYNC, Long.valueOf(System.currentTimeMillis() + (this.A * 1000)));
        }
        t4.h(jSONObject.optJSONObject("operationTail"));
    }

    public f5(String str, String str2, int i16, String str3) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneLuckyMoneyBusiBase", "sendId:%s nativeUrl:%s way:%s", str, str2, Integer.valueOf(i16));
        this.f136630h = str2;
        this.f136631i = str;
        this.f136632m = i16;
        HashMap map = new HashMap();
        map.put("sendId", str);
        if (!x8.K0(str2)) {
            map.put("nativeUrl", URLEncoder.encode(str2));
        }
        map.put("way", i16 + "");
        map.put(AssistantStore.DownloadInfos.DownloadInfoColumns.CHANNELID, "2");
        map.put("package", str3);
        rg0.j1.i();
        long jLongValue = ((Long) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_REALNAME_DISCLAIMER_QUERY_EXPIRED_TIME_LONG_SYNC, 0L)).longValue();
        if (jLongValue > 0) {
            if (System.currentTimeMillis() < jLongValue) {
                map.put("agreeDuty", "0");
            } else {
                StringBuilder sb6 = new StringBuilder();
                rg0.j1.i();
                sb6.append((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_DISCLAIMER_NEED_AGERR_INT_SYNC, 1));
                sb6.append("");
                map.put("agreeDuty", sb6.toString());
            }
        }
        setRequestData(map);
    }
}
