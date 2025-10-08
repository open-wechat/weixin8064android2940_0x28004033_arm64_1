package com.tencent.mm.plugin.appbrand.jsapi.bio.face;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.plugin.appbrand.utils.y4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import d61.w;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class d extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static void C(d dVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, Bundle bundle, String str) {
        int i17;
        String string;
        String string2;
        dVar.getClass();
        if (bundle != null) {
            i17 = bundle.getInt("err_code");
            string = bundle.getString("err_msg");
            string2 = bundle.getString("verify_result");
        } else {
            i17 = -1;
            string = "not returned";
            string2 = "";
        }
        HashMap map = new HashMap(3);
        map.put("errCode", Integer.valueOf(i17));
        map.put("verifyResult", string2);
        if ("fail".equals(str)) {
            str = str + " " + string;
        }
        lVar.a(i16, dVar.r(str, map));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        Activity activityA = mt4.a.a(lVar.getContext());
        if (activityA == null) {
            m2.e("MicroMsg.JsApiFaceAsyncBase", "JsApiFaceAsyncBase context is null, appId is %s", lVar.getAppId());
            lVar.a(i16, o("fail:internal error invalid android context"));
            return;
        }
        String strOptString = jSONObject.optString("requestVerifyPreInfo");
        int iOptInt = jSONObject.optInt("checkAliveType");
        String appId = lVar.getAppId();
        int i17 = H() ? 1001 : 1000;
        Bundle bundle = new Bundle();
        bundle.putBoolean("k_need_signature", true);
        bundle.putInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 5);
        bundle.putBoolean("needVideo", H());
        bundle.putBoolean("is_check_dyncfg", false);
        bundle.putString("appId", appId);
        bundle.putString("request_verify_pre_info", strOptString);
        bundle.putInt("key_business_type", 4);
        bundle.putString("key_function_name", E());
        bundle.putInt("check_alive_type", iOptInt);
        bundle.putInt("identify_type", F());
        bundle.putBoolean("key_is_need_confirm_page", G());
        D(bundle);
        Intent intent = new Intent();
        intent.setClassName(activityA, "com.tencent.mm.plugin.facedetect.ui.FaceTransparentStubUI");
        intent.putExtra("KEY_EXTRAS", bundle);
        intent.putExtra("KEY_REQUEST_CODE", i17);
        com.tencent.mm.plugin.appbrand.jsapi.nfc.e eVar = (com.tencent.mm.plugin.appbrand.jsapi.nfc.e) uc.f.a(com.tencent.mm.plugin.appbrand.jsapi.nfc.e.class);
        boolean zB = eVar != null ? w.f208347c.b(lVar) : false;
        if (zB) {
            ((y4) eVar).a(false);
        }
        ue.h.a(activityA).f(new c(this, zB, eVar, lVar, i16));
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.k(activityA, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/jsapi/bio/face/JsApiFaceAsyncBase", "invoke", "(Lcom/tencent/mm/plugin/appbrand/jsapi/AppBrandComponent;Lorg/json/JSONObject;I)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
    }

    public void D(Bundle bundle) {
    }

    public abstract String E();

    public int F() {
        return 0;
    }

    public boolean G() {
        return !(this instanceof e);
    }

    public abstract boolean H();
}
