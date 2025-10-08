package com.tencent.mm.plugin.luckymoney.model;

import com.tencent.mm.plugin.wallet_core.id_verify.util.RealnameGuideHelper;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.net.URLEncoder;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class t5 extends s5 {
    public t5(int i16, int i17, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.f136884i = str;
        this.f136885m = str2;
        this.f136886n = str5;
        HashMap map = new HashMap();
        map.put("msgType", i16 + "");
        map.put(AssistantStore.DownloadInfos.DownloadInfoColumns.CHANNELID, i17 + "");
        map.put("sendId", str);
        if (!x8.K0(str2)) {
            map.put("nativeUrl", URLEncoder.encode(str2));
        }
        if (!x8.K0(str3)) {
            map.put("headImg", URLEncoder.encode(str3));
            map.put("nickName", URLEncoder.encode(str4 == null ? "" : str4));
        }
        map.put("sessionUserName", str5);
        map.put("ver", str6);
        map.put("timingIdentifier", str7);
        map.put("union_source", "0");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneOpenLuckyMoneyUnion", "NetSceneOpenLuckyMoneyUnion request", null);
        setRequestData(map);
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.s5, com.tencent.mm.plugin.luckymoney.model.b5
    public String K() {
        return "/cgi-bin/mmpay-bin/unionhb/openunionhb";
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.s5, com.tencent.mm.modelbase.n1
    public int getType() {
        return 5148;
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.s5, com.tencent.mm.plugin.luckymoney.model.b5
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneOpenLuckyMoneyUnion", "errCode: %s, errMsg: %s \uff0cjson\uff1a%s", Integer.valueOf(i16), str, jSONObject.toString());
        try {
            this.f136883h = t4.d(jSONObject);
            LuckyMoneyEmojiSwitch luckyMoneyEmojiSwitchA = LuckyMoneyEmojiSwitch.a(jSONObject);
            this.f136890r = luckyMoneyEmojiSwitchA;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneOpenLuckyMoneyUnion", "luckyMoneyEmojiSwitch:%s", luckyMoneyEmojiSwitchA.toString());
            this.f136891s = jSONObject.optString("expression_md5");
            int iOptInt = jSONObject.optInt("expression_type");
            this.f136892t = iOptInt;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneOpenLuckyMoneyUnion", "expressionmd5:%s expressiontype:%s", this.f136891s, Integer.valueOf(iOptInt));
            if (i16 == 0 && jSONObject.has("real_name_info") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("real_name_info")) != null) {
                String strOptString = jSONObjectOptJSONObject.optString("guide_flag");
                String strOptString2 = jSONObjectOptJSONObject.optString("guide_wording");
                String strOptString3 = jSONObjectOptJSONObject.optString("left_button_wording");
                String strOptString4 = jSONObjectOptJSONObject.optString("right_button_wording");
                String strOptString5 = jSONObjectOptJSONObject.optString("upload_credit_url");
                RealnameGuideHelper realnameGuideHelper = new RealnameGuideHelper();
                this.f136888p = realnameGuideHelper;
                realnameGuideHelper.d(strOptString, strOptString2, strOptString3, strOptString4, strOptString5, 1003);
            }
            if (jSONObject.has("intercept_win")) {
                this.f136893u = com.tencent.mm.plugin.wallet_core.utils.n.a(jSONObject.optJSONObject("intercept_win"));
            }
            this.f136887o = jSONObject.optString("SystemMsgContext");
            int iOptInt2 = jSONObject.optInt("showYearExpression");
            this.f136889q = iOptInt2;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneOpenLuckyMoneyUnion", "showYearExpression:%s", Integer.valueOf(iOptInt2));
            if (i16 == 0 && !x8.K0(this.f136887o) && !nt0.b2.J(this.f136886n)) {
                try {
                    z4.q(this.f136887o, this.f136886n);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneOpenLuckyMoneyUnion", "insertLocalSysMsgIfNeed error: %s", e16.getMessage());
                }
            }
            N();
        } catch (JSONException e17) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneOpenLuckyMoneyUnion", "parse luckyMoneyDetail fail: " + e17.getLocalizedMessage(), null);
        }
    }
}
