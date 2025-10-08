package qo4;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.google.android.gms.common.Scopes;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.R;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.pluginsdk.ui.tools.d5;
import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.f5;
import q90.f4;
import r90.d4;
import rv2.x3;
import sb0.e3;
import wq4.mh5;
import wq4.vr5;

/* loaded from: classes9.dex */
public final class p {
    public p(kotlin.jvm.internal.i iVar) {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final boolean a(String str, String str2, String str3, String str4, String str5) throws JSONException, UnsupportedEncodingException {
        boolean z16;
        int iOptInt;
        com.tencent.mm.plugin.websearch.d1 d1Var;
        String str6;
        JSONObject jSONObject;
        if (str == null) {
            return false;
        }
        boolean zAa = ((cs.s0) ((ds.r0) bv4.n0.c(ds.r0.class))).aa(str2, str5);
        JSONObject jSONObject2 = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BusinessViewHandler", "handle businessType=" + str + ", isSameAccount = " + zAa, null);
        String strEncode = "";
        switch (str.hashCode()) {
            case -1919727738:
                z16 = false;
                if (str.equals("nativeEmergencyContact")) {
                    ((cs.s0) ((ds.r0) bv4.n0.c(ds.r0.class))).da(str, "testExtMsg", str2, -3, "testErrMsg");
                    return true;
                }
                return z16;
            case -1487902783:
                z16 = false;
                if (str.equals("nativeShareToGameLive")) {
                    ((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).hc(str, str2, str4, zAa);
                    return true;
                }
                return z16;
            case -1058430688:
                if (str.equals("nativeWxSearch")) {
                    com.tencent.mm.plugin.websearch.d1 d1Var2 = (com.tencent.mm.plugin.websearch.d1) ((mh4.w0) bv4.n0.c(mh4.w0.class));
                    d1Var2.getClass();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.StartWebSearchService", "startWebSearchByOpenSDK, appId = " + str2 + ", bType = " + str + ", query = " + str3 + ", extInfo = " + str4, null);
                    try {
                        if (!x8.K0(str4)) {
                            jSONObject2 = new JSONObject(str4);
                        }
                    } catch (JSONException e16) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebSearch.StartWebSearchService", e16, "extInfo json parse failed", new Object[0]);
                    }
                    String strOptString = jSONObject2.optString("bypassInfo", "");
                    String strOptString2 = jSONObject2.optString("actionType", "");
                    int iOptInt2 = 3173;
                    try {
                    } catch (JSONException e17) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebSearch.StartWebSearchService", e17, "bypassInfo json parse failed", new Object[0]);
                    }
                    if (x8.K0(strOptString)) {
                        iOptInt = 33554440;
                    } else {
                        JSONObject jSONObject3 = new JSONObject(new String(Base64.decode(strOptString, 0)));
                        iOptInt2 = jSONObject3.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE);
                        iOptInt = jSONObject3.optInt("business_type");
                    }
                    int i16 = iOptInt2;
                    int i17 = iOptInt;
                    ((e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).getClass();
                    String strF = mh4.l2.f(i16);
                    JSONArray jSONArray = new JSONArray();
                    try {
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("key", "openSdkBypassInfo");
                        jSONObject4.put("textValue", strOptString);
                        jSONArray.put(jSONObject4);
                        d1Var = d1Var2;
                        str6 = strF;
                    } catch (Exception e18) {
                        d1Var = d1Var2;
                        str6 = strF;
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebSearch.StartWebSearchService", e18, "openSdkBypassInfo json parse failed", new Object[0]);
                    }
                    JSONObject jSONObject5 = new JSONObject();
                    try {
                        jSONObject5.put("openSdkAppId", str2);
                        jSONObject5.put("openSdkExtInfo", str4);
                        jSONObject5.put("openSdkBypassInfo", strOptString);
                        jSONObject5.put("crossExtReqParams", jSONArray);
                        String string = jSONObject5.toString();
                        boolean z17 = x8.f182599a;
                        if (string == null) {
                            string = "";
                        }
                        jSONObject5.put("parentSearchID", String.format("%s:%s::%s:%s", strOptString2, "", "", eo.r0.b(string, rv.f32703b)));
                    } catch (Exception e19) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebSearch.StartWebSearchService", e19, "extParams package failed", new Object[0]);
                    }
                    mh4.d2 d2Var = new mh4.d2();
                    d2Var.f305075a = a3.f181960a;
                    d2Var.f305076b = i16;
                    d2Var.f305077c = i17;
                    d2Var.f305078d = str3;
                    d2Var.f305079e = str6;
                    d2Var.f305098x = jSONObject5.toString();
                    d2Var.f305097w = true;
                    d2Var.f305082h = true;
                    d2Var.f305080f = false;
                    d1Var.Ba(d2Var);
                    return true;
                }
                z16 = false;
                return z16;
            case 227411459:
                if (str.equals("nativeShareToGameHaoWan")) {
                    ((x3) ((vt2.v1) bv4.n0.c(vt2.v1.class))).getClass();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameVideoEditorLauncher", "businessType:%s; appid:%s; extInfo:%s", str, str2, str4);
                    try {
                        JSONObject jSONObject6 = new JSONObject(str4);
                        String strOptString3 = jSONObject6.optString("videoPath");
                        String strOptString4 = jSONObject6.optString("videoUrl");
                        String strOptString5 = jSONObject6.optString("thumbUrl");
                        boolean z18 = jSONObject6.optInt("needEdit", 0) == 1;
                        try {
                            strEncode = URLEncoder.encode(jSONObject6.optString("gameInfo"), rv.f32703b);
                        } catch (UnsupportedEncodingException e26) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameVideoEditorLauncher", "err:%s", e26.getMessage());
                        }
                        x3.aa(null, 3, str, str2, strOptString3, strOptString4, strOptString5, z18, strEncode, 0, null, 12);
                        return true;
                    } catch (Exception unused) {
                        ((cs.s0) ((ds.r0) bv4.n0.c(ds.r0.class))).da(str, "json is invalid", str2, -3, "json is invalid");
                        return true;
                    }
                }
                z16 = false;
                return z16;
            case 554520581:
                if (str.equals("nativeShareToHaokan")) {
                    ((o94.z) ((h94.a0) bv4.n0.c(h94.a0.class))).getClass();
                    wu0.g gVar = o94.u.f317452a;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryUILogic", "startTopStoryUploadUI, appid:%s", str2);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryUILogic", "startTopStoryUploadUI, extInfo:%s", str4);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryUILogic", "startTopStoryUploadUI, businessType:%s", str);
                    ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
                    if (com.tencent.mm.pluginsdk.model.app.w.g(str2) == null) {
                        ((cs.s0) ((ds.r0) bv4.n0.c(ds.r0.class))).da(str, "", str2, -1, "appinfo error: not found.");
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryUILogic", "startTopStoryUploadUI appinfo error", null);
                        return true;
                    }
                    try {
                        JSONObject jSONObject7 = new JSONObject(str4);
                        JSONObject jSONObject8 = jSONObject7.getJSONObject(oa.b.SOURCE);
                        int iOptInt3 = jSONObject8.optInt("type");
                        String string2 = jSONObject8.getString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                        String strOptString6 = jSONObject8.optString("description", "");
                        String string3 = jSONObject8.getString("thumbUrl");
                        String string4 = jSONObject7.getString("appVersion");
                        String strOptString7 = jSONObject8.optString("mediaName", "");
                        String strOptString8 = jSONObject8.optString("mediaHeadUrl", "");
                        Intent intent = new Intent();
                        intent.putExtra("KEY_TYPE", iOptInt3);
                        intent.putExtra("KEY_BIZTYPE", str);
                        intent.putExtra("KEY_APPID", str2);
                        intent.putExtra("KEY_EXTINFO", str4);
                        intent.putExtra("KEY_TITLE", string2);
                        intent.putExtra("KEY_DESC", strOptString6);
                        intent.putExtra("KEY_THUMBURL", string3);
                        intent.putExtra("KEY_APPVERSION", string4);
                        intent.putExtra("KEY_MEDIANAME", strOptString7);
                        intent.putExtra("KEY_MEDIAHEADURL", strOptString8);
                        intent.addFlags(268435456).addFlags(32768);
                        com.tencent.mm.plugin.websearch.o1.h(((wa0.f0) ((h94.z) bv4.n0.c(h94.z.class))).aa(), ".ui.home.TopStoryUploadUI", intent);
                        return true;
                    } catch (JSONException e27) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.TopStory.TopStoryUILogic", e27, "startTopStoryUploadUI", new Object[0]);
                        ((cs.s0) ((ds.r0) bv4.n0.c(ds.r0.class))).da(str, "", str2, -1, "extInfo error: parse failed.");
                        return true;
                    }
                }
                z16 = false;
                return z16;
            case 616687678:
                if (str.equals("nativeGameCenterBusiness")) {
                    com.tencent.mm.plugin.game.p0 p0Var = (com.tencent.mm.plugin.game.p0) ((vt2.l1) bv4.n0.c(vt2.l1.class));
                    p0Var.getClass();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameExternalService", "businessType:%s; appid:%s; extInfo:%s", str, str2, str4);
                    try {
                        JSONObject jSONObject9 = new JSONObject(str4);
                        String strOptString9 = jSONObject9.optString("gameMethodName");
                        if (TextUtils.equals(strOptString9, "openGameCenter")) {
                            String strOptString10 = jSONObject9.optString("gameParams");
                            if (x8.K0(strOptString10)) {
                                p0Var.Ca(Scopes.PROFILE, null, "1", str2, str);
                                return true;
                            }
                            try {
                                JSONObject jSONObject10 = new JSONObject(strOptString10);
                                String strOptString11 = jSONObject10.optString("fromGameParam");
                                String strOptString12 = jSONObject10.optString("profileTabType", "1");
                                String strOptString13 = jSONObject10.optString("tabKey");
                                if (x8.K0(strOptString13)) {
                                    p0Var.Ca(Scopes.PROFILE, strOptString11, strOptString12, str2, str);
                                    return true;
                                }
                                p0Var.Ca(strOptString13, strOptString11, strOptString12, str2, str);
                                return true;
                            } catch (JSONException unused2) {
                                ((cs.s0) ((ds.r0) bv4.n0.c(ds.r0.class))).da(str, "json is invalid gameParams is not json", str2, -3, "json is invalid  gameParams is not jso");
                                return true;
                            }
                        }
                        if (!TextUtils.equals(strOptString9, "openGameLifeProfile")) {
                            ((cs.s0) ((ds.r0) bv4.n0.c(ds.r0.class))).da(str, "json is invalid unSupport gameMethodName", str2, -3, "json is invalid  unSupport gameMethodName");
                            return true;
                        }
                        StringBuilder sb6 = new StringBuilder("https://game.weixin.qq.com/cgi-bin/h5/static/gamelife/homepage.html?from_appid=");
                        sb6.append(str2);
                        String strOptString14 = jSONObject9.optString("gameParams");
                        if (!x8.K0(strOptString14)) {
                            try {
                                jSONObject = new JSONObject(strOptString14);
                            } catch (JSONException e28) {
                                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameExternalService", e28.getMessage(), null);
                                jSONObject = null;
                            }
                            if (jSONObject != null) {
                                if (jSONObject.optBoolean("withPkgid", false)) {
                                    sb6.append("&wechat_pkgid=gamelife_homepage");
                                }
                                String strOptString15 = jSONObject.optString("fromGameParam");
                                if (!x8.K0(strOptString15)) {
                                    try {
                                        String strEncode2 = URLEncoder.encode(strOptString15, rv.f32703b);
                                        sb6.append("&fromGameParam=");
                                        sb6.append(strEncode2);
                                    } catch (UnsupportedEncodingException e29) {
                                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameExternalService", e29.getMessage(), null);
                                    }
                                }
                                String strOptString16 = jSONObject.optString("profileTabType");
                                String str7 = x8.K0(strOptString16) ? "1" : strOptString16;
                                sb6.append("&tab_type=");
                                sb6.append(str7);
                            }
                            sb6.append("&game_tab_key=");
                            sb6.append(str2);
                            sb6.append("&jump_from=game");
                        }
                        String string5 = sb6.toString();
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameExternalService", "before GameJumpUtil.jumpWebView url :%s", string5);
                        Context context = a3.f181960a;
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("key_open_by_sdk", true);
                        bundle.putString("key_back_appid", str2);
                        bundle.putString("key_open_business_type", str);
                        Intent intent2 = new Intent();
                        intent2.putExtra("key_bundle_ext_data", bundle);
                        intent2.putExtra("rawUrl", string5);
                        intent2.putExtra("showShare", false);
                        intent2.putExtra("show_bottom", false);
                        intent2.putExtra("needRedirect", false);
                        intent2.putExtra("neverGetA8Key", false);
                        intent2.putExtra("hardcode_jspermission", JsapiPermissionWrapper.f181713h);
                        intent2.putExtra("hardcode_general_ctrl", GeneralControlWrapper.f181710e);
                        if (!x8.K0(null)) {
                            intent2.putExtra("KGamePreloadData", (String) null);
                        }
                        oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent2, null);
                        return true;
                    } catch (JSONException unused3) {
                        ((cs.s0) ((ds.r0) bv4.n0.c(ds.r0.class))).da(str, "json is invalid", str2, -3, "json is invalid");
                        return true;
                    }
                }
                z16 = false;
                return z16;
            case 1526568343:
                if (str.equals("nativeUpdateRoomToOpenImChatroom")) {
                    ((cs.s0) ((ds.r0) bv4.n0.c(ds.r0.class))).getClass();
                    if (zAa) {
                        try {
                            String string6 = new JSONObject(str4).getString("ticket");
                            Intent intent3 = new Intent();
                            intent3.setClassName(a3.f181960a, "com.tencent.mm.chatroom.ui.ManagerRoomByWeworkUI");
                            intent3.addFlags(268435456);
                            intent3.putExtra("upgrade_openim_room_from_scene", 3);
                            boolean z19 = x8.f182599a;
                            intent3.putExtra("ticket", string6 == null ? "" : string6);
                            Context context2 = a3.f181960a;
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(intent3);
                            Collections.reverse(arrayList);
                            ie0.a.d(context2, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/tools/OpenBusinessViewUtil", "launchUpdateRoomToOpenImChatroom", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                            context2.startActivity((Intent) arrayList.get(0));
                            ie0.a.f(context2, "com/tencent/mm/pluginsdk/ui/tools/OpenBusinessViewUtil", "launchUpdateRoomToOpenImChatroom", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                            Object[] objArr = new Object[1];
                            if (string6 != null) {
                                strEncode = string6;
                            }
                            objArr[0] = strEncode;
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenBusinessViewUtil", "launchUpdateRoomToOpenImChatroom ticket:%s", objArr);
                        } catch (JSONException e36) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenBusinessViewUtil", "launchUpdateRoomToOpenImChatroom Exception:%s %s", e36.getClass().getSimpleName(), e36.getMessage());
                        }
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.OpenBusinessViewUtil", "launchUpdateRoomToOpenImChatroom businessType:%s appid:%s extInfo:%s isSameAccount:%s", str, str2, str4, Boolean.valueOf(zAa));
                        Context context3 = a3.f181960a;
                        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(context3);
                        r1Var.g(context3.getString(R.string.hf9));
                        r1Var.m(R.string.f46478x1);
                        r1Var.l(new d5(context3));
                        r1Var.o();
                    }
                    return true;
                }
                z16 = false;
                return z16;
            case 1730483080:
                if (str.equals("nativeShareToVideoChannels")) {
                    ((f5) bv4.n0.c(f5.class)).getClass();
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSdkShareApi", "LogPost, dealShare, businessType:" + str + ", appid:" + str2 + ", extInfo:" + str4, null);
                    if (str4 == null || x8.K0(str4) || x8.K0(str) || str2 == null || x8.K0(str2)) {
                        JSONObject jSONObject11 = new JSONObject();
                        jSONObject11.put("errCode", -1);
                        jSONObject11.put("errmsg", "appid or extInfo empty");
                        kotlin.jvm.internal.o.f(jSONObject11.toString(), "toString(...)");
                        String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                        ((cs.s0) ((ds.r0) bv4.n0.c(ds.r0.class))).da(str, jSONObject11.toString(), str2 == null ? "" : str2, -1, "");
                    } else {
                        Intent intent4 = new Intent();
                        vr5 vr5Var = new vr5();
                        vr5Var.set(0, 1);
                        mh5 mh5Var = new mh5();
                        mh5Var.set(0, str);
                        mh5Var.set(1, str2);
                        mh5Var.set(2, str4);
                        vr5Var.set(1, mh5Var);
                        intent4.putExtra("KEY_POST_FROM_SHARE", vr5Var.toByteArray());
                        com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
                        Context context4 = a3.f181960a;
                        kotlin.jvm.internal.o.f(context4, "getContext(...)");
                        j0Var.Me(context4, intent4);
                    }
                    return true;
                }
                z16 = false;
                return z16;
            case 1783390588:
                if (str.equals("nativeOpenAdCanvas")) {
                    b(str, str2, str4, 0);
                    return true;
                }
                z16 = false;
                return z16;
            default:
                z16 = false;
                return z16;
        }
    }

    public final void b(String businessType, String str, String str2, int i16) {
        kotlin.jvm.internal.o.g(businessType, "businessType");
        try {
            lf0.g gVar = new lf0.g(str2);
            long jE1 = x8.E1(gVar.optString("canvasId"));
            String strOptString = gVar.optString("uxInfo");
            boolean z16 = gVar.optInt("videoMuted") == 0;
            String strOptString2 = gVar.optString("canvasDynamicInfo");
            boolean z17 = gVar.optInt("forbidBackToBizApp") == 1;
            long jOptLong = gVar.optLong("outPlaybackTimeMs");
            String strAa = ((f4) ((d4) bv4.n0.c(d4.class))).aa(jE1, str, strOptString);
            if (i16 == 1) {
                ((f4) ((d4) bv4.n0.c(d4.class))).da(strAa, 23);
            } else {
                ((f4) ((d4) bv4.n0.c(d4.class))).da(strAa, 3);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BusinessViewHandler", "handleOpenAdCanvas, appid=" + str + ", bType=" + businessType + ", extInfo=" + str2, null);
            if (!x8.K0(strOptString) && jE1 != 0) {
                cw3.p0 p0Var = new cw3.p0();
                p0Var.f206604e = 29;
                p0Var.f206606g = strOptString2;
                p0Var.f206605f = strAa;
                p0Var.f206607h = z16;
                p0Var.f206610k = z17;
                p0Var.f206611l = jOptLong;
                ((rq3.t) ((cw3.c0) bv4.n0.c(cw3.c0.class))).aa(null, jE1, strOptString, p0Var);
                if (i16 == 1) {
                    ((f4) ((d4) bv4.n0.c(d4.class))).da(strAa, 24);
                } else {
                    ((f4) ((d4) bv4.n0.c(d4.class))).da(strAa, 4);
                }
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BusinessViewHandler", "handleOpenAdCanvas ex " + e16.getMessage(), null);
        }
    }
}
