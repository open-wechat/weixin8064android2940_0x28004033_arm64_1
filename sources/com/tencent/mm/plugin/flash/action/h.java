package com.tencent.mm.plugin.flash.action;

import com.tencent.mars.cdn.CronetLogic;

/* loaded from: classes13.dex */
public class h implements CronetLogic.CronetTaskCallback {

    /* renamed from: a */
    public final /* synthetic */ FaceFlashActionPreviewLayout f128945a;

    public h(FaceFlashActionPreviewLayout faceFlashActionPreviewLayout) {
        this.f128945a = faceFlashActionPreviewLayout;
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public void onCronetReceiveChunkedData(CronetLogic.ChunkedData chunkedData, long j16) {
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public int onCronetReceiveHeader(CronetLogic.ResponseHeader responseHeader, int i16, String str) {
        return 0;
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public void onCronetReceiveUploadProgress(long j16, long j17) {
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public void onCronetTaskCompleted(String str, CronetLogic.CronetTaskResult cronetTaskResult, String str2) {
        ((rd5.t0) rd5.t0.f344539d).B(new g(this, cronetTaskResult));
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public void onDownloadProgressChanged(String str, CronetLogic.CronetDownloadProgress cronetDownloadProgress) {
    }
}
