package com.tencent.mm.plugin.appbrand.jsapi.biz;

import android.text.TextUtils;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class z implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f75515d;

    /* renamed from: e */
    public final /* synthetic */ int f75516e;

    /* renamed from: f */
    public final /* synthetic */ f0 f75517f;

    public z(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, f0 f0Var) {
        this.f75515d = lVar;
        this.f75516e = i16;
        this.f75517f = f0Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) throws JSONException {
        String str;
        String str2;
        IPCString iPCString = (IPCString) obj;
        boolean zK0 = x8.K0(iPCString != null ? iPCString.f64406d : null);
        f0 f0Var = this.f75517f;
        int i16 = this.f75516e;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f75515d;
        if (zK0) {
            f0Var.getClass();
            str = TextUtils.isEmpty(null) ? "fail:cgi failed for response null" : null;
            str2 = str != null ? str : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", 109);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            lVar.a(i16, f0Var.u(str2, jSONObject));
            return;
        }
        try {
            kotlin.jvm.internal.o.d(iPCString);
            JSONObject jSONObject2 = new JSONObject(iPCString.f64406d);
            f0Var.getClass();
            str = TextUtils.isEmpty(null) ? "ok" : null;
            str2 = str != null ? str : "";
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            try {
                jSONObject2.put("errno", 0);
            } catch (Exception e17) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            lVar.a(i16, f0Var.u(str2, jSONObject2));
        } catch (Exception e18) {
            m2.e("MicroMsg.JsApiHandleBrandPersonalCenterAction", "Failed to parse JSON string: " + e18.getMessage(), null);
        }
    }
}
