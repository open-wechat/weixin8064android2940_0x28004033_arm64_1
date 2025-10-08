package com.tencent.mm.plugin.appbrand.jsapi.appdownload;

import com.tencent.mm.sdk.platformtools.x8;
import hx.z1;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class o1 implements z1 {

    /* renamed from: a */
    public final /* synthetic */ JsApiResumeDownloadTaskForNative$ResumeDownloadTask f74507a;

    public o1(JsApiResumeDownloadTaskForNative$ResumeDownloadTask jsApiResumeDownloadTaskForNative$ResumeDownloadTask) {
        this.f74507a = jsApiResumeDownloadTaskForNative$ResumeDownloadTask;
    }

    @Override // hx.z1
    public void a(String str, JSONObject jSONObject) {
        boolean zK0 = x8.K0(str);
        JsApiResumeDownloadTaskForNative$ResumeDownloadTask jsApiResumeDownloadTaskForNative$ResumeDownloadTask = this.f74507a;
        if (zK0) {
            jsApiResumeDownloadTaskForNative$ResumeDownloadTask.f74467o = false;
        } else {
            jsApiResumeDownloadTaskForNative$ResumeDownloadTask.f74467o = true;
        }
    }
}
