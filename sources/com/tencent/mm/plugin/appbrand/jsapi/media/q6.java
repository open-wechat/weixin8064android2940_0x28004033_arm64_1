package com.tencent.mm.plugin.appbrand.jsapi.media;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;

/* loaded from: classes14.dex */
public class q6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask f77163d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f77164e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f77165f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c7 f77166g;

    public q6(c7 c7Var, JsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        this.f77166g = c7Var;
        this.f77163d = jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask;
        this.f77164e = lVar;
        this.f77165f = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        HashMap map = new HashMap();
        JsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask = this.f77163d;
        map.put("fileId", jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask.f76845i);
        map.put("aesKey", jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask.f76846m);
        map.put("fileUrl", jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask.f76847n);
        map.put("fileLength", "" + jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask.f76848o);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiUploadEncryptedFileToCDN", "uploadEncryptedFileToCDN fileId:%s", jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask.f76845i);
        boolean zK0 = x8.K0(jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask.f76845i);
        c7 c7Var = this.f77166g;
        int i16 = this.f77165f;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f77164e;
        if (zK0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiUploadEncryptedFileToCDN", "uploadEncryptedFileToCDN fail , return serverId is empty", null);
            lVar.a(i16, c7Var.o("fail"));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiUploadEncryptedFileToCDN", "uploadEncryptedFileToCDN ok", null);
            lVar.a(i16, c7Var.r("ok", map));
        }
        jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask.r();
    }
}
