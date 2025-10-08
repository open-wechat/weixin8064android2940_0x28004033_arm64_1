package com.tencent.mm.plugin.appbrand.jsapi.profile;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class g implements com.tencent.mm.plugin.appbrand.ipc.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f77909a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f77910b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f77911c;

    public g(h hVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        this.f77909a = hVar;
        this.f77910b = lVar;
        this.f77911c = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.u
    public void onReceiveResult(AppBrandProxyUIProcessTask$ProcessResult appBrandProxyUIProcessTask$ProcessResult) throws JSONException {
        String str;
        String str2;
        String str3;
        JumpToProfileResult jumpToProfileResult = (JumpToProfileResult) appBrandProxyUIProcessTask$ProcessResult;
        int i16 = this.f77911c;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f77910b;
        h hVar = this.f77909a;
        if (jumpToProfileResult == null) {
            m2.e("MicroMsg.AppBrand.OpenWeComUserProfile", "onReceiveResult#IProcessResultReceiver, result is null", null);
            hVar.getClass();
            str3 = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str2 = str3 != null ? str3 : "";
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", 4);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            lVar.a(i16, hVar.u(str2, jSONObject));
            return;
        }
        m2.j("MicroMsg.AppBrand.OpenWeComUserProfile", "onReceiveResult#IProcessResultReceiver, result: " + jumpToProfileResult, null);
        int iOrdinal = jumpToProfileResult.f77877d.ordinal();
        if (iOrdinal == 0) {
            hVar.getClass();
            str = TextUtils.isEmpty(null) ? "ok" : null;
            str2 = str != null ? str : "";
            String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 0);
            } catch (Exception e17) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            lVar.a(i16, hVar.u(str2, jSONObject2));
            return;
        }
        if (iOrdinal == 1) {
            hVar.getClass();
            str = TextUtils.isEmpty(null) ? "cancel" : null;
            str2 = str != null ? str : "";
            String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 1);
            } catch (Exception e18) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
            }
            lVar.a(i16, hVar.u(str2, jSONObject3));
            return;
        }
        if (iOrdinal == 2) {
            hVar.getClass();
            str3 = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str2 = str3 != null ? str3 : "";
            String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject4 = new JSONObject();
            try {
                jSONObject4.put("errno", 4);
            } catch (Exception e19) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e19);
            }
            lVar.a(i16, hVar.u(str2, jSONObject4));
            return;
        }
        if (iOrdinal != 3) {
            return;
        }
        String str8 = "fail:" + jumpToProfileResult.f77878e;
        hVar.getClass();
        str = TextUtils.isEmpty(str8) ? null : str8;
        str2 = str != null ? str : "";
        String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject5 = new JSONObject();
        try {
            jSONObject5.put("errno", 8);
        } catch (Exception e26) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e26);
        }
        lVar.a(i16, hVar.u(str2, jSONObject5));
    }
}
