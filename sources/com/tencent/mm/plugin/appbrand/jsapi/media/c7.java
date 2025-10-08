package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.appstorage.AppBrandLocalMediaObject;
import com.tencent.mm.plugin.appbrand.appstorage.AppBrandLocalMediaObjectManager;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class c7 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 194;
    public static final String NAME = "uploadEncryptedFileToCDN";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        Context f139119d = lVar.getF139119d();
        if (f139119d == null || !(f139119d instanceof Activity)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiUploadEncryptedFileToCDN", "uploadEncryptedFileToCDN fail,  pageContext is null", null);
            lVar.a(i16, o("fail"));
            return;
        }
        if (jSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiUploadEncryptedFileToCDN", "uploadEncryptedFileToCDN fail,  data is null", null);
            lVar.a(i16, o("fail:data is null"));
            return;
        }
        String appId = lVar.getAppId();
        String strOptString = jSONObject.optString("tempFilePath");
        boolean zOptBoolean = jSONObject.optBoolean("isShowProgressTips", false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiUploadEncryptedFileToCDN", "JsApiUploadEncryptedFileToCDN appId:%s, data:%s", appId, jSONObject.toString());
        if (x8.K0(strOptString)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiUploadEncryptedFileToCDN", "uploadEncryptedFileToCDN fail,  tempFilePath is null", null);
            lVar.a(i16, o("fail:tempFilePath is null"));
            return;
        }
        AppBrandLocalMediaObject appBrandLocalMediaObjectD = AppBrandLocalMediaObjectManager.d(appId, strOptString);
        if (appBrandLocalMediaObjectD == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiUploadEncryptedFileToCDN", "uploadEncryptedFileToCDN fail,  tempFilePath file is not exist", null);
            lVar.a(i16, o("fail:file doesn't exist"));
            return;
        }
        if (TextUtils.isEmpty(appBrandLocalMediaObjectD.f71701e)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiUploadEncryptedFileToCDN", "uploadEncryptedFileToCDN fail, fileFullPath is null", null);
            lVar.a(i16, o("fail:fileFullPath is null"));
            return;
        }
        JsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask = new JsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask();
        jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask.f76842f = appId;
        jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask.f76843g = strOptString;
        jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask.f76844h = zOptBoolean;
        jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask.f76854u = (Activity) f139119d;
        jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask.f76855v = lVar;
        jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask.f76852s = appBrandLocalMediaObjectD.f71702f;
        jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask.f76853t = new q6(this, jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask, lVar, i16);
        if (com.tencent.mm.network.v2.a(f139119d)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiUploadEncryptedFileToCDN", "wifi network available, do not show the gprs confirm dialog", null);
            jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask.d();
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiUploadEncryptedFileToCDN", "2G/3G/4G network available, do upload in mobile network and show the gprs confirm tips dialog", null);
            com.tencent.mm.sdk.platformtools.x3.h(new t6(this, appBrandLocalMediaObjectD, f139119d, x8.g0((int) com.tencent.mm.vfs.w6.l(appBrandLocalMediaObjectD.f71701e)), jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask, lVar, i16));
        }
    }
}
