package com.tencent.mm.plugin.luckymoney.model;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.fl4;

/* loaded from: classes10.dex */
public class k5 extends p5 {
    public int A;
    public int B;
    public int C;
    public LinkedList D;
    public String E;
    public String F;
    public boolean G;
    public fl4 H;

    /* renamed from: h */
    public String f136742h;

    /* renamed from: i */
    public boolean f136743i;

    /* renamed from: m */
    public int f136744m;

    /* renamed from: n */
    public String f136745n;

    /* renamed from: o */
    public String f136746o;

    /* renamed from: p */
    public int f136747p;

    /* renamed from: q */
    public String f136748q;

    /* renamed from: r */
    public String f136749r;

    /* renamed from: s */
    public String f136750s;

    /* renamed from: t */
    public b6 f136751t;

    /* renamed from: u */
    public b6 f136752u;

    /* renamed from: v */
    public b6 f136753v;

    /* renamed from: w */
    public b6 f136754w;

    /* renamed from: x */
    public String f136755x;

    /* renamed from: y */
    public int f136756y;

    /* renamed from: z */
    public int f136757z;

    public k5() {
        this.f136756y = 0;
        this.f136757z = 0;
        this.A = 0;
        this.B = 0;
        this.C = 0;
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.b5
    public String K() {
        return "/cgi-bin/mmpay-bin/operationwxhb";
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void N() {
        /*
            r4 = this;
            rg0.j1.i()
            rg0.b0 r0 = rg0.j1.u()
            com.tencent.mm.storage.r2 r0 = r0.d()
            com.tencent.mm.storage.y2 r1 = com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_HONGBAO_LOCAL_SWITCH_INT
            r2 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            java.lang.Object r0 = r0.m(r1, r3)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            java.lang.Class<iw1.e0> r1 = iw1.e0.class
            bv4.m r1 = bv4.n0.c(r1)
            iw1.e0 r1 = (iw1.e0) r1
            iw1.d0 r3 = iw1.d0.clicfg_hongbao_emoji_all_switch
            oy1.e r1 = (oy1.e) r1
            int r1 = r1.sa(r3, r2)
            r3 = 1
            if (r0 != r3) goto L31
            r0 = r3
            goto L32
        L31:
            r0 = r2
        L32:
            if (r0 != 0) goto L39
            if (r1 != r3) goto L37
            r2 = r3
        L37:
            if (r2 == 0) goto L41
        L39:
            r4.B = r3
            r4.C = r3
            r4.f136757z = r3
            r4.A = r3
        L41:
            int r0 = r4.B
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r1 = r4.C
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            int r2 = r4.f136757z
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r3 = r4.A
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r1, r2, r3}
            java.lang.String r1 = "MicroMsg.NetSceneLuckyMoneyGetConfig"
            java.lang.String r2 = "[localSwitch] enableNormalSelfie:%s enableNormalAllExpression:%s enableSelfie:%s enableYearHbExpression:%s"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.model.k5.N():void");
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1554;
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.b5
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneLuckyMoneyGetConfig", "[onGYNetEnd] errCode: %s, errMsg: %s \uff0cjson\uff1a%s", Integer.valueOf(i16), str, jSONObject.toString());
        if (i16 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneLuckyMoneyGetConfig", "[onGYNetEnd] hongbao operation fail, errCode:" + i16 + ", errMsg:" + str, null);
            return;
        }
        this.f136744m = jSONObject.optInt("randomAmount");
        this.f136742h = jSONObject.optString("randomWishing");
        this.f136745n = jSONObject.optString("notice");
        this.f136746o = jSONObject.optString("notice_url");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("notice_item");
        if (jSONObjectOptJSONObject != null) {
            fl4 fl4Var = new fl4();
            this.H = fl4Var;
            fl4Var.f399148d = jSONObjectOptJSONObject.optInt("is_show_notice", 0);
            this.H.f399149e = jSONObjectOptJSONObject.optString("wording");
            this.H.f399151g = jSONObjectOptJSONObject.optString("jump_url");
            this.H.f399150f = jSONObjectOptJSONObject.optString("left_icon");
            this.H.f399152h = jSONObjectOptJSONObject.optString("notice_id");
        }
        this.f136743i = jSONObject.optInt("hasCanShareHongBao") == 1;
        this.f136747p = jSONObject.optInt(oa.b.CURRENCY);
        this.f136748q = jSONObject.optString("currencyUint");
        this.f136749r = jSONObject.optString("currencyWording");
        this.f136750s = jSONObject.optString("unique_id");
        x0 x0Var = new x0();
        x0Var.f136958f = jSONObject.optString("groupHint");
        x0Var.f136959g = jSONObject.optString("personalHint");
        x0Var.f136957e = jSONObject.optLong("totalAmount", 200000L) / 100.0d;
        x0Var.f136956d = jSONObject.optInt("totalNum", 100);
        x0Var.f136960h = jSONObject.optLong("perPersonMaxValue", 20000L) / 100.0d;
        x0Var.f136961i = jSONObject.optLong("perGroupMaxValue", 20000L) / 100.0d;
        x0Var.f136962m = jSONObject.optLong("perMinValue", 1L) / 100.0d;
        x0Var.f136963n = jSONObject.optInt("payShowBGFlag");
        x0Var.f136971v = jSONObject.optBoolean("enableExclusiveHb");
        x0Var.f136964o = this.f136747p;
        x0Var.f136965p = this.f136748q;
        x0Var.f136966q = this.f136749r;
        x0Var.f136967r = jSONObject.optString("foreignFaqUrl");
        x0Var.f136968s = jSONObject.optString("foreignHongBaoName");
        x0Var.f136969t = jSONObject.optString("showSourceAndMac");
        x0Var.f136970u = jSONObject.optString("coverinfo");
        x0Var.f136973x = jSONObject.optInt("f2f_total_num", 100);
        x0Var.A = com.tencent.mm.wallet_core.ui.r1.j(jSONObject.optString("f2f_pay_max_amount", "200000"), "100", 2, RoundingMode.HALF_UP);
        x0Var.f136974y = com.tencent.mm.wallet_core.ui.r1.j(jSONObject.optString("f2f_person_max_amount", "20000"), "100", 2, RoundingMode.HALF_UP);
        x0Var.f136975z = com.tencent.mm.wallet_core.ui.r1.j(jSONObject.optString("f2f_person_min_amount", "1"), "100", 2, RoundingMode.HALF_UP);
        String strOptString = jSONObject.optString("cover_jumpaction");
        if (!x8.K0(strOptString)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneLuckyMoneyGetConfig", "[onGYNetEnd] get cover_jumpaction: %s", strOptString);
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
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneLuckyMoneyGetConfig", e16, "", new Object[0]);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneLuckyMoneyGetConfig", "[onGYNetEnd] [foreign config] foreignFaqUrl: %s, foreignHongBaoName: %s, enableExclusiveHb: %s", x0Var.f136967r, x0Var.f136968s, Boolean.valueOf(x0Var.f136971v));
        j13.m.ma().aa().i(x0Var);
        this.f136751t = t4.h(jSONObject.optJSONObject("operationHeader"));
        this.f136752u = t4.h(jSONObject.optJSONObject("operationTail"));
        this.f136753v = t4.h(jSONObject.optJSONObject("operationNext"));
        this.f136754w = t4.h(jSONObject.optJSONObject("operationMiddle"));
        int iOptInt = jSONObject.optInt("sceneSwitch");
        rg0.j1.i();
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_NEWYEAR_SWITCH_INT_SYNC, Integer.valueOf(iOptInt));
        this.f136756y = jSONObject.optInt("scenePicSwitch");
        this.A = jSONObject.optInt("enableYearHbExpression");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneLuckyMoneyGetConfig", "[onGYNetEnd] [newYear config 1] sceneSwitch:%s, scenePicSwitch:%s , enableYearHbExpression:%s", Integer.valueOf(iOptInt), Integer.valueOf(this.f136756y), Integer.valueOf(this.A));
        this.f136757z = jSONObject.optInt("enableSelfie");
        this.B = jSONObject.optInt("enableNormalSelfie");
        this.C = jSONObject.optInt("enableNormalAllExpression");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneLuckyMoneyGetConfig", "[onGYNetEnd] [SelfIe config] enableSelfIe:%s, enableNormalSelfie:%s enableNormalAllExpression:%s", Integer.valueOf(this.f136757z), Integer.valueOf(this.B), Integer.valueOf(this.C));
        int iOptInt2 = jSONObject.optInt("enableWeishiHb");
        rg0.j1.i();
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_WEISHI_SWITCH_INT_SYNC, Integer.valueOf(iOptInt2));
        int iOptInt3 = jSONObject.optInt("enableLiveHb");
        rg0.j1.i();
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_LIVE_SWITCH_INT_SYNC, Integer.valueOf(iOptInt3));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneLuckyMoneyGetConfig", "[onGYNetEnd] [hbtype config] newYearSwitch:%s , liveHbSwitch: %s , weishiHbSwitch: %s", Integer.valueOf(iOptInt), Integer.valueOf(iOptInt3), Integer.valueOf(iOptInt2));
        String strOptString2 = jSONObject.optString("wishing");
        this.f136755x = strOptString2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneLuckyMoneyGetConfig", "[onGYNetEnd] [normal config 1]  wishing: %s , maxTotalAmount: %s, perPersonMaxValue: %s\uff0cperGroupMaxValue\uff1a%s , erMinValue:%s", strOptString2, Double.valueOf(x0Var.f136957e), Double.valueOf(x0Var.f136960h), Double.valueOf(x0Var.f136961i), Double.valueOf(x0Var.f136962m));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneLuckyMoneyGetConfig", "[onGYNetEnd] [normal config 2] currency: %s \u3001currencyUint : %s \u3001currencyWording: %s\u3001uniqueId : %s", Integer.valueOf(this.f136747p), this.f136748q, this.f136749r, this.f136750s);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("yearMess");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneLuckyMoneyGetConfig", "[onGYNetEnd] yearMessJson is empty!", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneLuckyMoneyGetConfig", "[onGYNetEnd] [newYear config 2] has yearMessJson, length: " + jSONArrayOptJSONArray.length(), null);
            this.D = new LinkedList();
            for (int i17 = 0; i17 < jSONArrayOptJSONArray.length(); i17++) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i17);
                s4 s4Var = new s4();
                s4Var.f136877a = jSONObjectOptJSONObject2.optInt("yearAmount", 0);
                s4Var.f136878b = jSONObjectOptJSONObject2.optString("yearWish");
                s4Var.f136879c = jSONObjectOptJSONObject2.optString("wishKeyWord");
                s4Var.f136880d = jSONObjectOptJSONObject2.optString("pagName");
                s4Var.f136881e = jSONObjectOptJSONObject2.optString("maskPagName");
                JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray("cloud_words");
                if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                    LinkedList linkedList = new LinkedList();
                    for (int i18 = 0; i18 < jSONArrayOptJSONArray2.length(); i18++) {
                        linkedList.add(jSONArrayOptJSONArray2.optString(i18));
                    }
                    s4Var.f136882f = linkedList;
                }
                this.D.add(s4Var);
            }
        }
        this.E = jSONObject.optString("cdnFileId");
        this.F = jSONObject.optString("cdnAesKey");
        this.G = jSONObject.optBoolean("enable_year_voice", false);
        N();
    }

    public k5(int i16, String str, int i17) {
        this(i16, str, i17, "");
    }

    public k5(int i16, String str, int i17, String str2) {
        int iAa = 0;
        this.f136756y = 0;
        this.f136757z = 0;
        this.A = 0;
        this.B = 0;
        this.C = 0;
        HashMap map = new HashMap();
        map.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, i16 + "");
        map.put("ver", str);
        rg0.j1.i();
        map.put("walletType", String.valueOf(rg0.j1.u().d().l(339975, null)));
        map.put("hasSource", "" + i17);
        if (!x8.K0(str2) && com.tencent.mm.storage.d3.E4(str2)) {
            iAa = ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).aa(str2);
            map.put("chatroomUserCnt", iAa + "");
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneLuckyMoneyGetConfig", "[NetSceneLuckyMoneyGetConfig] request\uff0cscene\uff1a%s chatroomUserCnt\uff1a%s", Integer.valueOf(i16), Integer.valueOf(iAa));
        setRequestData(map);
    }
}
