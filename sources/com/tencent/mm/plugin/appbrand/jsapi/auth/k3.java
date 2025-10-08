package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.jsapi.oe;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.fr3;
import wq4.js3;

/* loaded from: classes8.dex */
public final class k3 extends n3 {

    /* renamed from: e */
    public final js3 f75156e;

    /* renamed from: f */
    public final boolean f75157f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k3(h4 sharedContext, js3 js3Var, boolean z16) {
        super(sharedContext, null);
        kotlin.jvm.internal.o.g(sharedContext, "sharedContext");
        this.f75156e = js3Var;
        this.f75157f = z16;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.n3
    public void d() throws JSONException {
        String str;
        String str2;
        h4 h4Var = this.f75074d;
        j4 j4Var = h4Var.f75105d;
        oe invokeContext = h4Var.f75106e;
        j4Var.getClass();
        kotlin.jvm.internal.o.g(invokeContext, "invokeContext");
        js3 js3Var = this.f75156e;
        fr3 fr3Var = js3Var != null ? js3Var.f402659d : null;
        int i16 = invokeContext.f77598e;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = invokeContext.f77595b;
        if (fr3Var == null) {
            if (this.f75157f) {
                str = TextUtils.isEmpty("fail:confirm cgi fail") ? "fail:cgi failed for response null" : "fail:confirm cgi fail";
                String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("errno", 109);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
                }
                lVar.a(i16, j4Var.u(str, jSONObject));
                return;
            }
            str = TextUtils.isEmpty("fail:cgi fail") ? "fail:cgi failed for response null" : "fail:cgi fail";
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 109);
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            lVar.a(i16, j4Var.u(str, jSONObject2));
            return;
        }
        int i17 = fr3Var.f399330d;
        String str5 = fr3Var.f399331e;
        if (str5 == null || str5.length() == 0) {
            str2 = "fail:login error " + i17;
        } else {
            str2 = "fail:" + str5;
        }
        int i18 = fr3Var.f399332f;
        if (i18 == 0) {
            i18 = 1000;
        }
        String str6 = TextUtils.isEmpty(str2) ? null : str2;
        if (str6 == null) {
            str6 = "";
        }
        String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("errno", i18);
        } catch (Exception e18) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
        }
        lVar.a(i16, j4Var.u(str6, jSONObject3));
    }
}
