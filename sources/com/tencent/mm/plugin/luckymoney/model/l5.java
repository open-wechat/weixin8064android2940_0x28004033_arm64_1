package com.tencent.mm.plugin.luckymoney.model;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class l5 extends k5 {
    public l5(String str, int i16, String str2) {
        HashMap map = new HashMap();
        map.put("ver", str);
        rg0.j1.i();
        map.put("walletType", String.valueOf(rg0.j1.u().d().l(339975, null)));
        map.put("hasSource", "" + i16);
        map.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "20");
        map.put("union_source", "0");
        if (!x8.K0(str2) && com.tencent.mm.storage.d3.E4(str2)) {
            map.put("chatroomUserCnt", ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).aa(str2) + "");
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneLuckyMoneyGetConfigUnion", "NetSceneLuckyMoneyGetConfigUnion request", null);
        setRequestData(map);
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.k5, com.tencent.mm.plugin.luckymoney.model.b5
    public String K() {
        return "/cgi-bin/mmpay-bin/unionhb/operationunionhb";
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.k5, com.tencent.mm.modelbase.n1
    public int getType() {
        return 4605;
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.k5, com.tencent.mm.plugin.luckymoney.model.b5
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneLuckyMoneyGetConfigUnion", "errCode: %s, errMsg: %s \uff0cjson\uff1a%s", Integer.valueOf(i16), str, jSONObject.toString());
        if (i16 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneLuckyMoneyGetConfigUnion", "hongbao operation fail, errCode:" + i16 + ", errMsg:" + str, null);
            return;
        }
        this.f136744m = jSONObject.optInt("randomAmount");
        this.f136742h = jSONObject.optString("randomWishing");
        this.f136745n = jSONObject.optString("notice");
        this.f136746o = jSONObject.optString("notice_url");
        this.f136743i = jSONObject.optInt("hasCanShareHongBao") == 1;
        jSONObject.optInt(oa.b.CURRENCY);
        this.f136747p = 1;
        this.f136748q = jSONObject.optString("currencyUint");
        this.f136749r = jSONObject.optString("currencyWording");
        this.f136750s = jSONObject.optString("unique_id");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneLuckyMoneyGetConfigUnion", "currency=" + this.f136747p + ";currencyUint=" + this.f136748q + ";currencyWording=" + this.f136749r + ";uniqueId=" + this.f136750s, null);
        x0 x0Var = new x0();
        x0Var.f136958f = jSONObject.optString("groupHint");
        x0Var.f136959g = jSONObject.optString("personalHint");
        x0Var.f136956d = jSONObject.optInt("totalNum", 100);
        x0Var.f136957e = com.tencent.mm.wallet_core.ui.r1.j(jSONObject.optString("totalAmount", "0"), "100", 2, RoundingMode.HALF_UP);
        x0Var.f136960h = com.tencent.mm.wallet_core.ui.r1.j(jSONObject.optString("perPersonMaxValue", "0"), "100", 2, RoundingMode.HALF_UP);
        x0Var.f136961i = com.tencent.mm.wallet_core.ui.r1.j(jSONObject.optString("perGroupMaxValue", "0"), "100", 2, RoundingMode.HALF_UP);
        x0Var.f136962m = com.tencent.mm.wallet_core.ui.r1.j(jSONObject.optString("perMinValue", "0"), "100", 2, RoundingMode.HALF_UP);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneLuckyMoneyGetConfigUnion", "config.maxTotalAmount: %s, config.perPersonMaxValue: %s\uff0cconfig.perGroupMaxValue\uff1a%s , config.perMinValue:%s", Double.valueOf(x0Var.f136957e), Double.valueOf(x0Var.f136960h), Double.valueOf(x0Var.f136961i), Double.valueOf(x0Var.f136962m));
        x0Var.f136963n = jSONObject.optInt("payShowBGFlag");
        x0Var.f136964o = this.f136747p;
        x0Var.f136965p = this.f136748q;
        x0Var.f136966q = this.f136749r;
        x0Var.f136967r = jSONObject.optString("foreignFaqUrl");
        x0Var.f136968s = jSONObject.optString("foreignHongBaoName");
        x0Var.f136969t = jSONObject.optString("showSourceAndMac");
        x0Var.f136970u = jSONObject.optString("coverinfo");
        String strOptString = jSONObject.optString("cover_jumpaction");
        if (!x8.K0(strOptString)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneLuckyMoneyGetConfigUnion", "cover_jumpaction: %s", strOptString);
            try {
                JSONObject jSONObject2 = new JSONObject(strOptString);
                m0 m0Var = new m0();
                m0Var.f136785d = jSONObject2.optBoolean("is_show");
                m0Var.f136786e = jSONObject2.optString("wording");
                m0Var.f136787f = jSONObject2.optString("icon_url");
                m0Var.f136790i = jSONObject2.optString("action_app_username");
                m0Var.f136788g = jSONObject2.optInt("action_type", 0);
                m0Var.f136789h = jSONObject2.optString("action_url");
                x0Var.f136972w = m0Var;
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneLuckyMoneyGetConfigUnion", e16, "", new Object[0]);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneLuckyMoneyGetConfigUnion", "foreignFaqUrl: %s, foreignHongBaoName: %s", x0Var.f136967r, x0Var.f136968s);
        j13.m.ma().ga().i(x0Var);
        this.f136751t = t4.h(jSONObject.optJSONObject("operationHeader"));
        this.f136752u = t4.h(jSONObject.optJSONObject("operationTail"));
        this.f136753v = t4.h(jSONObject.optJSONObject("operationNext"));
        this.f136754w = t4.h(jSONObject.optJSONObject("operationMiddle"));
        int iOptInt = jSONObject.optInt("sceneSwitch");
        rg0.j1.i();
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_NEWYEAR_UNION_SWITCH_INT_SYNC, Integer.valueOf(iOptInt));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneLuckyMoneyGetConfigUnion", "sceneSwitch:" + iOptInt, null);
        this.f136756y = jSONObject.optInt("scenePicSwitch");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneLuckyMoneyGetConfigUnion", "scenePicSwitch:" + this.f136756y, null);
        int iOptInt2 = jSONObject.optInt("enableYearHbExpression");
        this.A = iOptInt2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneLuckyMoneyGetConfigUnion", "enableYearHbExpression:%s", Integer.valueOf(iOptInt2));
        this.f136757z = jSONObject.optInt("enableSelfie");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneLuckyMoneyGetConfigUnion", "enableSelfIe:" + this.f136757z, null);
        this.B = jSONObject.optInt("enableNormalSelfie");
        this.C = jSONObject.optInt("enableNormalAllExpression");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneLuckyMoneyGetConfigUnion", "enableNormalSelfie:%s enableNormalAllExpression:%s", Integer.valueOf(this.B), Integer.valueOf(this.C));
        int iOptInt3 = jSONObject.optInt("enableWeishiHb");
        rg0.j1.i();
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_WEISHI_UNION_SWITCH_INT_SYNC, Integer.valueOf(iOptInt3));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneLuckyMoneyGetConfigUnion", "weishiHbSwitch:" + iOptInt3, null);
        String strOptString2 = jSONObject.optString("wishing");
        this.f136755x = strOptString2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneLuckyMoneyGetConfigUnion", "wishing: %s", strOptString2);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("yearMess");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneLuckyMoneyGetConfigUnion", "yearMessJson is empty!", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneLuckyMoneyGetConfigUnion", "yearMessJson length:" + jSONArrayOptJSONArray.length(), null);
            this.D = new LinkedList();
            for (int i17 = 0; i17 < jSONArrayOptJSONArray.length(); i17++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i17);
                s4 s4Var = new s4();
                s4Var.f136877a = jSONObjectOptJSONObject.optInt("yearAmount", 0);
                s4Var.f136878b = jSONObjectOptJSONObject.optString("yearWish");
                this.D.add(s4Var);
            }
        }
        N();
    }
}
