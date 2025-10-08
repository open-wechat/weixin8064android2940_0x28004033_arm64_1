package com.tencent.mm.plugin.appbrand.jsapi.pay;

import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class r implements ue.l {

    /* renamed from: a */
    public final /* synthetic */ s f77790a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f77791b;

    /* renamed from: c */
    public final /* synthetic */ int f77792c;

    public r(s sVar, com.tencent.mm.plugin.appbrand.service.c0 c0Var, int i16) {
        this.f77790a = sVar;
        this.f77791b = c0Var;
        this.f77792c = i16;
    }

    @Override // ue.l
    public final boolean a(int i16, int i17, Intent intent) throws JSONException {
        String str;
        String str2;
        af0.c.b("MicroMsg.JsApiGetEncryptHKPasswdWC", "on result, requestCode: %d, resultCode: %d", Integer.valueOf(i16), Integer.valueOf(i17));
        s sVar = this.f77790a;
        if (sVar.f77795g == i16) {
            int i18 = this.f77792c;
            com.tencent.mm.plugin.appbrand.service.c0 c0Var = this.f77791b;
            if (i17 == -1) {
                af0.c.b("MicroMsg.JsApiGetEncryptHKPasswdWC", "get hk encrypt passwd succ", new Object[0]);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String stringExtra = intent.getStringExtra("encryptPasswd");
                if (!x8.K0(stringExtra)) {
                    kotlin.jvm.internal.o.e(stringExtra, "null cannot be cast to non-null type kotlin.String");
                    linkedHashMap.put("encryptPasswd", stringExtra);
                }
                String stringExtra2 = intent.getStringExtra("signature");
                if (!x8.K0(stringExtra2)) {
                    kotlin.jvm.internal.o.e(stringExtra2, "null cannot be cast to non-null type kotlin.String");
                    linkedHashMap.put("signature", stringExtra2);
                }
                sVar.getClass();
                String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                linkedHashMap.put("errno", 0);
                c0Var.a(i18, sVar.t("ok", linkedHashMap));
            } else {
                int intExtra = intent.getIntExtra("retcode", 0);
                af0.c.b("MicroMsg.JsApiGetEncryptHKPasswdWC", "get hk encrypt passwd fail, retcode is " + intExtra, new Object[0]);
                if (intExtra == 3) {
                    sVar.getClass();
                    str = TextUtils.isEmpty(null) ? "cancel" : null;
                    str2 = str != null ? str : "";
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("errno", 1);
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
                    }
                    c0Var.a(i18, sVar.u(str2, jSONObject));
                } else {
                    sVar.getClass();
                    str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
                    str2 = str != null ? str : "";
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("errno", 4);
                    } catch (Exception e17) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
                    }
                    c0Var.a(i18, sVar.u(str2, jSONObject2));
                }
            }
        }
        return true;
    }
}
