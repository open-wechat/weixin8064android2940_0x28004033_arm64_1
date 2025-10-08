package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.liteapp.storage.LiteAppOpenScene;
import com.tencent.liteapp.storage.LiteAppReferrerInfo;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.ipcinvoker.type.IPCLong;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class j2 extends com.tencent.mm.plugin.webview.luggage.jsapi.r5 {
    @Override // zc.c
    public String b() {
        return "openGameUrlWithExtraWebView";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(final zc.b bVar) throws JSONException {
        int color;
        JSONObject jSONObjectOptJSONObject = bVar.f443392b.f380908c.optJSONObject("liteAppInfo");
        boolean zOptBoolean = bVar.f443392b.f380908c.optBoolean("transParentLiteApp");
        if (jSONObjectOptJSONObject == null) {
            if (!bVar.f443392b.f380908c.optBoolean("openLiteIfMatchUrlLiteConf", false)) {
                f(bVar);
                return;
            }
            String strOptString = bVar.f443392b.f380908c.optString("url");
            if (x8.K0(strOptString)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiOpenGameUrlWithExtraWebView", "url is null", null);
                bVar.c("fail", null);
                return;
            } else {
                final Uri uri = Uri.parse(strOptString);
                Bundle bundle = new Bundle();
                bundle.putString("url", strOptString);
                com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, bundle, n2.class, new com.tencent.mm.ipcinvoker.r() { // from class: com.tencent.mm.plugin.game.luggage.jsapi.j2$$b
                    @Override // com.tencent.mm.ipcinvoker.r
                    public final void a(Object obj) throws JSONException {
                        Bundle bundle2 = (Bundle) obj;
                        final j2 j2Var = this.f131275d;
                        final zc.b bVar2 = bVar;
                        if (bundle2 == null) {
                            j2Var.f(bVar2);
                            return;
                        }
                        j2Var.getClass();
                        String string = bundle2.getString("appId");
                        String string2 = bundle2.getString(ConstantsKinda.INTENT_LITEAPP_PATH);
                        String query = uri.getQuery();
                        int color2 = 0;
                        boolean z16 = bVar2.f443392b.f380908c.optInt("forceOpenLiteApp", 1) != 0;
                        final String strOptString2 = bVar2.f443392b.f380908c.optString("url");
                        String queryParameter = Uri.parse(strOptString2).getQueryParameter("wechat_pkgid");
                        final Bundle bundle3 = new Bundle();
                        bundle3.putString("pkgId", queryParameter);
                        bundle3.putBoolean("forceOpenLiteApp", z16);
                        bundle3.putString("appId", string);
                        bundle3.putString(ConstantsKinda.INTENT_LITEAPP_PATH, string2);
                        bundle3.putString("query", query);
                        JSONObject jSONObjectOptJSONObject2 = bVar2.f443392b.f380908c.optJSONObject("jumpInfo");
                        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optJSONObject("halfScreen") : null;
                        bundle3.putBoolean(ConstantsKinda.INTENT_LITEAPP_TRANSPARENT, bVar2.f443392b.f380908c.optBoolean("transParentLiteApp"));
                        String strOptString3 = bVar2.f443392b.f380908c.optString("halfScreenBackGroundColor");
                        if (!x8.K0(strOptString3)) {
                            try {
                                color2 = Color.parseColor(strOptString3);
                            } catch (IllegalArgumentException e16) {
                                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiOpenGameUrlWithExtraWebView", e16.getMessage(), null);
                                bVar2.c("invalid_color", null);
                                return;
                            }
                        }
                        bundle3.putInt("KHalfScreenBackGroundColor", color2);
                        if (jSONObjectOptJSONObject3 != null) {
                            bundle3.putBoolean("isHalfScreen", true);
                            try {
                                bundle3.putDouble("heightPercent", jSONObjectOptJSONObject3.getDouble("screenHeightPercent"));
                            } catch (JSONException unused) {
                            }
                        }
                        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new JsApiOpenGameUrlWithExtraWebView$OpenLiteAppData(bundle3), s2.class, new com.tencent.mm.ipcinvoker.r() { // from class: com.tencent.mm.plugin.game.luggage.jsapi.j2$$c
                            @Override // com.tencent.mm.ipcinvoker.r
                            public final void a(Object obj2) throws JSONException {
                                j2 j2Var2 = j2Var;
                                j2Var2.getClass();
                                long j16 = ((IPCLong) obj2).f64405d;
                                zc.b bVar3 = bVar2;
                                if (j16 < 0) {
                                    j2Var2.f(bVar3);
                                    return;
                                }
                                Bundle bundle4 = bundle3;
                                if (j16 > 0) {
                                    bundle4.putLong(WxaLiteAppInfo.KEY_DATA_UUID, j16);
                                }
                                LiteAppReferrerInfo liteAppReferrerInfo = new LiteAppReferrerInfo();
                                liteAppReferrerInfo.scene = LiteAppOpenScene.GAME;
                                bundle4.putParcelable("liteappReferrerInfo", liteAppReferrerInfo);
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenGameUrlWithExtraWebView", "checkLiteApp success", null);
                                ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).ae(((zc.u0) bVar3.f443391a).f443406d, bundle4, false, false, new l2(j2Var2, bVar3));
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenGameUrlWithExtraWebView", "openLiteApp update pkg", null);
                                Object obj3 = com.tencent.mm.plugin.wepkg.utils.n.f178285a;
                                String strA = ec0.i.a(strOptString2);
                                if (x8.K0(strA)) {
                                    return;
                                }
                                LinkedList linkedList = new LinkedList();
                                linkedList.add(strA);
                                com.tencent.mm.plugin.wepkg.version.f.a(linkedList, 4);
                            }
                        });
                    }
                });
                return;
            }
        }
        String strOptString2 = jSONObjectOptJSONObject.optString("appId");
        if (x8.K0(strOptString2)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiOpenGameUrlWithExtraWebView", "openInLiteApp appId is null", null);
            f(bVar);
            return;
        }
        String strOptString3 = jSONObjectOptJSONObject.optString(ConstantsKinda.INTENT_LITEAPP_PATH);
        String strOptString4 = jSONObjectOptJSONObject.optString("query");
        String strOptString5 = bVar.f443392b.f380908c.optString("preInjectData");
        boolean zOptBoolean2 = jSONObjectOptJSONObject.optBoolean("isForbidRightGesture");
        String strOptString6 = bVar.f443392b.f380908c.optString("halfScreenBackGroundColor");
        if (x8.K0(strOptString6)) {
            color = 0;
        } else {
            try {
                color = Color.parseColor(strOptString6);
            } catch (IllegalArgumentException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiOpenGameUrlWithExtraWebView", e16.getMessage(), null);
                bVar.c("invalid_color", null);
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenGameUrlWithExtraWebView", "openInLiteApp, appId : %s, path : %s, query : %s", strOptString2, strOptString3, strOptString4);
        final String strOptString7 = bVar.f443392b.f380908c.optString("url");
        String queryParameter = Uri.parse(strOptString7).getQueryParameter("wechat_pkgid");
        final Bundle bundle2 = new Bundle();
        bundle2.putString("appId", strOptString2);
        bundle2.putString(ConstantsKinda.INTENT_LITEAPP_PATH, strOptString3);
        bundle2.putString("query", strOptString4);
        bundle2.putString("pkgId", queryParameter);
        bundle2.putBoolean(ConstantsKinda.INTENT_LITEAPP_TRANSPARENT, zOptBoolean);
        bundle2.putBoolean("forbidRightGesture", zOptBoolean2);
        bundle2.putString("preInjectData", strOptString5);
        bundle2.putBoolean("forceOpenLiteApp", bVar.f443392b.f380908c.optInt("forceOpenLiteApp", 0) != 0);
        JSONObject jSONObjectOptJSONObject2 = bVar.f443392b.f380908c.optJSONObject("jumpInfo");
        bundle2.putInt("KHalfScreenBackGroundColor", color);
        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optJSONObject("halfScreen") : null;
        if (jSONObjectOptJSONObject3 != null) {
            bundle2.putBoolean("isHalfScreen", true);
            try {
                bundle2.putDouble("heightPercent", jSONObjectOptJSONObject3.getDouble("screenHeightPercent"));
            } catch (JSONException unused) {
            }
        }
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new JsApiOpenGameUrlWithExtraWebView$OpenLiteAppData(bundle2), s2.class, new com.tencent.mm.ipcinvoker.r() { // from class: com.tencent.mm.plugin.game.luggage.jsapi.j2$$a
            @Override // com.tencent.mm.ipcinvoker.r
            public final void a(Object obj) throws JSONException {
                j2 j2Var = this.f131271d;
                j2Var.getClass();
                long j16 = ((IPCLong) obj).f64405d;
                zc.b bVar2 = bVar;
                if (j16 < 0) {
                    j2Var.f(bVar2);
                    return;
                }
                Bundle bundle3 = bundle2;
                if (j16 > 0) {
                    bundle3.putLong(WxaLiteAppInfo.KEY_DATA_UUID, j16);
                }
                LiteAppReferrerInfo liteAppReferrerInfo = new LiteAppReferrerInfo();
                liteAppReferrerInfo.scene = LiteAppOpenScene.GAME;
                bundle3.putParcelable("liteappReferrerInfo", liteAppReferrerInfo);
                ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).ae(((zc.u0) bVar2.f443391a).f443406d, bundle3, false, false, new k2(j2Var, bVar2));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenGameUrlWithExtraWebView", "openLiteApp update pkg", null);
                Object obj2 = com.tencent.mm.plugin.wepkg.utils.n.f178285a;
                String strA = ec0.i.a(strOptString7);
                if (x8.K0(strA)) {
                    return;
                }
                LinkedList linkedList = new LinkedList();
                linkedList.add(strA);
                com.tencent.mm.plugin.wepkg.version.f.a(linkedList, 4);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(zc.b r17) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 481
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.luggage.jsapi.j2.f(zc.b):void");
    }
}
