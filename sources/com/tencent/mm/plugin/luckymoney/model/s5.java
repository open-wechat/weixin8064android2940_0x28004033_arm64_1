package com.tencent.mm.plugin.luckymoney.model;

import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.id_verify.util.RealnameGuideHelper;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.net.URLEncoder;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class s5 extends p5 {
    public long A;

    /* renamed from: h */
    public z0 f136883h;

    /* renamed from: i */
    public String f136884i;

    /* renamed from: m */
    public String f136885m;

    /* renamed from: n */
    public String f136886n;

    /* renamed from: o */
    public String f136887o;

    /* renamed from: p */
    public RealnameGuideHelper f136888p;

    /* renamed from: q */
    public int f136889q;

    /* renamed from: r */
    public LuckyMoneyEmojiSwitch f136890r;

    /* renamed from: s */
    public String f136891s;

    /* renamed from: t */
    public int f136892t;

    /* renamed from: u */
    public com.tencent.mm.plugin.wallet_core.utils.n f136893u;

    /* renamed from: v */
    public String f136894v;

    /* renamed from: w */
    public String f136895w;

    /* renamed from: x */
    public f4 f136896x;

    /* renamed from: y */
    public String f136897y;

    /* renamed from: z */
    public boolean f136898z;

    public s5(int i16, int i17, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this(i16, i17, str, str2, str3, str4, str5, str6, str7, "");
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.b5
    public String K() {
        return "/cgi-bin/mmpay-bin/openwxhb";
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
            if (r2 == 0) goto L50
        L39:
            com.tencent.mm.plugin.luckymoney.model.LuckyMoneyEmojiSwitch r0 = r4.f136890r
            if (r0 != 0) goto L44
            com.tencent.mm.plugin.luckymoney.model.LuckyMoneyEmojiSwitch r0 = new com.tencent.mm.plugin.luckymoney.model.LuckyMoneyEmojiSwitch
            r0.<init>()
            r4.f136890r = r0
        L44:
            com.tencent.mm.plugin.luckymoney.model.LuckyMoneyEmojiSwitch r0 = r4.f136890r
            r0.f136489d = r3
            r0.f136490e = r3
            r0.f136491f = r3
            r0.f136492g = r3
            r4.f136889q = r3
        L50:
            com.tencent.mm.plugin.luckymoney.model.LuckyMoneyEmojiSwitch r0 = r4.f136890r
            java.lang.String r0 = r0.toString()
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "MicroMsg.NetSceneOpenLuckyMoney"
            java.lang.String r2 = "localSwitch() luckyMoneyEmojiSwitch:%s "
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.model.s5.N():void");
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1685;
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.b5
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        String strC;
        JSONObject jSONObjectOptJSONObject;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneOpenLuckyMoney", "errCode: %s, errMsg: %s \uff0cjson\uff1a%s", Integer.valueOf(i16), str, jSONObject.toString());
        try {
            this.f136883h = t4.d(jSONObject);
            this.f136896x = t4.g(jSONObject.optJSONObject("new_year_cover_config"));
            LuckyMoneyEmojiSwitch luckyMoneyEmojiSwitchA = LuckyMoneyEmojiSwitch.a(jSONObject);
            this.f136890r = luckyMoneyEmojiSwitchA;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneOpenLuckyMoney", "luckyMoneyEmojiSwitch:%s", luckyMoneyEmojiSwitchA.toString());
            this.f136891s = jSONObject.optString("expression_md5");
            this.f136892t = jSONObject.optInt("expression_type");
            this.f136898z = jSONObject.optBoolean("enable_set_status", false);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneOpenLuckyMoney", "expressionmd5:%s expressiontype:%s enableSetStatus:%s", this.f136891s, Integer.valueOf(this.f136892t), Boolean.valueOf(this.f136898z));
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
            if (jSONObject.has("intercept_win_after")) {
                this.f136894v = jSONObject.optJSONObject("intercept_win_after").toString();
            }
            if (jSONObject.has("left_button_continue")) {
                this.f136895w = jSONObject.optString("left_button_continue");
            }
            if (jSONObject.has("half_page_info")) {
                this.f136897y = jSONObject.optString("half_page_info");
            }
            this.f136887o = jSONObject.optString("SystemMsgContext");
            int iOptInt = jSONObject.optInt("showYearExpression");
            this.f136889q = iOptInt;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneOpenLuckyMoney", "showYearExpression:%s", Integer.valueOf(iOptInt));
            if (i16 == 0 && !x8.K0(this.f136887o) && !x8.K0(this.f136883h.Q) && !nt0.b2.J(this.f136886n)) {
                try {
                    if (nt0.w1.s().equals(this.f136883h.Q)) {
                        strC = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.go1);
                    } else {
                        p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
                        String str2 = this.f136883h.Q;
                        ((o53.a) u0Var).getClass();
                        strC = nt0.x1.c(str2);
                    }
                    String strReplace = this.f136887o.replace("$" + this.f136883h.Q + "$", strC);
                    this.f136887o = strReplace;
                    z4.q(strReplace, this.f136886n);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneOpenLuckyMoney", "insertLocalSysMsgIfNeed error: %s", e16.getMessage());
                }
            }
            N();
        } catch (JSONException e17) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneOpenLuckyMoney", "parse luckyMoneyDetail fail: " + e17.getLocalizedMessage(), null);
        }
    }

    public s5(int i16, int i17, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.f136883h = null;
        this.f136889q = 0;
        this.f136894v = "";
        this.f136895w = "";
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
        map.put("left_button_continue", str8);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneOpenLuckyMoney", "NetSceneOpenLuckyMoney request", null);
        setRequestData(map);
    }

    public s5() {
        this.f136883h = null;
        this.f136889q = 0;
        this.f136894v = "";
        this.f136895w = "";
    }
}
