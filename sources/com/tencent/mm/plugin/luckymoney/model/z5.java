package com.tencent.mm.plugin.luckymoney.model;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.net.URLEncoder;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class z5 extends y5 {
    public z5(int i16, int i17, String str, String str2, int i18, String str3) {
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
        map.put("union_source", "0");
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
        if (!x8.K0(str2)) {
            map.put("nativeUrl", URLEncoder.encode(str2));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneReceiveLuckyMoneyUnion", "NetSceneReceiveLuckyMoneyUnion request", null);
        setRequestData(map);
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.y5, com.tencent.mm.plugin.luckymoney.model.b5
    public String K() {
        return "/cgi-bin/mmpay-bin/unionhb/receiveunionhb";
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.y5, com.tencent.mm.modelbase.n1
    public int getType() {
        return 4536;
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.y5, com.tencent.mm.plugin.luckymoney.model.b5
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneReceiveLuckyMoneyUnion", "errCode: %s, errMsg: %s \uff0cjson\uff1a%s", Integer.valueOf(i16), str, jSONObject.toString());
        this.f137008o = jSONObject.optString("sendNick");
        this.f137010q = jSONObject.optString("sendHeadImg");
        this.f137012s = jSONObject.optInt("hbStatus");
        this.f137013t = jSONObject.optInt("receiveStatus");
        this.f137014u = jSONObject.optString("statusMess");
        this.f137016w = jSONObject.optString("wishing");
        this.f137017x = jSONObject.optInt("isSender");
        this.f137011r = jSONObject.optLong("sceneAmount");
        jSONObject.optLong("sceneRecTimeStamp");
        this.f137018y = jSONObject.optInt("hbType");
        jSONObject.optString("watermark");
        this.f137015v = jSONObject.optString("externMess");
        this.f137019z = jSONObject.optString("sendUserName");
        t4.h(jSONObject.optJSONObject("operationTail"));
        this.I = jSONObject.optInt("scenePicSwitch");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("agree_duty");
        if (jSONObjectOptJSONObject != null) {
            this.C = jSONObjectOptJSONObject.optString("agreed_flag", "-1");
            this.D = jSONObjectOptJSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "");
            this.E = jSONObjectOptJSONObject.optString("service_protocol_wording", "");
            this.F = jSONObjectOptJSONObject.optString("service_protocol_url", "");
            this.G = jSONObjectOptJSONObject.optString("button_wording", "");
            this.H = jSONObjectOptJSONObject.optLong("delay_expired_time", 0L);
        }
        if (this.H > 0) {
            rg0.j1.i();
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WALLET_REALNAME_DISCLAIMER_QUERY_EXPIRED_TIME_LONG_SYNC, Long.valueOf(System.currentTimeMillis() + (this.H * 1000)));
        }
        e6 e6Var = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneReceiveLuckyMoneyUnion", "scenePicSwitch:" + this.I, null);
        this.f137003J = jSONObject.optInt("preStrainFlag", 1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneReceiveLuckyMoneyUnion", "preStrainFlag:" + this.f137003J, null);
        int iOptInt = jSONObject.optInt("showYearExpression");
        this.K = iOptInt;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneReceiveLuckyMoneyUnion", "showYearExpression:%s", Integer.valueOf(iOptInt));
        int iOptInt2 = jSONObject.optInt("showRecNormalExpression");
        this.L = iOptInt2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneReceiveLuckyMoneyUnion", "showRecNormalExpression:%s", Integer.valueOf(iOptInt2));
        rg0.j1.i();
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_NEWYEAR_HONGBAO_IMAGE_PRESTRAIN_FLAG_INT_SYNC, Integer.valueOf(this.f137003J));
        this.P = jSONObject.optString("timingIdentifier");
        jSONObject.optString("effectResource");
        this.M = jSONObject.optString("expression_md5");
        int iOptInt3 = jSONObject.optInt("expression_type");
        this.N = iOptInt3;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneReceiveLuckyMoneyUnion", "expressionmd5:%s expressiontype:%s", this.M, Integer.valueOf(iOptInt3));
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("showSourceRec");
        if (jSONObjectOptJSONObject2 != null) {
            e6Var = new e6();
            e6Var.f136600a = t4.b(jSONObjectOptJSONObject2);
        }
        this.Q = e6Var;
        N();
    }
}
