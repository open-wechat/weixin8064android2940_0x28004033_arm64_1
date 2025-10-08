package com.tencent.mm.plugin.luckymoney.model;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.net.URLEncoder;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class y5 extends p5 {
    public int A;
    public f4 B;

    /* renamed from: J */
    public int f137003J;
    public String M;
    public int N;
    public String P;
    public e6 Q;
    public boolean R;
    public String T;
    public long U;

    /* renamed from: h */
    public int f137004h;

    /* renamed from: i */
    public int f137005i;

    /* renamed from: m */
    public String f137006m;

    /* renamed from: n */
    public String f137007n;

    /* renamed from: o */
    public String f137008o;

    /* renamed from: q */
    public String f137010q;

    /* renamed from: r */
    public long f137011r;

    /* renamed from: s */
    public int f137012s;

    /* renamed from: t */
    public int f137013t;

    /* renamed from: u */
    public String f137014u;

    /* renamed from: v */
    public String f137015v;

    /* renamed from: w */
    public String f137016w;

    /* renamed from: x */
    public int f137017x;

    /* renamed from: y */
    public int f137018y;

    /* renamed from: z */
    public String f137019z;

    /* renamed from: p */
    public boolean f137009p = false;
    public String C = null;
    public String D = null;
    public String E = null;
    public String F = null;
    public String G = null;
    public long H = 0;
    public int I = 0;
    public int K = 0;
    public int L = 0;
    public boolean S = false;

    public y5(int i16, int i17, String str, String str2, int i18, String str3, String str4) {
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
        map.put("group_name", str4);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneReceiveLuckyMoney", "NetSceneReceiveLuckyMoney request", null);
        setRequestData(map);
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.b5
    public String K() {
        return "/cgi-bin/mmpay-bin/receivewxhb";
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
            if (r2 == 0) goto L3d
        L39:
            r4.L = r3
            r4.K = r3
        L3d:
            int r0 = r4.L
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r1 = r4.K
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r1}
            java.lang.String r1 = "MicroMsg.NetSceneReceiveLuckyMoney"
            java.lang.String r2 = "localSwitch() showRecNormalExpression:%s showYearExpression:%s"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.model.y5.N():void");
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1581;
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.b5
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneReceiveLuckyMoney", "errCode: %s, errMsg: %s \uff0cjson\uff1a%s", Integer.valueOf(i16), str, jSONObject.toString());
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
        if (x8.K0(this.f137008o)) {
            this.f137009p = true;
        }
        if (!x8.K0(this.f137019z) && x8.K0(this.f137008o)) {
            p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
            String str2 = this.f137019z;
            ((o53.a) u0Var).getClass();
            this.f137008o = nt0.x1.c(str2);
        }
        t4.h(jSONObject.optJSONObject("operationTail"));
        this.B = t4.g(jSONObject.optJSONObject("new_year_cover_config"));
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
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneReceiveLuckyMoney", "scenePicSwitch:" + this.I, null);
        this.f137003J = jSONObject.optInt("preStrainFlag", 1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneReceiveLuckyMoney", "preStrainFlag:" + this.f137003J, null);
        int iOptInt = jSONObject.optInt("showYearExpression");
        this.K = iOptInt;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneReceiveLuckyMoney", "showYearExpression:%s", Integer.valueOf(iOptInt));
        int iOptInt2 = jSONObject.optInt("showRecNormalExpression");
        this.L = iOptInt2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneReceiveLuckyMoney", "showRecNormalExpression:%s", Integer.valueOf(iOptInt2));
        rg0.j1.i();
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_NEWYEAR_HONGBAO_IMAGE_PRESTRAIN_FLAG_INT_SYNC, Integer.valueOf(this.f137003J));
        this.P = jSONObject.optString("timingIdentifier");
        jSONObject.optString("effectResource");
        this.R = jSONObject.optBoolean("enable_set_status", false);
        this.M = jSONObject.optString("expression_md5");
        this.N = jSONObject.optInt("expression_type");
        this.A = jSONObject.optInt("not_show_avatar", 0);
        this.S = jSONObject.optBoolean("others_can_visit_normal_hb_detail", false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneReceiveLuckyMoney", "[onGYNetEnd] expressionmd5:%s\u3001expressiontype:%s\u3001enableSetStatus:%s\u3001canVisitNormalDetail: %s", this.M, Integer.valueOf(this.N), Boolean.valueOf(this.R), Boolean.valueOf(this.S));
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("showSourceRec");
        if (jSONObjectOptJSONObject2 != null) {
            e6Var = new e6();
            e6Var.f136600a = t4.b(jSONObjectOptJSONObject2);
        }
        this.Q = e6Var;
        N();
    }

    public y5() {
    }
}
