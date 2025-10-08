package com.tencent.mm.plugin.appbrand.jsapi;

/* loaded from: classes4.dex */
public class ee implements com.tencent.mm.modelbase.h3 {

    /* renamed from: d */
    public final /* synthetic */ JsApiUploadWeRunData$UploadMiniAppStepTask f76077d;

    public ee(JsApiUploadWeRunData$UploadMiniAppStepTask jsApiUploadWeRunData$UploadMiniAppStepTask) {
        this.f76077d = jsApiUploadWeRunData$UploadMiniAppStepTask;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, com.tencent.mm.modelbase.n1 n1Var) {
        if (n1Var.getType() != 1949) {
            return 0;
        }
        JsApiUploadWeRunData$UploadMiniAppStepTask jsApiUploadWeRunData$UploadMiniAppStepTask = this.f76077d;
        if (i16 == 0 && i17 == 0) {
            jsApiUploadWeRunData$UploadMiniAppStepTask.f74230n = true;
        } else {
            jsApiUploadWeRunData$UploadMiniAppStepTask.f74230n = false;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiUploadWeRunData", "UploadMiniAppStepTask fail: errType %d,errCode %d,errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        }
        jsApiUploadWeRunData$UploadMiniAppStepTask.c();
        return 0;
    }
}
