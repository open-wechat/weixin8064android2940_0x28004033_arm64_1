package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class x3 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 193;
    public static final String NAME = "chooseMedia";

    /* renamed from: h, reason: collision with root package name */
    public static volatile boolean f77278h;

    /* renamed from: g, reason: collision with root package name */
    public boolean f77279g = false;

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        String string;
        String string2;
        boolean z16;
        if (f77278h) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "chooseMedia sChoosingMedia is true, do not again", null);
            lVar.a(i16, o("cancel"));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMedia", "chooseMedia %s", jSONObject);
        Context context = lVar.getContext();
        if (context == null || !(context instanceof Activity)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "chooseMedia fail,  pageContext is null", null);
            lVar.a(i16, o("fail:page context is null"));
            return;
        }
        if (jSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "chooseMedia fail,  data is null", null);
            lVar.a(i16, o("fail:data is null"));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMedia", "chooseMedia data:" + jSONObject.toString(), null);
        String string3 = "";
        if (jSONObject.optJSONArray("sourceType") == null || jSONObject.optJSONArray("sourceType").length() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "sourceType is invalid param", null);
            string = "";
        } else {
            string = jSONObject.optJSONArray("sourceType").toString();
        }
        if (x8.K0(string)) {
            string = "camera|album";
        }
        if (jSONObject.optJSONArray("mediaType") == null || jSONObject.optJSONArray("mediaType").length() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "mediaType is invalid param", null);
            string2 = "";
        } else {
            string2 = jSONObject.optJSONArray("mediaType").toString();
        }
        if (x8.K0(string2)) {
            string2 = "video|image";
        }
        int iMin = Math.min(jSONObject.optInt("maxDuration", 10), 60);
        if (iMin < 3 || iMin > 60) {
            lVar.a(i16, o("fail:error maxDuration"));
            return;
        }
        String strOptString = jSONObject.optString("camera");
        String str = x8.K0(strOptString) ? "back" : strOptString;
        int iMin2 = Math.min(jSONObject.optInt("count", 20), 20);
        ((br.q) ((vj.u7) bv4.n0.c(vj.u7.class))).getClass();
        boolean z17 = jSONObject.optBoolean("supportLivePhoto") && oo.b.f321165e;
        if (jSONObject.optJSONArray("sizeType") == null || jSONObject.optJSONArray("sizeType").length() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "sizeType is invalid param", null);
        } else {
            string3 = jSONObject.optJSONArray("sizeType").toString();
        }
        if (x8.K0(string3)) {
            string3 = "original|compressed";
        }
        boolean z18 = z17;
        String str2 = str;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMedia", "chooseMedia sourceType:%s, mediaType:%s, maxDuration:%d, camera:%s, count:%d, sizeType:%s, supportLivePhoto:%b", string, string2, Integer.valueOf(iMin), str2, Integer.valueOf(iMin2), string3, Boolean.valueOf(z17));
        JsApiChooseMedia$ChooseRequest jsApiChooseMedia$ChooseRequest = new JsApiChooseMedia$ChooseRequest();
        jsApiChooseMedia$ChooseRequest.f76804d = lVar.getAppId();
        jsApiChooseMedia$ChooseRequest.f76805e = string.contains(FFmpegMetadataRetriever.METADATA_KEY_ALBUM);
        jsApiChooseMedia$ChooseRequest.f76806f = string.contains("camera");
        jsApiChooseMedia$ChooseRequest.f76807g = string2.contains("image");
        jsApiChooseMedia$ChooseRequest.f76808h = string2.contains("video");
        jsApiChooseMedia$ChooseRequest.f76809i = string2.contains("mix");
        try {
            jsApiChooseMedia$ChooseRequest.f76816s = ((AppBrandSysConfigWC) ((com.tencent.mm.plugin.appbrand.y) lVar).getRuntime().i0()).f72918w1;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMedia", "err" + e16.getMessage(), null);
        }
        if (str2.contains("back")) {
            jsApiChooseMedia$ChooseRequest.f76810m = false;
            z16 = true;
        } else if (str2.contains("front")) {
            z16 = true;
            jsApiChooseMedia$ChooseRequest.f76810m = true;
        } else {
            z16 = true;
            jsApiChooseMedia$ChooseRequest.f76810m = false;
        }
        jsApiChooseMedia$ChooseRequest.f76811n = iMin;
        jsApiChooseMedia$ChooseRequest.f76812o = iMin2;
        jsApiChooseMedia$ChooseRequest.f76813p = z18;
        jsApiChooseMedia$ChooseRequest.f76814q = string3.contains("compressed");
        jsApiChooseMedia$ChooseRequest.f76815r = string3.contains("original");
        if (!this.f77279g) {
            ib1.e1.a(lVar.getAppId(), new k3(this, lVar, jSONObject, i16, jsApiChooseMedia$ChooseRequest));
            this.f77279g = z16;
        }
        if (jsApiChooseMedia$ChooseRequest.f76805e && jsApiChooseMedia$ChooseRequest.f76806f) {
            zc1.k0.b(new d3(this, lVar, jSONObject, i16, jsApiChooseMedia$ChooseRequest));
        } else {
            C(lVar, jSONObject, i16, jsApiChooseMedia$ChooseRequest);
        }
    }

    public final void C(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16, JsApiChooseMedia$ChooseRequest jsApiChooseMedia$ChooseRequest) {
        boolean zA;
        boolean zA2;
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "invokeInternalImpl", null);
        Context context = lVar.getContext();
        if (context == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "chooseMedia fail,  pageContext is null", null);
            lVar.a(i16, o("fail:page context is null"));
            return;
        }
        if (jsApiChooseMedia$ChooseRequest.f76805e && Build.VERSION.SDK_INT < 29) {
            Context context2 = lVar.getContext();
            if (context2 == null || !(context2 instanceof Activity)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "chooseMedia fail, requestExternalStoragePermission pageContext is null", null);
                lVar.a(i16, o("fail"));
                zA2 = false;
            } else {
                zA2 = ue.u.a((Activity) context2, lVar, "android.permission.WRITE_EXTERNAL_STORAGE", 145, "", "");
            }
            if (!zA2) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "chooseMedia requestExternalStoragePermission is fail", null);
                return;
            }
        }
        if (jsApiChooseMedia$ChooseRequest.f76806f && (jsApiChooseMedia$ChooseRequest.f76807g || jsApiChooseMedia$ChooseRequest.f76808h)) {
            Context context3 = lVar.getContext();
            if (context3 == null || !(context3 instanceof Activity)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "chooseMedia fail, requestCameraPermission pageContext is null", null);
                lVar.a(i16, o("fail"));
                zA = false;
            } else {
                zA = ue.u.a((Activity) context3, lVar, "android.permission.CAMERA", 119, "", "");
            }
            if (!zA) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "chooseMedia requestCameraPermission is fail", null);
                return;
            }
        }
        if (jsApiChooseMedia$ChooseRequest.f76806f) {
            boolean z16 = jsApiChooseMedia$ChooseRequest.f76808h;
        }
        ib1.e1.c(lVar.getAppId());
        this.f77279g = false;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMedia", "do chooseMedia", null);
        f77278h = true;
        com.tencent.mm.plugin.appbrand.x0.a(lVar.getAppId(), new i3(this, lVar));
        j3 j3Var = new j3(this, lVar, i16);
        Map map = com.tencent.mm.plugin.appbrand.ipc.d.f73986a;
        AppBrandProcessProxyUI.N6(context, AppBrandProcessProxyUI.class, jsApiChooseMedia$ChooseRequest, j3Var, null);
    }
}
