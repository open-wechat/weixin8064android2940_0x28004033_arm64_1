package com.tencent.mm.plugin.appbrand.jsapi.contact;

import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import com.tencent.mm.plugin.appbrand.jsapi.share.j2;
import com.tencent.mm.plugin.appbrand.l9;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import h21.f5;
import org.json.JSONObject;
import wq4.ye3;
import wq4.ze3;

/* loaded from: classes8.dex */
public class c0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 145;
    public static final String NAME = "enterContact";

    /* renamed from: g, reason: collision with root package name */
    public String f75808g;

    /* renamed from: h, reason: collision with root package name */
    public String f75809h;

    /* renamed from: i, reason: collision with root package name */
    public String f75810i;

    /* renamed from: m, reason: collision with root package name */
    public String f75811m;

    /* renamed from: n, reason: collision with root package name */
    public String f75812n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f75813o;

    /* renamed from: p, reason: collision with root package name */
    public String f75814p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f75815q;

    /* renamed from: r, reason: collision with root package name */
    public final int f75816r = je.a.a(this);

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        if (!(lVar instanceof com.tencent.mm.plugin.appbrand.service.c0)) {
            if (lVar instanceof p5) {
                D((h7) lVar, lVar, jSONObject, i16);
                return;
            } else {
                lVar.a(i16, o("fail:internal error invalid js component"));
                return;
            }
        }
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) lVar;
        h7 h7VarL0 = c0Var.l0();
        if (h7VarL0 != null) {
            D(h7VarL0, c0Var, jSONObject, i16);
        } else {
            m2.j("MicroMsg.JsApiEnterContact", "enterChatting fail, pageView is null", null);
            c0Var.a(i16, o("fail:current page do not exist"));
        }
    }

    public final void C(h7 h7Var, AppBrandSysConfigWC appBrandSysConfigWC, String str, b0 b0Var) {
        JsApiChattingTask jsApiChattingTask = new JsApiChattingTask();
        String str2 = h7Var.T1().a0().f28810x;
        f5 f5Var = new f5();
        f5Var.f258179a = h7Var.getAppId();
        f5Var.f258182d = str2;
        f5Var.f258183e = appBrandSysConfigWC.f258266d;
        f5Var.f258184f = appBrandSysConfigWC.f258268f;
        f5Var.f258186h = appBrandSysConfigWC.f258277r.f71036d;
        f5Var.f258185g = appBrandSysConfigWC.f258277r.pkgVersion;
        f5Var.f258187i = appBrandSysConfigWC.f258277r.f71012md5;
        f5Var.f258188j = 5;
        f5Var.f258189k = h7Var.e1();
        f5Var.f258190l = l9.b(h7Var.getAppId());
        String str3 = "";
        if (!x8.K0(str)) {
            str2 = str;
        } else if (x8.K0(str2)) {
            m2.e("MicroMsg.JsApiEnterContact", "username & subBusinessUsername is null, err", null);
            str2 = "";
        }
        jsApiChattingTask.f75764h = str2;
        String str4 = appBrandSysConfigWC.f258266d;
        if (x8.K0(str)) {
            if (x8.K0(str4)) {
                m2.e("MicroMsg.JsApiEnterContact", "username & subBusinessUsername is null, err", null);
            } else {
                str3 = str4;
            }
        }
        jsApiChattingTask.f75765i = str3;
        jsApiChattingTask.f75762f = this.f75808g;
        jsApiChattingTask.f75766m = new a0(this, jsApiChattingTask, f5Var, h7Var, b0Var);
        jsApiChattingTask.d();
    }

    public void D(h7 h7Var, com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        w wVar = new w(this, lVar, i16);
        if (jSONObject == null) {
            m2.e("MicroMsg.JsApiEnterContact", "enterChatting fail, data is null", null);
            wVar.a(false, "fail:invalid data", null);
            return;
        }
        AppBrandSysConfigWC appBrandSysConfigWCI0 = h7Var.T1().i0();
        if (appBrandSysConfigWCI0 == null) {
            m2.j("MicroMsg.JsApiEnterContact", "enterChatting fail, config is null", null);
            wVar.a(false, "fail:config is null", null);
            return;
        }
        String strOptString = jSONObject.optString("sessionFrom");
        this.f75808g = strOptString;
        if (strOptString.length() > 1024) {
            this.f75808g = this.f75808g.substring(0, 1024);
            m2.j("MicroMsg.JsApiEnterContact", "sessionFrom length is large than 1024!", null);
        }
        this.f75809h = jSONObject.optString("businessId");
        String strOptString2 = jSONObject.optString("sendMessageTitle");
        this.f75810i = strOptString2;
        if (x8.K0(strOptString2)) {
            this.f75810i = h7Var.V0();
        }
        String strOptString3 = jSONObject.optString("sendMessagePath");
        this.f75811m = strOptString3;
        if (x8.K0(strOptString3)) {
            String strF1 = h7Var.f1();
            this.f75811m = strF1;
            if (strF1.length() > 1024) {
                this.f75811m = this.f75811m.substring(0, 1024);
            }
        }
        this.f75812n = jSONObject.optString("sendMessageImg");
        this.f75813o = jSONObject.optBoolean("showMessageCard", false);
        this.f75815q = x8.K0(this.f75812n);
        this.f75814p = j2.e(h7Var, this.f75812n, true);
        if (x8.K0(this.f75809h)) {
            m2.j("MicroMsg.JsApiEnterContact", "businessId is empty, enter to chatting", null);
            C(h7Var, appBrandSysConfigWCI0, "", wVar);
            return;
        }
        m2.j("MicroMsg.JsApiEnterContact", "do GetSubBusinessInfo cgi", null);
        String str = h7Var.T1().a0().f28810x;
        if (x8.K0(str)) {
            m2.e("MicroMsg.JsApiEnterContact", "doCgiAndEnterChatting username is null, err", null);
            wVar.a(false, "fail:config is null", null);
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
        ye3Var.f415129d = str;
        ye3Var.f415130e = this.f75809h;
        ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(oVarA, new y(this, wVar, h7Var, appBrandSysConfigWCI0));
    }
}
