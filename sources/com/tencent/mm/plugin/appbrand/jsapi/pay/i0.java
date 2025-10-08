package com.tencent.mm.plugin.appbrand.jsapi.pay;

import android.content.Intent;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class i0 implements ue.l {

    /* renamed from: a */
    public final /* synthetic */ j0 f77740a;

    /* renamed from: b */
    public final /* synthetic */ WeakReference f77741b;

    /* renamed from: c */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f77742c;

    /* renamed from: d */
    public final /* synthetic */ int f77743d;

    public i0(j0 j0Var, WeakReference weakReference, com.tencent.mm.plugin.appbrand.service.c0 c0Var, int i16) {
        this.f77740a = j0Var;
        this.f77741b = weakReference;
        this.f77742c = c0Var;
        this.f77743d = i16;
    }

    @Override // ue.l
    public boolean a(int i16, int i17, Intent intent) throws JSONException {
        String str;
        String str2;
        com.tencent.mm.sdk.platformtools.m2.j("JsApiQuickSendRedPacket", "on result, requestCode: %d, resultCode: %d", Integer.valueOf(i16), Integer.valueOf(i17));
        j0 j0Var = this.f77740a;
        if (j0Var.f77744g != i16) {
            return false;
        }
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) this.f77741b.get();
        if (c0Var != null && intent != null) {
            String stringExtra = intent.getStringExtra("KEY_FINISH_ACTIVITY_REASON");
            boolean zB = kotlin.jvm.internal.o.b(stringExtra, "KEY_FINISH_ACTIVITY_FOR_BACK_PRESSED");
            com.tencent.mm.plugin.appbrand.service.c0 c0Var2 = this.f77742c;
            int i18 = this.f77743d;
            if (zB) {
                com.tencent.mm.sdk.platformtools.m2.j("JsApiQuickSendRedPacket", "[mmOnActivityResult] cancel", null);
                if (c0Var2 != null) {
                    j0Var.getClass();
                    str = TextUtils.isEmpty(null) ? "fail:quick send redpacket cancel select conversation" : null;
                    str2 = str != null ? str : "";
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("errno", 701117);
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
                    }
                    c0Var.a(i18, j0Var.u(str2, jSONObject));
                }
            } else if (kotlin.jvm.internal.o.b(stringExtra, "KEY_FINISH_ACTIVITY_FOR_PAY_SUCCESS")) {
                com.tencent.mm.sdk.platformtools.m2.j("JsApiQuickSendRedPacket", "[mmOnActivityResult] pay success", null);
                if (c0Var2 != null) {
                    j0Var.getClass();
                    str = TextUtils.isEmpty(null) ? "ok" : null;
                    str2 = str != null ? str : "";
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("errno", 0);
                    } catch (Exception e17) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
                    }
                    c0Var.a(i18, j0Var.u(str2, jSONObject2));
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("JsApiQuickSendRedPacket", "[mmOnActivityResult] unknow error", null);
                if (c0Var2 != null) {
                    j0Var.getClass();
                    str = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
                    str2 = str != null ? str : "";
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    JSONObject jSONObject3 = new JSONObject();
                    try {
                        jSONObject3.put("errno", 101);
                    } catch (Exception e18) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
                    }
                    c0Var.a(i18, j0Var.u(str2, jSONObject3));
                }
            }
        }
        return true;
    }
}
