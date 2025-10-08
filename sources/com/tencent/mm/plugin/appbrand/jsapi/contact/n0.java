package com.tencent.mm.plugin.appbrand.jsapi.contact;

import com.tencent.mm.plugin.appbrand.jsapi.share.j2;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;
import wq4.ye3;
import wq4.ze3;

/* loaded from: classes8.dex */
public class n0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 550;
    public static final String NAME = "privateEnterContact";

    /* renamed from: g */
    public String f75854g;

    /* renamed from: h */
    public String f75855h;

    /* renamed from: i */
    public String f75856i;

    /* renamed from: m */
    public String f75857m;

    /* renamed from: n */
    public String f75858n;

    /* renamed from: o */
    public String f75859o;

    /* renamed from: p */
    public String f75860p;

    /* renamed from: q */
    public String f75861q;

    /* renamed from: r */
    public String f75862r;

    /* renamed from: s */
    public String f75863s;

    /* renamed from: t */
    public String f75864t;

    /* renamed from: u */
    public String f75865u;

    /* renamed from: v */
    public boolean f75866v;

    /* renamed from: w */
    public String f75867w;

    /* renamed from: x */
    public boolean f75868x;

    /* renamed from: y */
    public final int f75869y = je.a.a(this);

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        if (!(lVar instanceof com.tencent.mm.plugin.appbrand.service.c0)) {
            if (lVar instanceof h7) {
                C((h7) lVar, lVar, jSONObject, i16);
                return;
            } else {
                m2.s("MicroMsg.JsApiPrivateEnterContact", "privateEnterContact not support", null);
                return;
            }
        }
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) lVar;
        h7 h7VarL0 = c0Var.l0();
        if (h7VarL0 != null) {
            C(h7VarL0, c0Var, jSONObject, i16);
        } else {
            m2.j("MicroMsg.JsApiPrivateEnterContact", "privateEnterContact enterChatting fail, pageView is null", null);
            c0Var.a(i16, o("fail:current page do not exist"));
        }
    }

    public void C(h7 h7Var, com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        f0 f0Var = new f0(this, lVar, i16);
        if (jSONObject == null) {
            m2.e("MicroMsg.JsApiPrivateEnterContact", "privateEnterContact enterChatting fail, data is null", null);
            f0Var.a(false, "fail:invalid data", null);
            return;
        }
        if (h7Var.T1().i0() == null) {
            m2.e("MicroMsg.JsApiPrivateEnterContact", "privateEnterContact enterChatting fail, config is null", null);
            f0Var.a(false, "fail:config is null", null);
            return;
        }
        String strOptString = jSONObject.optString("sessionFrom");
        this.f75854g = strOptString;
        if (strOptString.length() > 1024) {
            this.f75854g = this.f75854g.substring(0, 1024);
            m2.j("MicroMsg.JsApiPrivateEnterContact", "privateEnterContact sessionFrom length is large than 1024!", null);
        }
        String strOptString2 = jSONObject.optString("appId");
        this.f75855h = strOptString2;
        if (x8.K0(strOptString2)) {
            f0Var.a(false, "fail:appId is null", null);
            return;
        }
        this.f75856i = jSONObject.optString("userName");
        String strOptString3 = jSONObject.optString("contactUsername");
        this.f75860p = strOptString3;
        if (x8.K0(strOptString3)) {
            strOptString3 = "";
        } else if (!strOptString3.endsWith("@app")) {
            strOptString3 = strOptString3.concat("@app");
        }
        this.f75860p = strOptString3;
        this.f75857m = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        this.f75858n = jSONObject.optString("subTitle");
        this.f75859o = jSONObject.optString("headimgUrl");
        if (!x8.K0(this.f75856i)) {
            JsApiChattingTask jsApiChattingTask = new JsApiChattingTask();
            jsApiChattingTask.f75764h = this.f75856i;
            jsApiChattingTask.f75762f = this.f75854g;
            jsApiChattingTask.f75766m = new h0(this, jsApiChattingTask, h7Var, f0Var);
            jsApiChattingTask.d();
            return;
        }
        if (x8.K0(this.f75860p)) {
            return;
        }
        this.f75862r = jSONObject.optString("businessId");
        this.f75863s = jSONObject.optString("sendMessageTitle");
        this.f75864t = jSONObject.optString("sendMessagePath");
        this.f75865u = jSONObject.optString("sendMessageImg");
        this.f75866v = jSONObject.optBoolean("showMessageCard", false);
        this.f75868x = x8.K0(this.f75865u);
        this.f75867w = j2.e(h7Var, this.f75865u, true);
        if (x8.K0(this.f75860p)) {
            m2.e("MicroMsg.JsApiPrivateEnterContact", "doCgiAndEnterChatting username is null, err", null);
            f0Var.a(false, "fail:config is null", null);
            return;
        }
        com.tencent.mm.modelbase.l lVar2 = new com.tencent.mm.modelbase.l();
        lVar2.f66574a = new ye3();
        lVar2.f66575b = new ze3();
        lVar2.f66576c = "/cgi-bin/mmbiz-bin/wxausrevent/getsubbusinessinfo";
        lVar2.f66577d = 1303;
        lVar2.f66578e = 0;
        lVar2.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar2.a();
        ye3 ye3Var = (ye3) oVarA.f66620a.f66594a;
        ye3Var.f415129d = this.f75860p;
        ye3Var.f415130e = this.f75862r;
        ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(oVarA, new j0(this, f0Var, h7Var));
    }
}
