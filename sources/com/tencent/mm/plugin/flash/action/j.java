package com.tencent.mm.plugin.flash.action;

import com.tencent.mars.cdn.CronetLogic;

/* loaded from: classes13.dex */
public class j extends de5.b {

    /* renamed from: e */
    public final /* synthetic */ CronetLogic.CronetHttpsCreateResult f128949e;

    /* renamed from: f */
    public final /* synthetic */ FaceFlashActionPreviewLayout f128950f;

    public j(FaceFlashActionPreviewLayout faceFlashActionPreviewLayout, CronetLogic.CronetHttpsCreateResult cronetHttpsCreateResult) {
        this.f128950f = faceFlashActionPreviewLayout;
        this.f128949e = cronetHttpsCreateResult;
    }

    @Override // de5.g
    public String getKey() {
        return "GetFaceCheckLiveType_use_http_timeout";
    }

    @Override // java.lang.Runnable
    public void run() {
        CronetLogic.CronetHttpsCreateResult cronetHttpsCreateResult = this.f128949e;
        if (cronetHttpsCreateResult != null) {
            CronetLogic.cancelCronetTask(cronetHttpsCreateResult.taskId);
            ((rd5.t0) rd5.t0.f344539d).B(new i(this));
        }
    }
}
