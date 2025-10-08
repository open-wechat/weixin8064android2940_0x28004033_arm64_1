package com.tencent.mm.plugin.appbrand.jsapi.pay;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class n extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1301;
    public static final String NAME = "collectWepalm";

    /* renamed from: g, reason: collision with root package name */
    public int f77766g;

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        String str;
        String str2;
        String str3;
        String str4;
        int i17;
        String str5;
        com.tencent.mm.plugin.appbrand.service.c0 c0Var;
        String str6;
        String str7;
        com.tencent.mm.plugin.appbrand.service.c0 c0Var2 = (com.tencent.mm.plugin.appbrand.service.c0) lVar;
        af0.c.b("MicroMsg.JsApiCollectWepalm", "start collectWepalm", new Object[0]);
        if (c0Var2 == null) {
            return;
        }
        Activity activityP0 = c0Var2.p0();
        if (activityP0 == null || jSONObject == null) {
            af0.c.a("MicroMsg.JsApiCollectWepalm", "mmActivity is null, invoke fail!", new Object[0]);
            String str8 = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
            String str9 = str8 == null ? "" : str8;
            String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 101);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            c0Var2.a(i16, u(str9, jSONObject2));
            return;
        }
        this.f77766g = je.a.a(this);
        String strOptString = jSONObject.optString("sessionid");
        if (strOptString == null) {
            strOptString = "";
        }
        String strOptString2 = jSONObject.optString("palmSideLimit");
        String str11 = strOptString2 == null ? "" : strOptString2;
        String strOptString3 = jSONObject.optString("needPalmInfo");
        String str12 = strOptString3 == null ? "0" : strOptString3;
        String strOptString4 = jSONObject.optString("needUploadPalmCgi");
        if (strOptString4 == null) {
            str2 = "";
            str = "1";
        } else {
            str = strOptString4;
            str2 = "";
        }
        String strOptString5 = jSONObject.optString("palmCaptureMode");
        if (strOptString5 == null) {
            str3 = "MicroMsg.AppBrandJsApi";
            str4 = "makeReturnJson with JSONObject, put errno, e=%s";
            i17 = 0;
            af0.c.b("MicroMsg.JsApiCollectWepalm", "PALM_CAPTURE_MODE is null! use defVal: 1", new Object[0]);
            str5 = "1";
        } else {
            str3 = "MicroMsg.AppBrandJsApi";
            str4 = "makeReturnJson with JSONObject, put errno, e=%s";
            i17 = 0;
            str5 = strOptString5;
        }
        String strOptString6 = jSONObject.optString("guidePopUpMode");
        if (strOptString6 == null) {
            str6 = "errno";
            c0Var = c0Var2;
            af0.c.b("MicroMsg.JsApiCollectWepalm", "GUIDE_POP_UP_MODE is null! use defVal: 0", new Object[i17]);
            str7 = "0";
        } else {
            c0Var = c0Var2;
            str6 = "errno";
            str7 = strOptString6;
        }
        af0.c.b("MicroMsg.JsApiCollectWepalm", "[param]\uff0cdata: " + jSONObject + "\uff0c requestcode\uff1a " + this.f77766g + ", this: " + hashCode(), new Object[0]);
        if (!(strOptString.length() == 0)) {
            if (!(str11.length() == 0)) {
                Intent intent = new Intent();
                intent.putExtra("requese_code", this.f77766g);
                intent.putExtra("sessionid", strOptString);
                intent.putExtra("palmSideLimit", str11);
                intent.putExtra("needPalmInfo", str12);
                intent.putExtra("needUploadPalmCgi", str);
                intent.putExtra("palmCaptureMode", str5);
                intent.putExtra("guidePopUpMode", str7);
                boolean z16 = x8.f182599a;
                long jCurrentTimeMillis = System.currentTimeMillis();
                ue.h hVarA = ue.h.a(activityP0);
                if (hVarA != null) {
                    hVarA.f(new m(this, c0Var, jCurrentTimeMillis, strOptString, i16));
                }
                oq4.l.n(activityP0, "palm", ".ui.PalmPrintFrontUI", intent, this.f77766g);
                return;
            }
        }
        af0.c.a("MicroMsg.JsApiCollectWepalm", "sessionId.is empty || palmSideLimit is empty", new Object[0]);
        String str13 = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
        String str14 = str13 == null ? str2 : str13;
        String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put(str6, 101);
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.e(str3, str4, e17);
        }
        c0Var.a(i16, u(str14, jSONObject3));
    }
}
