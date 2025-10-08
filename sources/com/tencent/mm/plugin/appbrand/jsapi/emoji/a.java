package com.tencent.mm.plugin.appbrand.jsapi.emoji;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import com.tencent.mm.plugin.appbrand.ipc.u;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class a implements u {

    /* renamed from: a */
    public final /* synthetic */ t8 f76082a;

    /* renamed from: b */
    public final /* synthetic */ int f76083b;

    /* renamed from: c */
    public final /* synthetic */ f f76084c;

    public a(f fVar, t8 t8Var, int i16) {
        this.f76084c = fVar;
        this.f76082a = t8Var;
        this.f76083b = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.u
    public void onReceiveResult(AppBrandProxyUIProcessTask$ProcessResult appBrandProxyUIProcessTask$ProcessResult) throws JSONException {
        String str;
        String str2;
        JsApiOpenSingleStickerView$OpenEmojiSinglePageResult jsApiOpenSingleStickerView$OpenEmojiSinglePageResult = (JsApiOpenSingleStickerView$OpenEmojiSinglePageResult) appBrandProxyUIProcessTask$ProcessResult;
        f fVar = this.f76084c;
        int i16 = this.f76083b;
        t8 t8Var = this.f76082a;
        if (jsApiOpenSingleStickerView$OpenEmojiSinglePageResult == null) {
            m2.e("MicroMsg.JsApiOpenSingleStickerView", "onReceiveResult is null", null);
            fVar.getClass();
            str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str2 = str != null ? str : "";
            String str3 = z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", 4);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            t8Var.a(i16, fVar.u(str2, jSONObject));
            return;
        }
        m2.e("MicroMsg.JsApiOpenSingleStickerView", "onReceiveResult:%b", Boolean.valueOf(jsApiOpenSingleStickerView$OpenEmojiSinglePageResult.f76081d));
        if (jsApiOpenSingleStickerView$OpenEmojiSinglePageResult.f76081d) {
            fVar.getClass();
            String str4 = TextUtils.isEmpty(null) ? "ok" : null;
            str2 = str4 != null ? str4 : "";
            String str5 = z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 0);
            } catch (Exception e17) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            t8Var.a(i16, fVar.u(str2, jSONObject2));
            return;
        }
        fVar.getClass();
        str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
        str2 = str != null ? str : "";
        String str6 = z.f182616a;
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("errno", 4);
        } catch (Exception e18) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
        }
        t8Var.a(i16, fVar.u(str2, jSONObject3));
    }
}
