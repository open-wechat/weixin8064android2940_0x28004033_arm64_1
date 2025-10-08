package com.tencent.mm.plugin.appbrand.jsapi.biz;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class j implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f75483d;

    /* renamed from: e */
    public final /* synthetic */ int f75484e;

    /* renamed from: f */
    public final /* synthetic */ k f75485f;

    public j(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, k kVar) {
        this.f75483d = lVar;
        this.f75484e = i16;
        this.f75485f = kVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) throws JSONException {
        String str;
        String str2;
        Intent intent;
        JsApiChooseBizPoi$BizPoiResponse jsApiChooseBizPoi$BizPoiResponse = (JsApiChooseBizPoi$BizPoiResponse) obj;
        k kVar = this.f75485f;
        int i16 = this.f75484e;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f75483d;
        if (jsApiChooseBizPoi$BizPoiResponse == null) {
            kVar.getClass();
            str = TextUtils.isEmpty(null) ? "fail:jsapi returns empty data" : null;
            str2 = str != null ? str : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", 107);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            lVar.a(i16, kVar.u(str2, jSONObject));
            return;
        }
        int i17 = jsApiChooseBizPoi$BizPoiResponse.f75442d;
        if (i17 == 1) {
            JsApiChooseBizPoi$BizPoiLaunchResponse jsApiChooseBizPoi$BizPoiLaunchResponse = jsApiChooseBizPoi$BizPoiResponse.f75443e;
            if (jsApiChooseBizPoi$BizPoiLaunchResponse == null || (intent = jsApiChooseBizPoi$BizPoiLaunchResponse.f75441d) == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 26) {
                intent.removeFlags(268435456);
            } else {
                intent.setFlags(intent.getFlags() & (-268435457));
            }
            intent.setExtrasClassLoader(k.class.getClassLoader());
            Context f139119d = lVar.getF139119d();
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(f139119d, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/jsapi/biz/JsApiChooseBizPoi$invoke$1", "onCallback", "(Lcom/tencent/mm/plugin/appbrand/jsapi/biz/JsApiChooseBizPoi$BizPoiResponse;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            f139119d.startActivity((Intent) arrayList.get(0));
            ie0.a.f(f139119d, "com/tencent/mm/plugin/appbrand/jsapi/biz/JsApiChooseBizPoi$invoke$1", "onCallback", "(Lcom/tencent/mm/plugin/appbrand/jsapi/biz/JsApiChooseBizPoi$BizPoiResponse;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return;
        }
        if (i17 != 2) {
            kVar.getClass();
            str = TextUtils.isEmpty(null) ? "cancel" : null;
            str2 = str != null ? str : "";
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 1);
            } catch (Exception e17) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            lVar.a(i16, kVar.u(str2, jSONObject2));
            return;
        }
        JsApiChooseBizPoi$BizPoiTaskResponse jsApiChooseBizPoi$BizPoiTaskResponse = jsApiChooseBizPoi$BizPoiResponse.f75444f;
        if (jsApiChooseBizPoi$BizPoiTaskResponse != null ? kotlin.jvm.internal.o.b(jsApiChooseBizPoi$BizPoiTaskResponse.f75448d, Boolean.TRUE) : false) {
            kVar.getClass();
            str = TextUtils.isEmpty(null) ? "cancel" : null;
            str2 = str != null ? str : "";
            String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 1);
            } catch (Exception e18) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
            }
            lVar.a(i16, kVar.u(str2, jSONObject3));
            return;
        }
        if (jsApiChooseBizPoi$BizPoiTaskResponse != null ? kotlin.jvm.internal.o.b(jsApiChooseBizPoi$BizPoiTaskResponse.f75449e, Boolean.TRUE) : false) {
            kVar.getClass();
            str = TextUtils.isEmpty(null) ? "ok" : null;
            str2 = str != null ? str : "";
            String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject4 = new JSONObject();
            try {
                jSONObject4.put("errno", 0);
            } catch (Exception e19) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e19);
            }
            lVar.a(i16, kVar.u(str2, jSONObject4));
            return;
        }
        HashMap map = new HashMap();
        if (jsApiChooseBizPoi$BizPoiTaskResponse != null) {
            String str7 = jsApiChooseBizPoi$BizPoiTaskResponse.f75450f;
            if (str7 == null) {
                str7 = "";
            }
            map.put("poiid", str7);
            String str8 = jsApiChooseBizPoi$BizPoiTaskResponse.f75451g;
            if (str8 == null) {
                str8 = "";
            }
            map.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, str8);
            String str9 = jsApiChooseBizPoi$BizPoiTaskResponse.f75452h;
            if (str9 == null) {
                str9 = "";
            }
            map.put("address", str9);
            Double d16 = jsApiChooseBizPoi$BizPoiTaskResponse.f75454m;
            map.put("longitude", Double.valueOf(d16 != null ? d16.doubleValue() : 0.0d));
            Double d17 = jsApiChooseBizPoi$BizPoiTaskResponse.f75453i;
            map.put("latitude", Double.valueOf(d17 != null ? d17.doubleValue() : 0.0d));
            String str10 = jsApiChooseBizPoi$BizPoiTaskResponse.f75455n;
            if (str10 == null) {
                str10 = "";
            }
            map.put("districtid", str10);
            String str11 = jsApiChooseBizPoi$BizPoiTaskResponse.f75456o;
            map.put("content", str11 != null ? str11 : "");
        }
        kVar.getClass();
        String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
        map.put("errno", 0);
        lVar.a(i16, kVar.t("ok", map));
    }
}
