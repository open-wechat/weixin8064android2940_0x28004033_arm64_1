package com.tencent.mm.plugin.appbrand.jsapi.bio.face;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.plugin.appbrand.utils.y4;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import d61.w;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class h extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 495;
    public static final String NAME = "faceVerifyForPay";

    public static void C(h hVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, Bundle bundle, String str) {
        int i17;
        String string;
        boolean z16;
        String str2;
        String str3;
        hVar.getClass();
        m2.j("MicroMsg.JsApiStartFaceAction", "callbackResult :%s", str);
        boolean z17 = false;
        if (bundle != null) {
            i17 = bundle.getInt("err_code");
            string = bundle.getString("err_msg");
            String string2 = bundle.getString("token");
            String string3 = bundle.getString("serial_id");
            boolean z18 = bundle.getString("click_other_verify_btn") != null && "yes".equals(bundle.getString("click_other_verify_btn"));
            if (bundle.getString("click_other_verify_btn_front") != null && "yes".equals(bundle.getString("click_other_verify_btn_front"))) {
                z17 = true;
            }
            m2.j("MicroMsg.JsApiStartFaceAction", "errCode :%s, errMsg:%s , token:%s, serialId:%s, mClickOtherVerifyBtn:%s, mClickOtherVerifyBtnFront:%s", Integer.valueOf(i17), string, string2, string3, Boolean.valueOf(z18), Boolean.valueOf(z17));
            z16 = z17;
            str2 = string2;
            str3 = string3;
            z17 = z18;
        } else {
            i17 = -1;
            string = "nothing return";
            z16 = false;
            str2 = "";
            str3 = str2;
        }
        HashMap map = new HashMap(3);
        map.put("err_code", Integer.valueOf(i17));
        map.put("token", str2);
        map.put("serial_id", str3);
        map.put("click_other_verify_btn", Boolean.valueOf(z17));
        map.put("click_other_verify_btn_front", Boolean.valueOf(z16));
        lVar.a(i16, hVar.r(string, map));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        this.f76531e = false;
        m2.j("MicroMsg.JsApiStartFaceAction", " start JsApiStartFaceAction\uff08\uff09 ", null);
        g0.INSTANCE.idkeyStat(917L, 35L, 1L, false);
        Activity activityA = mt4.a.a(lVar.getF139119d());
        if (activityA == null) {
            m2.e("MicroMsg.JsApiStartFaceAction", "JsApiFaceAsyncBase context is null, appId is %s", lVar.getAppId());
            lVar.a(i16, o("fail:internal error invalid android context"));
            return;
        }
        int iOptInt = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE);
        String strOptString = jSONObject.optString("package");
        String strOptString2 = jSONObject.optString("packageSign");
        String strOptString3 = jSONObject.optString("otherVerifyTitle");
        String strOptString4 = jSONObject.optString("otherVerifyTitleFront");
        String strOptString5 = jSONObject.optString("needFrontPage");
        String strOptString6 = jSONObject.optString("faceVerifyTitle");
        m2.j("MicroMsg.JsApiStartFaceAction", " packageName \uff1a%s , packageSign:%s , otherVerifyTitle:%s , otherVerifyTitleFront:%s, needFrontPage:%s\uff0cfaceVerifyTitle\uff1a%s", strOptString, strOptString2, strOptString3, strOptString4, strOptString5, strOptString6);
        Intent intent = new Intent();
        intent.setClassName(activityA, "com.tencent.mm.plugin.facedetectaction.ui.FaceTransStubUI");
        Bundle bundle = new Bundle();
        bundle.putInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, iOptInt);
        bundle.putString("package", strOptString);
        bundle.putString("packageSign", strOptString2);
        bundle.putString("otherVerifyTitle", strOptString3);
        bundle.putString("otherVerifyTitleFront", strOptString4);
        bundle.putString("needFrontPage", strOptString5);
        bundle.putString("faceVerifyTitle", strOptString6);
        intent.putExtras(bundle);
        com.tencent.mm.plugin.appbrand.jsapi.nfc.e eVar = (com.tencent.mm.plugin.appbrand.jsapi.nfc.e) uc.f.a(com.tencent.mm.plugin.appbrand.jsapi.nfc.e.class);
        boolean zB = eVar != null ? w.f208347c.b(lVar) : false;
        if (zB) {
            ((y4) eVar).a(false);
        }
        ue.h.a(activityA).f(new g(this, zB, eVar, lVar, i16));
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(63);
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.k(activityA, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/jsapi/bio/face/JsApiStartFaceAction", "invoke", "(Lcom/tencent/mm/plugin/appbrand/jsapi/AppBrandComponent;Lorg/json/JSONObject;I)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
    }
}
