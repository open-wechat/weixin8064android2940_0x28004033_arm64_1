package com.tencent.mm.plugin.appbrand.jsapi.biz;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.ipcinvoker.type.IPCInteger;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.vfs.r6;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.nio.charset.Charset;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class f0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 1259;
    private static final String NAME = "handleBrandPersonalCenterAction";

    /* renamed from: g, reason: collision with root package name */
    public AppBrandRuntime f75477g;

    /* renamed from: h, reason: collision with root package name */
    public final r11.f f75478h = new e0(this);

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        String str;
        String str2;
        r11.h hVar;
        boolean z16;
        String str3;
        String str4;
        CharSequence charSequence;
        String str5;
        boolean zD;
        if (jSONObject == null || lVar == null) {
            return;
        }
        int iOptInt = jSONObject.optInt("actionType", -1);
        int iOptInt2 = jSONObject.optInt("sessionId", -1);
        int iOptInt3 = jSONObject.optInt("c2bRedDotCount", -1);
        switch (iOptInt) {
            case 1:
                m2.j("MicroMsg.JsApiHandleBrandPersonalCenterAction", "jump 2 my biz", null);
                Intent intent = new Intent();
                intent.addFlags(67108864);
                intent.putExtra("biz_time_line_line_session_id", iOptInt2);
                oq4.l.u(lVar.getF139119d(), ".ui.conversation.NewBizConversationUI", intent, null);
                break;
            case 2:
                m2.j("MicroMsg.JsApiHandleBrandPersonalCenterAction", "jump 2 RecentRead", null);
                Intent intent2 = new Intent();
                intent2.addFlags(67108864);
                intent2.putExtra("biz_time_line_line_session_id", iOptInt2);
                oq4.l.j(lVar.getF139119d(), "brandservice", ".ui.personalcenter.recentread.BizPCRecentReadUI", intent2, null);
                break;
            case 3:
                m2.j("MicroMsg.JsApiHandleBrandPersonalCenterAction", "jump 2 Notification", null);
                Intent intent3 = new Intent();
                intent3.putExtra("biz_time_line_line_enter_scene", 2);
                intent3.putExtra("biz_time_line_line_session_id", iOptInt2);
                oq4.l.j(lVar.getF139119d(), "brandservice", ".ui.timeline.BizTimeLineNewMsgUI", intent3, null);
                break;
            case 4:
                m2.j("MicroMsg.JsApiHandleBrandPersonalCenterAction", "jump 2 Setting", null);
                oq4.l.j(lVar.getF139119d(), "brandservice", ".ui.timeline.BizTimeLineSettingUI", new Intent(), null);
                break;
            case 5:
                com.tencent.mm.ipcinvoker.d0.d(a3.f181961b, new IPCInteger(iOptInt3), l.class, new v(lVar, i16, this));
                break;
            case 6:
                com.tencent.mm.ipcinvoker.d0.d(a3.f181961b, new IPCVoid(), m.class, new w(lVar, i16, this));
                break;
            case 7:
                com.tencent.mm.ipcinvoker.d0.d(a3.f181961b, new IPCVoid(), s.class, new x(lVar, i16, this));
                break;
            case 8:
                String strOptString = jSONObject.optString("userName", "");
                m2.j("MicroMsg.JsApiHandleBrandPersonalCenterAction", "handleBrandPersonalCenterAction begin launch profile with name " + strOptString, null);
                kotlin.jvm.internal.o.d(strOptString);
                if (!(strOptString.length() == 0)) {
                    com.tencent.mm.plugin.appbrand.y yVar = (com.tencent.mm.plugin.appbrand.y) lVar;
                    AppBrandRuntime runtime = yVar.getRuntime();
                    this.f75477g = runtime;
                    if (runtime != null && (hVar = runtime.M) != null) {
                        hVar.a(this.f75478h);
                    }
                    Intent intent4 = new Intent();
                    intent4.putExtra("Contact_User", strOptString);
                    intent4.putExtra("Kdel_from", 0);
                    intent4.putExtra("preUsername", strOptString);
                    intent4.putExtra("preChatName", strOptString);
                    intent4.putExtra("Contact_IsBizAuthor", true);
                    intent4.putExtra("force_get_contact", true);
                    intent4.putExtra("key_use_new_contact_profile", true);
                    intent4.addFlags(268435456);
                    intent4.addFlags(67108864);
                    oq4.l.n(yVar.getF139119d(), Scopes.PROFILE, ".ui.ContactInfoUI", intent4, 213);
                    str = TextUtils.isEmpty(null) ? "ok" : null;
                    str2 = str != null ? str : "";
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("errno", 0);
                    } catch (Exception e16) {
                        m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
                    }
                    yVar.a(i16, u(str2, jSONObject2));
                    break;
                }
                break;
            case 9:
                m2.j("MicroMsg.JsApiHandleBrandPersonalCenterAction", "handleBrandPersonalCenterAction begin set msg list", null);
                com.tencent.mm.ipcinvoker.d0.d(a3.f181961b, new IPCString(jSONObject.optString("appMsgIds", "")), q.class, new y(lVar, i16, this));
                break;
            case 10:
                m2.j("MicroMsg.JsApiHandleBrandPersonalCenterAction", "handleBrandPersonalCenterAction begin get msg list", null);
                com.tencent.mm.ipcinvoker.d0.d(a3.f181961b, new IPCVoid(), o.class, new z(lVar, i16, this));
                break;
            case 11:
                String strOptString2 = jSONObject.optString("userName", "");
                m2.j("MicroMsg.JsApiHandleBrandPersonalCenterAction", "handleBrandPersonalCenterAction share biz " + strOptString2, null);
                kotlin.jvm.internal.o.d(strOptString2);
                if (!(strOptString2.length() == 0)) {
                    Context f139119d = lVar.getF139119d();
                    kotlin.jvm.internal.o.f(f139119d, "getContext(...)");
                    Activity activity = f139119d instanceof Activity ? (Activity) f139119d : null;
                    if (activity == null) {
                        z16 = false;
                    } else {
                        Intent intent5 = new Intent();
                        intent5.putExtra("Select_Talker_Name", strOptString2);
                        intent5.putExtra("Select_block_List", strOptString2);
                        intent5.putExtra("Select_Send_Card", true);
                        intent5.putExtra("Select_Conv_Type", 3);
                        intent5.putExtra("mutil_select_is_ret", true);
                        intent5.setClassName(activity, "com.tencent.mm.ui.transmit.SelectConversationUI");
                        ue.h.a(activity).j(intent5, u.f75502a);
                        z16 = true;
                    }
                    if (!z16) {
                        String str7 = TextUtils.isEmpty(null) ? "fail:cgi failed for response null" : null;
                        str2 = str7 != null ? str7 : "";
                        String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                        JSONObject jSONObject3 = new JSONObject();
                        try {
                            jSONObject3.put("errno", 109);
                        } catch (Exception e17) {
                            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
                        }
                        lVar.a(i16, u(str2, jSONObject3));
                        break;
                    } else {
                        str = TextUtils.isEmpty(null) ? "ok" : null;
                        str2 = str != null ? str : "";
                        String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                        JSONObject jSONObject4 = new JSONObject();
                        try {
                            jSONObject4.put("errno", 0);
                        } catch (Exception e18) {
                            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
                        }
                        lVar.a(i16, u(str2, jSONObject4));
                        break;
                    }
                }
                break;
            case 12:
                String strOptString3 = jSONObject.optString("userName", "");
                m2.j("MicroMsg.JsApiHandleBrandPersonalCenterAction", "handleBrandPersonalCenterAction update biz profile " + strOptString3, null);
                kotlin.jvm.internal.o.d(strOptString3);
                if (!(strOptString3.length() == 0)) {
                    com.tencent.mm.ipcinvoker.d0.d(a3.f181961b, new IPCBoolean(true), r.class, new a0(lVar, i16, this));
                    break;
                }
                break;
            case 13:
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("params");
                int iOptInt4 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("type", 0) : 0;
                String strOptString4 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("draftData", "") : null;
                if (strOptString4 == null) {
                    strOptString4 = "";
                }
                if (iOptInt4 != 0) {
                    if (!(strOptString4.length() == 0)) {
                        String strOptString5 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "") : null;
                        if (strOptString5 == null) {
                            strOptString5 = "";
                        }
                        gk1.r rVar = (gk1.r) ((rl.m) bv4.n0.c(rl.m.class));
                        rVar.getClass();
                        m2.j("BizPersonalDraftFeatureService", "write draft draftType: " + iOptInt4 + ", scene: " + strOptString5, null);
                        if (rVar.aa(strOptString5)) {
                            Charset charsetForName = Charset.forName("utf8");
                            kotlin.jvm.internal.o.f(charsetForName, "forName(...)");
                            byte[] bytes = strOptString4.getBytes(charsetForName);
                            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                            if (bytes.length > 5242880) {
                                m2.s("BizPersonalDraftFeatureService", "write draft data too large, size=" + bytes.length, null);
                                zD = false;
                            } else {
                                zD = rVar.fa().D(iOptInt4 == 1 ? "article_draft_key" : "picture_draft_key", bytes);
                                m2.j("BizPersonalDraftFeatureService", "writeDraft MMKV ret: " + zD, null);
                            }
                        } else {
                            String strGa = rVar.ga(iOptInt4, strOptString5);
                            ((rd5.t0) rd5.t0.f344539d).h(new gk1.q(new r6(strGa), strGa, strOptString4), "BizPersonalDraftFile");
                            zD = true;
                        }
                        m2.j("MicroMsg.JsApiHandleBrandPersonalCenterAction", "write draft ret: " + zD, null);
                        if (!zD) {
                            str5 = TextUtils.isEmpty(null) ? "fail:jsapi returns empty data" : null;
                            str2 = str5 != null ? str5 : "";
                            String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                            JSONObject jSONObject5 = new JSONObject();
                            try {
                                jSONObject5.put("errno", 107);
                            } catch (Exception e19) {
                                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e19);
                            }
                            lVar.a(i16, u(str2, jSONObject5));
                            break;
                        } else {
                            str = TextUtils.isEmpty(null) ? "ok" : null;
                            str2 = str != null ? str : "";
                            String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                            JSONObject jSONObject6 = new JSONObject();
                            try {
                                jSONObject6.put("errno", 0);
                            } catch (Exception e26) {
                                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e26);
                            }
                            lVar.a(i16, u(str2, jSONObject6));
                            break;
                        }
                    } else {
                        charSequence = null;
                        str3 = "MicroMsg.AppBrandJsApi";
                        str4 = "makeReturnJson with JSONObject, put errno, e=%s";
                    }
                } else {
                    str3 = "MicroMsg.AppBrandJsApi";
                    str4 = "makeReturnJson with JSONObject, put errno, e=%s";
                    charSequence = null;
                }
                str5 = TextUtils.isEmpty(charSequence) ? "fail:jsapi returns empty data" : null;
                str2 = str5 != null ? str5 : "";
                String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                JSONObject jSONObject7 = new JSONObject();
                try {
                    jSONObject7.put("errno", 107);
                } catch (Exception e27) {
                    m2.e(str3, str4, e27);
                }
                lVar.a(i16, u(str2, jSONObject7));
                break;
            case 14:
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("params");
                int iOptInt5 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optInt("type", 0) : 0;
                if (iOptInt5 != 0) {
                    String strOptString6 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "") : null;
                    if (strOptString6 == null) {
                        strOptString6 = "";
                    }
                    ((gk1.r) ((rl.m) bv4.n0.c(rl.m.class))).ma(iOptInt5, strOptString6, new b0(iOptInt5, strOptString6, lVar, i16, this));
                    break;
                } else {
                    str5 = TextUtils.isEmpty(null) ? "fail:jsapi returns empty data" : null;
                    str2 = str5 != null ? str5 : "";
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    JSONObject jSONObject8 = new JSONObject();
                    try {
                        jSONObject8.put("errno", 107);
                    } catch (Exception e28) {
                        m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e28);
                    }
                    lVar.a(i16, u(str2, jSONObject8));
                    break;
                }
            case 15:
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("params");
                int iOptInt6 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optInt("type", 0) : 0;
                if (iOptInt6 != 0) {
                    String strOptString7 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optString(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "") : null;
                    if (strOptString7 == null) {
                        strOptString7 = "";
                    }
                    m2.j("MicroMsg.JsApiHandleBrandPersonalCenterAction", "clear draft draftType: " + iOptInt6 + ", scene: " + strOptString7, null);
                    gk1.r rVar2 = (gk1.r) ((rl.m) bv4.n0.c(rl.m.class));
                    rVar2.getClass();
                    m2.j("BizPersonalDraftFeatureService", "clear draft draftType: " + iOptInt6 + ", scene: " + strOptString7, null);
                    if (!rVar2.aa(strOptString7)) {
                        ((rd5.t0) rd5.t0.f344539d).h(new gk1.o(iOptInt6, rVar2, strOptString7), "BizPersonalDraftFile");
                    } else if (iOptInt6 == 1) {
                        rVar2.fa().remove("article_draft_key");
                    } else if (iOptInt6 == 2) {
                        rVar2.fa().remove("picture_draft_key");
                    } else if (iOptInt6 == 3) {
                        rVar2.fa().remove("article_draft_key");
                        rVar2.fa().remove("picture_draft_key");
                    }
                    str = TextUtils.isEmpty(null) ? "ok" : null;
                    str2 = str != null ? str : "";
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    JSONObject jSONObject9 = new JSONObject();
                    try {
                        jSONObject9.put("errno", 0);
                    } catch (Exception e29) {
                        m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e29);
                    }
                    lVar.a(i16, u(str2, jSONObject9));
                    break;
                }
                break;
            case 16:
                Context f139119d2 = lVar.getF139119d();
                if (f139119d2 == null) {
                    f139119d2 = a3.f181960a;
                }
                oq4.l.h(f139119d2, "brandservice", ".conversation.ui.BizFansBlackListUI");
                break;
            case 18:
                com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new IPCBoolean(jSONObject.optBoolean("needCheckBiz")), rl.l.class, new c0(lVar, i16, this));
                break;
        }
    }
}
