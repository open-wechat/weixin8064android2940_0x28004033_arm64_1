package com.tencent.mm.plugin.appbrand.jsapi.webrtc;

import android.text.TextUtils;
import cb1.w0;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class l extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1377;
    public static final String NAME = "operateWebRTCVoiceRecord";

    /* renamed from: g, reason: collision with root package name */
    public w0 f78920g;

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) lVar;
        String strOptString = jSONObject != null ? jSONObject.optString("operate") : null;
        if (kotlin.jvm.internal.o.b(strOptString, "start")) {
            this.f78920g = cb1.c.a(c0Var != null ? c0Var.I0() : null).i(cb1.d.VOICE);
        } else if (kotlin.jvm.internal.o.b(strOptString, "stop")) {
            w0 w0Var = this.f78920g;
            if (w0Var != null) {
                w0Var.dismiss();
            }
            this.f78920g = null;
        } else {
            if (c0Var != null) {
                String str = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
                if (str == null) {
                    str = "";
                }
                String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("errno", 101);
                } catch (Exception e16) {
                    m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
                }
                c0Var.a(i16, u(str, jSONObject2));
            }
            w0 w0Var2 = this.f78920g;
            if (w0Var2 != null) {
                w0Var2.dismiss();
            }
            this.f78920g = null;
        }
        if (c0Var != null) {
            String str3 = TextUtils.isEmpty(null) ? "ok" : null;
            String str4 = str3 != null ? str3 : "";
            String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 0);
            } catch (Exception e17) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            c0Var.a(i16, u(str4, jSONObject3));
        }
    }
}
