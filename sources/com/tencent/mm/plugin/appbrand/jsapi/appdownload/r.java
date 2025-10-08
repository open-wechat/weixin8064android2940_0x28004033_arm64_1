package com.tencent.mm.plugin.appbrand.jsapi.appdownload;

import hx.z1;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class r implements z1 {

    /* renamed from: a */
    public final /* synthetic */ JsApiAddDownloadTaskForNative$AddDownloadTask f74508a;

    public r(JsApiAddDownloadTaskForNative$AddDownloadTask jsApiAddDownloadTaskForNative$AddDownloadTask) {
        this.f74508a = jsApiAddDownloadTaskForNative$AddDownloadTask;
    }

    @Override // hx.z1
    public void a(String str, JSONObject jSONObject) {
        JsApiAddDownloadTaskForNative$AddDownloadTask jsApiAddDownloadTaskForNative$AddDownloadTask = this.f74508a;
        if (jSONObject == null) {
            jsApiAddDownloadTaskForNative$AddDownloadTask.f74361z = true;
            return;
        }
        jsApiAddDownloadTaskForNative$AddDownloadTask.B = jSONObject.optInt("download_id", -1);
        if (jsApiAddDownloadTaskForNative$AddDownloadTask.B <= 0) {
            jsApiAddDownloadTaskForNative$AddDownloadTask.f74361z = true;
        } else {
            jsApiAddDownloadTaskForNative$AddDownloadTask.f74361z = false;
        }
    }
}
