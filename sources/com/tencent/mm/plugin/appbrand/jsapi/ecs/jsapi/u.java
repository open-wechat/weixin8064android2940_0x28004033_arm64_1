package com.tencent.mm.plugin.appbrand.jsapi.ecs.jsapi;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class u implements com.tencent.mm.plugin.appbrand.ipc.u {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f76073a;

    /* renamed from: b */
    public final /* synthetic */ int f76074b;

    /* renamed from: c */
    public final /* synthetic */ v f76075c;

    public u(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, v vVar) {
        this.f76073a = lVar;
        this.f76074b = i16;
        this.f76075c = vVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.u
    public void onReceiveResult(AppBrandProxyUIProcessTask$ProcessResult appBrandProxyUIProcessTask$ProcessResult) throws JSONException {
        String str;
        JsApiOpenEcsGiftReceivePage$OpenEcsGiftReceivePageResult jsApiOpenEcsGiftReceivePage$OpenEcsGiftReceivePageResult = (JsApiOpenEcsGiftReceivePage$OpenEcsGiftReceivePageResult) appBrandProxyUIProcessTask$ProcessResult;
        String str2 = "OpenEcsGiftReceivePageResult, errCode:" + jsApiOpenEcsGiftReceivePage$OpenEcsGiftReceivePageResult.f76056d + ", errMsg:" + jsApiOpenEcsGiftReceivePage$OpenEcsGiftReceivePageResult.f76057e;
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.OpenEcsGiftReceivePage", str2, null);
        int i17 = jsApiOpenEcsGiftReceivePage$OpenEcsGiftReceivePageResult.f76056d;
        v vVar = this.f76075c;
        int i18 = this.f76074b;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f76073a;
        if (i17 == 0) {
            vVar.getClass();
            String str3 = TextUtils.isEmpty(null) ? "ok" : null;
            str = str3 != null ? str3 : "";
            String str4 = z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", 0);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            lVar.a(i18, vVar.u(str, jSONObject));
            return;
        }
        String str5 = jsApiOpenEcsGiftReceivePage$OpenEcsGiftReceivePageResult.f76057e;
        vVar.getClass();
        if (TextUtils.isEmpty(str5)) {
            str5 = "fail:internal error";
        }
        str = str5 != null ? str5 : "";
        String str6 = z.f182616a;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("errno", 4);
        } catch (Exception e17) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
        }
        lVar.a(i18, vVar.u(str, jSONObject2));
    }
}
