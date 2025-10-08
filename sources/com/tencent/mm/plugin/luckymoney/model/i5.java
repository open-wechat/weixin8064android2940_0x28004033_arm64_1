package com.tencent.mm.plugin.luckymoney.model;

import com.tencent.mm.sdk.platformtools.x8;
import java.net.URLEncoder;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class i5 extends p5 {

    /* renamed from: h */
    public z0 f136698h;

    /* renamed from: i */
    public String f136699i;

    /* renamed from: m */
    public String f136700m;

    /* renamed from: n */
    public int f136701n;

    /* renamed from: o */
    public LuckyMoneyEmojiSwitch f136702o;

    /* renamed from: p */
    public long f136703p;

    /* renamed from: q */
    public String f136704q;

    public i5() {
        this.f136698h = null;
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.b5
    public String K() {
        return "/cgi-bin/mmpay-bin/qrydetailwxhb";
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0039  */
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
            if (r2 == 0) goto L4e
        L39:
            com.tencent.mm.plugin.luckymoney.model.LuckyMoneyEmojiSwitch r0 = r4.f136702o
            if (r0 != 0) goto L44
            com.tencent.mm.plugin.luckymoney.model.LuckyMoneyEmojiSwitch r0 = new com.tencent.mm.plugin.luckymoney.model.LuckyMoneyEmojiSwitch
            r0.<init>()
            r4.f136702o = r0
        L44:
            com.tencent.mm.plugin.luckymoney.model.LuckyMoneyEmojiSwitch r0 = r4.f136702o
            r0.f136489d = r3
            r0.f136490e = r3
            r0.f136491f = r3
            r0.f136492g = r3
        L4e:
            com.tencent.mm.plugin.luckymoney.model.LuckyMoneyEmojiSwitch r0 = r4.f136702o
            java.lang.String r0 = r0.toString()
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "MicroMsg.NetSceneLuckyMoneyDetail"
            java.lang.String r2 = "localSwitch() luckyMoneyEmojiSwitch:%s "
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.model.i5.N():void");
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1585;
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.b5
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneLuckyMoneyDetail", "errCode: %s, errMsg: %s \uff0cjson\uff1a%s", Integer.valueOf(i16), str, jSONObject.toString());
        try {
            this.f136698h = t4.d(jSONObject);
            this.f136699i = jSONObject.optString("processContent");
            LuckyMoneyEmojiSwitch luckyMoneyEmojiSwitchA = LuckyMoneyEmojiSwitch.a(jSONObject);
            this.f136702o = luckyMoneyEmojiSwitchA;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneLuckyMoneyDetail", "luckyMoneyEmojiSwitch:%s", luckyMoneyEmojiSwitchA.toString());
            this.f136700m = jSONObject.optString("expression_md5");
            int iOptInt = jSONObject.optInt("expression_type");
            this.f136701n = iOptInt;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneLuckyMoneyDetail", "expressionmd5:%s expressiontype:%s", this.f136700m, Integer.valueOf(iOptInt));
            N();
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneLuckyMoneyDetail", "parse luckyMoneyDetail fail: " + e16.getLocalizedMessage(), null);
        }
    }

    public i5(String str, int i16, int i17, String str2, String str3) {
        this(str, i16, i17, str2, str3, "", "");
    }

    public i5(String str, int i16, int i17, String str2, long j16, String str3, String str4) {
        this.f136698h = null;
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
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneLuckyMoneyDetail", "sendId: %s, limit: %s\uff0coffet: %s, nativeUrl: %s\uff0cprocessContent: %s", str, Integer.valueOf(i16), Integer.valueOf(i17), str2, str4);
        setRequestData(map);
    }

    public i5(String str, int i16, int i17, String str2, String str3, String str4, String str5) {
        this.f136698h = null;
        HashMap map = new HashMap();
        map.put("sendId", str);
        map.put("limit", i16 + "");
        map.put("offset", i17 + "");
        if (!x8.K0(str2)) {
            map.put("nativeUrl", URLEncoder.encode(str2));
        }
        if (!x8.K0(str5)) {
            map.put("receiveId", str5);
        }
        map.put("ver", str3);
        map.put("processContent", str4);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneLuckyMoneyDetail", "sendId: %s, limit: %s\uff0coffet: %s, nativeUrl: %s\uff0cprocessContent: %s", str, Integer.valueOf(i16), Integer.valueOf(i17), str2, str4);
        setRequestData(map);
    }
}
