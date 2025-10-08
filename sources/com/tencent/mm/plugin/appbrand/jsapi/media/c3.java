package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class c3 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 29;
    public static final String NAME = "chooseImage";

    /* renamed from: g, reason: collision with root package name */
    public boolean f76903g = false;

    /* renamed from: h, reason: collision with root package name */
    public JsApiChooseImage$ChooseRequest f76904h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.plugin.appbrand.ipc.u f76905i;

    public static JSONArray C(ArrayList arrayList) {
        if (arrayList == null || arrayList.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseImage", "data is null", null);
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            jSONArray.put(arrayList.get(i16));
        }
        return jSONArray;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        if (lVar.getAppId() == null) {
            lVar.a(i16, o("fail"));
            return;
        }
        if (com.tencent.mm.plugin.appbrand.i6.b(lVar.getAppId()).f73910f) {
            lVar.a(i16, o("cancel"));
            return;
        }
        Context context = lVar.getContext();
        if (context == null || !(context instanceof Activity)) {
            lVar.a(i16, o("fail"));
            return;
        }
        this.f76904h = new JsApiChooseImage$ChooseRequest();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("sourceType");
        String strOptString = jSONObject.optString("sizeType");
        String strOptString2 = jSONObject.optString("count");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseImage", "doChooseImage sourceType = %s, sizeType = %s, count = %s", jSONArrayOptJSONArray, strOptString, strOptString2);
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            JsApiChooseImage$ChooseRequest jsApiChooseImage$ChooseRequest = this.f76904h;
            jsApiChooseImage$ChooseRequest.f76797f = true;
            jsApiChooseImage$ChooseRequest.f76798g = true;
        } else {
            this.f76904h.f76797f = jSONArrayOptJSONArray.toString().contains("camera");
            this.f76904h.f76798g = jSONArrayOptJSONArray.toString().contains(FFmpegMetadataRetriever.METADATA_KEY_ALBUM);
        }
        com.tencent.mm.plugin.appbrand.i6.a(lVar.getAppId()).f73910f = true;
        com.tencent.mm.plugin.appbrand.x0.a(lVar.getAppId(), new j2(this, lVar));
        if (x8.K0(strOptString)) {
            strOptString = "compressed";
        }
        this.f76904h.f76799h = strOptString.contains("compressed");
        this.f76904h.f76800i = strOptString.contains("original");
        this.f76904h.f76796e = x8.O(strOptString2, 9);
        this.f76904h.f76795d = lVar.getAppId();
        this.f76905i = new k2(this, lVar, i16);
        JsApiChooseImage$ChooseRequest jsApiChooseImage$ChooseRequest2 = this.f76904h;
        if (jsApiChooseImage$ChooseRequest2.f76797f && jsApiChooseImage$ChooseRequest2.f76798g) {
            zc1.k0.b(new n2(this, lVar, jSONObject, i16, context));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseImage", "start select", null);
        JsApiChooseImage$ChooseRequest jsApiChooseImage$ChooseRequest3 = this.f76904h;
        if (jsApiChooseImage$ChooseRequest3.f76798g && !jsApiChooseImage$ChooseRequest3.f76797f && !E(lVar, jSONObject, i16)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseImage", "requestExternalStoragePermission fail, abort", null);
            return;
        }
        JsApiChooseImage$ChooseRequest jsApiChooseImage$ChooseRequest4 = this.f76904h;
        if (jsApiChooseImage$ChooseRequest4.f76798g || !jsApiChooseImage$ChooseRequest4.f76797f || D(lVar, jSONObject, i16)) {
            com.tencent.mm.plugin.appbrand.ipc.d.b(context, this.f76904h, this.f76905i);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseImage", "requestCameraPermission fail, abort", null);
        }
    }

    public final boolean D(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        boolean zA;
        if (!this.f76903g) {
            ib1.e1.a(lVar.getAppId(), new o2(this, lVar, i16));
            this.f76903g = true;
        }
        Context context = lVar.getContext();
        if (context == null || !(context instanceof Activity)) {
            lVar.a(i16, o("fail"));
            zA = false;
        } else {
            zA = ue.u.a((Activity) context, lVar, "android.permission.CAMERA", 113, "", "");
        }
        if (!zA) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseImage", "requestCameraPermission fail, abort", null);
            return false;
        }
        ib1.e1.c(lVar.getAppId());
        this.f76903g = false;
        return true;
    }

    public final boolean E(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        boolean zA;
        if (!this.f76903g) {
            ib1.e1.a(lVar.getAppId(), new o2(this, lVar, i16));
            this.f76903g = true;
        }
        Context context = lVar.getContext();
        if (context == null || !(context instanceof Activity)) {
            lVar.a(i16, o("fail"));
            zA = false;
        } else {
            zA = Build.VERSION.SDK_INT >= 29 ? ue.u.a((Activity) context, lVar, "android.permission.READ_EXTERNAL_STORAGE", 145, "", "") : ue.u.a((Activity) context, lVar, "android.permission.WRITE_EXTERNAL_STORAGE", 145, "", "");
        }
        if (!zA) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseImage", "requestExternalStoragePermission fail, abort", null);
            return false;
        }
        ib1.e1.c(lVar.getAppId());
        this.f76903g = false;
        return true;
    }
}
