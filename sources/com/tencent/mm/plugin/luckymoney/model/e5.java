package com.tencent.mm.plugin.luckymoney.model;

import com.tencent.mm.plugin.wallet_core.id_verify.util.RealnameGuideHelper;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.net.URLEncoder;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class e5 extends c5 {

    /* renamed from: h */
    public final String f136588h;

    /* renamed from: i */
    public String f136589i;

    /* renamed from: m */
    public int f136590m;

    /* renamed from: n */
    public String f136591n;

    /* renamed from: o */
    public String f136592o;

    /* renamed from: p */
    public long f136593p;

    /* renamed from: q */
    public int f136594q;

    /* renamed from: r */
    public d0 f136595r;

    /* renamed from: s */
    public String f136596s;

    /* renamed from: t */
    public z0 f136597t = null;

    /* renamed from: u */
    public RealnameGuideHelper f136598u;

    /* renamed from: v */
    public com.tencent.mm.plugin.wallet_core.utils.n f136599v;

    public e5(String str, String str2, int i16, String str3, String str4) {
        this.f136588h = str;
        HashMap map = new HashMap();
        map.put("sendId", str);
        if (!x8.K0(str2)) {
            map.put("nativeUrl", URLEncoder.encode(str2));
        }
        map.put("way", i16 + "");
        map.put(AssistantStore.DownloadInfos.DownloadInfoColumns.CHANNELID, "2");
        map.put("package", str3);
        map.put("sessionUserName", str4);
        setRequestData(map);
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.b5
    public int L() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.b5
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneLuckyMoneyBusiOpen", "errCode: %s, errMsg: %s \uff0cjson\uff1a%s", Integer.valueOf(i16), str, jSONObject.toString());
        this.f136589i = jSONObject.optString("spidName");
        jSONObject.optInt("hbStatus");
        this.f136590m = jSONObject.optInt("receiveStatus");
        this.f136591n = jSONObject.optString("statusMess");
        this.f136592o = jSONObject.optString("hintMess");
        this.f136593p = jSONObject.optLong("amount");
        jSONObject.optInt("recNum");
        this.f136594q = jSONObject.optInt("totalNum");
        this.f136595r = new d0();
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("atomicFunc");
        if (jSONObjectOptJSONObject2 != null) {
            this.f136595r.f136554d = jSONObjectOptJSONObject2.optInt("enable");
            this.f136595r.f136556f = jSONObjectOptJSONObject2.optString("fissionContent");
            this.f136595r.f136555e = jSONObjectOptJSONObject2.optString("fissionUrl");
        }
        jSONObject.optInt("focusFlag");
        jSONObject.optString("focusWording");
        jSONObject.optString("focusAppidUserName");
        jSONObject.optInt("isFocus");
        this.f136596s = jSONObject.optString("smallHbButtonMess");
        try {
            z0 z0VarD = t4.d(jSONObject);
            this.f136597t = z0VarD;
            z0VarD.f137027m = jSONObject.optString("spidLogo");
            this.f136597t.f137026i = jSONObject.optString("spidName");
            this.f136597t.f137025h = jSONObject.optString("spidWishing");
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneLuckyMoneyBusiOpen", "parse luckyMoneyDetail fail: " + e16.getLocalizedMessage(), null);
        }
        if (i16 == 0 && jSONObject.has("real_name_info") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("real_name_info")) != null) {
            String strOptString = jSONObjectOptJSONObject.optString("guide_flag");
            String strOptString2 = jSONObjectOptJSONObject.optString("guide_wording");
            String strOptString3 = jSONObjectOptJSONObject.optString("left_button_wording");
            String strOptString4 = jSONObjectOptJSONObject.optString("right_button_wording");
            String strOptString5 = jSONObjectOptJSONObject.optString("upload_credit_url");
            RealnameGuideHelper realnameGuideHelper = new RealnameGuideHelper();
            this.f136598u = realnameGuideHelper;
            realnameGuideHelper.d(strOptString, strOptString2, strOptString3, strOptString4, strOptString5, 1005);
        }
        if (i16 == 0 && jSONObject.has("intercept_win")) {
            this.f136599v = com.tencent.mm.plugin.wallet_core.utils.n.a(jSONObject.optJSONObject("intercept_win"));
        }
    }
}
