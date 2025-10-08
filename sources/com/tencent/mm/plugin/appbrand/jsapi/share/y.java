package com.tencent.mm.plugin.appbrand.jsapi.share;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import com.tencent.mm.plugin.appbrand.i6;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.l9;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sendtowework.AppBrandData;
import gl.d4;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.yr5;
import wq4.zr5;

/* loaded from: classes7.dex */
public abstract class y extends com.tencent.mm.plugin.appbrand.jsapi.f {

    /* renamed from: g, reason: collision with root package name */
    public final int f78432g = je.a.a(this);

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) lVar;
        try {
            L(c0Var, i16, F(c0Var, jSONObject));
        } catch (p e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiShareAppMessageBase", e16, "hy: illegal params", new Object[0]);
            String message = e16.getMessage();
            boolean z16 = x8.f182599a;
            if (!(message == null ? "" : message).startsWith("fail")) {
                message = "fail: " + message;
            }
            c0Var.a(i16, r(message, null));
        }
    }

    public abstract q C();

    public void D(Intent intent, q qVar, com.tencent.mm.plugin.appbrand.service.c0 c0Var) {
        String str;
        String str2;
        AppBrandInitConfigWC appBrandInitConfigWCA0;
        if (qVar.f78329k || qVar.f78322d) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShareAppMessageBase", "fillIntentForForwardToWeWorkWhenSelectContactsIfNeed, forbid 1", null);
            intent.putExtra("selectionconversationui_forbid_send_to_wework", true);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShareAppMessageBase", "fillIntentForForwardToWeWorkWhenSelectContactsIfNeed, do fill", null);
        intent.putExtra("from_scene_forward_to_wework", 6);
        intent.putExtra("content_type_forward_to_wework", 5);
        k6 k6VarI0 = c0Var.I0();
        if (k6VarI0 == null || (appBrandInitConfigWCA0 = k6VarI0.a0()) == null) {
            str = null;
            str2 = null;
        } else {
            String str3 = appBrandInitConfigWCA0.f72850f;
            str2 = appBrandInitConfigWCA0.f72849e;
            str = str3;
        }
        String strB = !TextUtils.isEmpty(qVar.C) ? qVar.C : qVar.f78327i;
        if (!TextUtils.isEmpty(strB)) {
            strB = j2.b(strB);
        }
        String str4 = strB;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShareAppMessageBase", "fillIntentForForwardToWeWorkWhenSelectContactsIfNeed, imgPath: %s", str4);
        intent.putExtra("Select_Data_Send_To_WeWork", new AppBrandData(qVar.f78341w, qVar.f78326h, str, str4, str2, qVar.f78324f, Integer.valueOf(qVar.f78323e)));
    }

    public void E(Intent intent, q qVar) {
        intent.putExtra("Select_Conv_Type", 35);
        intent.putExtra("mutil_select_is_ret", !qVar.f78322d);
        intent.putExtra("select_is_ret", true);
        intent.putExtra("scene_from", 3);
        intent.putExtra("appbrand_params", qVar.I);
        intent.putExtra("Retr_Msg_Type", 2);
        qVar.f78335q.d(qVar, intent);
    }

    public q F(com.tencent.mm.plugin.appbrand.service.c0 c0Var, JSONObject jSONObject) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShareAppMessageBase", "invoke share app message directly.", null);
        q qVarC = C();
        if (jSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShareAppMessageBase", "data is null", null);
            throw new p("data is null");
        }
        Activity activityP0 = c0Var.p0();
        qVarC.f78319a = activityP0;
        if (activityP0 == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShareAppMessageBase", "share app message fail, context is null", null);
            throw new p("fail:internal error invalid android context");
        }
        h7 h7Var = (h7) c0Var.m0(h7.class);
        qVarC.f78320b = h7Var;
        if (h7Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShareAppMessageBase", "share app message fail, pageView is null", null);
            throw new p("current page do not exist");
        }
        com.tencent.mm.plugin.appbrand.menu.t0 t0VarU0 = h7Var.U0(3);
        if (t0VarU0 == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShareAppMessageBase", "share app message fail, menuInfo is null.", null);
            throw new p("menu is null");
        }
        String strOptString = jSONObject.optString("type");
        com.tencent.mm.plugin.appbrand.weishi.c.a(c0Var.I0());
        if (vt0.h.f385975a.b(null, c0Var.I0().f70470m)) {
            strOptString = "native_game_card";
        }
        if (x8.K0(strOptString)) {
            strOptString = "normal";
        }
        String strOptString2 = jSONObject.optString("to");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShareAppMessageBase", "hy: share type is %s", strOptString);
        qVarC.f78335q = "video".equalsIgnoreCase(strOptString) ? new w() : "h5".equalsIgnoreCase(strOptString) ? new t() : "weishi".equalsIgnoreCase(strOptString) ? new x() : "native_game_card".equals(strOptString) ? new u() : new v(null);
        qVarC.f78321c = c0Var.I0().i0();
        boolean zD = t0VarU0.f81032d.d("enable_share_with_share_ticket", false);
        qVarC.f78322d = zD;
        if (!zD && (c0Var instanceof com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.x)) {
            qVarC.f78322d = "withShareTicket".equals(jSONObject.optString("mode"));
        }
        qVarC.H = t0VarU0.f81032d.d("is_todo_message", false);
        qVarC.G = t0VarU0.f81032d.f("share_todo_activity_id", "");
        qVarC.f78323e = qVarC.f78322d ? 3 : 2;
        qVarC.f78324f = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        qVarC.f78325g = jSONObject.optString("desc", "");
        qVarC.f78326h = jSONObject.optString(ConstantsKinda.INTENT_LITEAPP_PATH);
        qVarC.f78327i = jSONObject.optString("imageUrl");
        qVarC.f78328j = jSONObject.optString("cacheKey");
        boolean zOptBoolean = jSONObject.optBoolean("disableForward", false);
        qVarC.f78329k = zOptBoolean;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShareAppMessageBase", "disableForward:%b", Boolean.valueOf(zOptBoolean));
        qVarC.f78330l = jSONObject.optString("messageExtraData");
        qVarC.f78331m = jSONObject.optInt("cardSubType", 0);
        qVarC.D = jSONObject.optBoolean("useDefaultSnapshot", true);
        qVarC.f78332n = strOptString2;
        qVarC.f78333o = jSONObject.optString("thumbDataHash");
        qVarC.f78334p = jSONObject.optString("signature");
        qVarC.L = jSONObject.optBoolean("hasRelievedBuyPlugin");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShareAppMessageBase", "thumbDataHash:%s, signature:%s", qVarC.f78333o, qVarC.f78334p);
        qVarC.M = t0VarU0.f81032d.d("share_useForChatTool", false);
        qVarC.N = t0VarU0.f81032d.f("share_participant", "");
        qVarC.O = t0VarU0.f81032d.e("share_choose_type", 1);
        AppBrandInitConfigWC appBrandInitConfigWCA0 = c0Var.I0().a0();
        if (appBrandInitConfigWCA0 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiShareAppMessageBase", "hy: no init config", null);
            throw new p("no init config");
        }
        qVarC.f78336r = t0VarU0.f81032d.g("enable_share_dynamic");
        qVarC.f78337s = t0VarU0.f81032d.g("enable_share_with_updateable_msg");
        qVarC.f78338t = t0VarU0.f81032d.g("enable_share_with_private_msg");
        qVarC.f78339u = t0VarU0.f81032d.f("enable_share_with_updateable_msg_template_id", "");
        qVarC.f78340v = c0Var.getAppId();
        qVarC.f78341w = appBrandInitConfigWCA0.f28810x;
        qVarC.f78342x = qVarC.f78321c.f258277r.f71036d;
        qVarC.f78343y = qVarC.f78321c.f258277r.pkgVersion;
        qVarC.f78344z = c0Var.I0().a0().f28816z;
        qVarC.A = l9.b(c0Var.getAppId());
        qVarC.B = x8.K0(qVarC.f78327i);
        String strE = j2.e(qVarC.f78320b, qVarC.f78327i, qVarC.D);
        qVarC.C = strE;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShareAppMessageBase", "imgPath[%s] imageUrl[%s] default[%s]", strE, qVarC.f78327i, Boolean.valueOf(qVarC.D));
        HashMap map = new HashMap();
        qVarC.I = map;
        map.put("desc", qVarC.f78325g);
        qVarC.I.put("type", Integer.valueOf(qVarC.f78323e));
        qVarC.I.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, qVarC.f78324f);
        qVarC.I.put(ConstantsKinda.INTENT_LITEAPP_APPID, qVarC.f78340v);
        qVarC.I.put("pkg_type", Integer.valueOf(qVarC.f78342x));
        qVarC.I.put("pkg_version", Integer.valueOf(qVarC.f78343y));
        qVarC.I.put("img_url", qVarC.f78327i);
        qVarC.I.put("is_dynamic", Boolean.valueOf(qVarC.f78336r));
        qVarC.I.put("cache_key", qVarC.f78328j);
        qVarC.I.put(ConstantsKinda.INTENT_LITEAPP_PATH, qVarC.f78326h);
        qVarC.I.put("disableForward", Boolean.valueOf(qVarC.f78329k));
        qVarC.I.put("subType", Integer.valueOf(qVarC.f78331m));
        qVarC.I.put("thumbDataHash", qVarC.f78333o);
        qVarC.I.put("signature", qVarC.f78334p);
        qVarC.I.put(d4.COL_USERNAME, qVarC.f78341w);
        if (!x8.K0(qVarC.C)) {
            qVarC.I.put("delay_load_img_path", qVarC.C);
        }
        qVarC.E = jSONObject.optString("openId");
        String strOptString3 = jSONObject.optString("chatroomUsername");
        if (x8.K0(strOptString3)) {
            strOptString3 = t0VarU0.f81032d.f("share_to_user", "");
            nt0.i2 i2Var = t0VarU0.f81032d;
            i2Var.getClass();
            if (!TextUtils.isEmpty("share_to_user")) {
                ((nt0.h2) i2Var.f314265a).remove("share_to_user");
            }
        }
        qVarC.F = strOptString3;
        qVarC.f78335q.a(qVarC, c0Var, jSONObject);
        h7 h7VarL0 = c0Var.l0();
        c81.r1 r1VarF2 = h7VarL0 == null ? null : h7VarL0.f2();
        if (r1VarF2 != null) {
            qVarC.K = r1VarF2.getCurrentUrl();
        } else if (h7VarL0 instanceof com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.n) {
            qVarC.K = jSONObject.optString("webViewUrl");
        }
        boolean zOptBoolean2 = jSONObject.optBoolean("sdk_isFromMenu", false);
        String strK = k();
        if (TextUtils.isEmpty(strK) || strK.equals(h.NAME)) {
            qVarC.f78318J = 0;
        } else if (strK.contains("ToSpecificContact")) {
            qVarC.f78318J = 2;
        } else if (zOptBoolean2) {
            qVarC.f78318J = 0;
        } else {
            qVarC.f78318J = 1;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShareAppMessageBase", "hy: params: %s", qVarC.toString());
        return qVarC;
    }

    public void G(SendAppMessageTask sendAppMessageTask, String str, String str2, boolean z16, com.tencent.mm.plugin.appbrand.service.c0 c0Var, q qVar) {
        sendAppMessageTask.f78163m = str2;
        sendAppMessageTask.f78164n = str;
        sendAppMessageTask.f78158f = qVar.f78340v;
        k6 k6VarI0 = c0Var.I0();
        if (k6VarI0 == null || k6VarI0.a0() == null || !(k6VarI0.a0() instanceof AppBrandInitConfigWC)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiShareAppMessageBase", "hy: can not retrieve init config", null);
            sendAppMessageTask.Z = -1;
        } else {
            sendAppMessageTask.Z = k6VarI0.a0().L;
        }
        sendAppMessageTask.f78159g = qVar.f78341w;
        sendAppMessageTask.f78160h = qVar.f78324f;
        sendAppMessageTask.f78161i = qVar.f78325g;
        sendAppMessageTask.f78165o = qVar.A;
        sendAppMessageTask.f78175t = qVar.f78326h;
        sendAppMessageTask.f78183x = qVar.f78323e;
        sendAppMessageTask.f78173s = qVar.B;
        sendAppMessageTask.f78166p = qVar.f78327i;
        AppBrandSysConfigWC appBrandSysConfigWC = qVar.f78321c;
        sendAppMessageTask.f78169q = appBrandSysConfigWC.f258268f;
        sendAppMessageTask.f78177u = appBrandSysConfigWC.f258277r.f71036d;
        sendAppMessageTask.f78179v = qVar.f78321c.f258277r.f71012md5;
        sendAppMessageTask.f78181w = qVar.f78321c.f258277r.pkgVersion;
        AppBrandSysConfigWC appBrandSysConfigWC2 = qVar.f78321c;
        sendAppMessageTask.f78186y = appBrandSysConfigWC2.f258266d;
        sendAppMessageTask.f78189z = qVar.f78330l;
        sendAppMessageTask.D1 = appBrandSysConfigWC2.f72914s1;
        sendAppMessageTask.E1 = appBrandSysConfigWC2.f72917v1;
        sendAppMessageTask.F1 = qVar.L;
        sendAppMessageTask.G = qVar.f78331m;
        sendAppMessageTask.H = qVar.f78333o;
        sendAppMessageTask.I = qVar.f78334p;
        sendAppMessageTask.F = qVar.f78329k ? 1 : 0;
        if (k6VarI0.i0() instanceof AppBrandSysConfigWC) {
            sendAppMessageTask.K1 = h21.a.f258090g.a(k6VarI0.i0());
        }
        sendAppMessageTask.f78157J = i6.a(qVar.f78340v).f73906b.getAndIncrement();
        sendAppMessageTask.N = qVar.f78320b.e1();
        sendAppMessageTask.P = qVar.f78320b.V0();
        AppBrandStatObject appBrandStatObjectH1 = qVar.f78320b.T1().H1();
        if (appBrandStatObjectH1 != null) {
            int i16 = appBrandStatObjectH1.f82713f;
            if (i16 == 0) {
                i16 = 1000;
            }
            sendAppMessageTask.K = i16;
            String str3 = appBrandStatObjectH1.f82714g;
            if (str3 == null) {
                str3 = "";
            }
            sendAppMessageTask.L = str3;
            String str4 = qVar.f78320b.T1().a0().f28806v;
            if (str4 == null) {
                str4 = "";
            }
            sendAppMessageTask.M = str4;
        }
        sendAppMessageTask.f78171r = j2.b(qVar.C);
        sendAppMessageTask.Q = qVar.f78322d;
        sendAppMessageTask.R = qVar.f78336r;
        sendAppMessageTask.S = qVar.f78337s;
        sendAppMessageTask.T = qVar.f78338t;
        sendAppMessageTask.V = qVar.f78339u;
        sendAppMessageTask.W = qVar.f78328j;
        sendAppMessageTask.Y = qVar.f78344z;
        sendAppMessageTask.X = qVar.K;
        qVar.f78335q.b(qVar, sendAppMessageTask, c0Var);
        sendAppMessageTask.H1 = qVar.H;
        sendAppMessageTask.G1 = qVar.G;
        sendAppMessageTask.I1 = z16;
        sendAppMessageTask.J1 = qVar.f78318J;
        boolean z17 = qVar.M;
        sendAppMessageTask.L1 = z17;
        sendAppMessageTask.N1 = qVar.N;
        sendAppMessageTask.O1 = qVar.O;
        sendAppMessageTask.M1 = z17 ? ((v41.g) ((g21.c) k6VarI0.i1(g21.c.class))).c() : "";
    }

    public Map H(q qVar, SendAppMessageTask sendAppMessageTask, String str) throws JSONException {
        if (!qVar.f78322d) {
            return null;
        }
        HashMap map = new HashMap();
        JSONArray jSONArray = new JSONArray();
        try {
            if (!x8.L0(sendAppMessageTask.B1)) {
                Iterator it = sendAppMessageTask.B1.iterator();
                while (it.hasNext()) {
                    ShareInfo shareInfo = (ShareInfo) it.next();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("shareKey", shareInfo.f78197d);
                    jSONObject.put("shareName", shareInfo.f78198e);
                    jSONArray.put(jSONObject);
                }
            }
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiShareAppMessageBase", Log.getStackTraceString(e16), null);
        }
        map.put("shareInfos", jSONArray);
        return map;
    }

    public void I(q qVar) {
    }

    public void J(q qVar, int i16) {
    }

    public void K(boolean z16, q qVar, String str) {
    }

    public void L(com.tencent.mm.plugin.appbrand.service.c0 c0Var, int i16, q qVar) {
        Intent intent = new Intent();
        E(intent, qVar);
        if (!TextUtils.isEmpty(qVar.f78332n) && qVar.f78332n.equals("qyweixin")) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiShareAppMessageBase", "shareAppMessage, share to wework, why?", null);
            return;
        }
        if (x8.K0(qVar.E) && x8.K0(qVar.F)) {
            D(intent, qVar, c0Var);
            M(c0Var, i16, qVar, intent, false);
            return;
        }
        if (!x8.K0(qVar.F)) {
            intent.putExtra("Select_Conv_User", qVar.F);
            intent.putExtra("KSendWording", qVar.f78319a.getResources().getString(R.string.a4x));
            M(c0Var, i16, qVar, intent, true);
            return;
        }
        yr5 yr5Var = new yr5();
        yr5Var.f415442d = qVar.f78340v;
        yr5Var.f415443e = qVar.E;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 1961;
        lVar.f66576c = "/cgi-bin/mmbiz-bin/wxabusiness/share_transid";
        lVar.f66574a = yr5Var;
        lVar.f66575b = new zr5();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(oVarA, new i(this, intent, qVar, c0Var, i16));
    }

    public final void M(com.tencent.mm.plugin.appbrand.service.c0 c0Var, int i16, q qVar, Intent intent, boolean z16) {
        h7 h7VarG2;
        jd.g gVar;
        j jVar = new j(this, c0Var, i16, qVar);
        ((ds2.b0) bv4.n0.c(ds2.b0.class)).getClass();
        boolean z17 = qVar.f78335q instanceof v;
        k6 k6VarI0 = c0Var.I0();
        if (z17 && k6VarI0 != null && k6VarI0.L1() && (h7VarG2 = k6VarI0.g2()) != null && (gVar = (jd.g) h7VarG2.P0(jd.g.class)) != null) {
            ((jd.o) gVar).S(false, true, null);
        }
        c0Var.k(new m(this, qVar, jVar, z17, k6VarI0, z16, intent), qVar.f78335q.e(qVar) ? 200L : 0L);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public boolean z() {
        return true;
    }
}
