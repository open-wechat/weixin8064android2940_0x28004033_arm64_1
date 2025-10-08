package com.tencent.maas.camstudio;

import com.tencent.maas.camstudio.MJCamSessionCallback$MJCamSessionCallbackArg;

/* loaded from: classes15.dex */
public class l0 extends MJCamSessionCallback$BaseCallback {

    /* renamed from: a */
    public final b0 f29471a;

    public l0(MJCamSession mJCamSession, b0 b0Var) {
        super(mJCamSession);
        this.f29471a = b0Var;
    }

    @Override // com.tencent.maas.camstudio.MJCamSessionCallback$BaseCallback
    public void onInvoke(MJCamSession mJCamSession, Object obj) {
        MJCamSessionCallback$MJCamSessionCallbackArg.CompleteArg completeArg = (MJCamSessionCallback$MJCamSessionCallbackArg.CompleteArg) obj;
        b0 b0Var = this.f29471a;
        if (b0Var == null || completeArg == null) {
            return;
        }
        b0Var.onComplete(completeArg.error);
    }

    public l0(MJCamSession mJCamSession, b0 b0Var, boolean z16) {
        super(mJCamSession, z16);
        this.f29471a = b0Var;
    }

    @Override // com.tencent.maas.camstudio.MJCamSessionCallback$BaseCallback
    public void onInvoke(MJCamoSession mJCamoSession, Object obj) {
        MJCamSessionCallback$MJCamSessionCallbackArg.CompleteArg completeArg = (MJCamSessionCallback$MJCamSessionCallbackArg.CompleteArg) obj;
        b0 b0Var = this.f29471a;
        if (b0Var == null || completeArg == null) {
            return;
        }
        b0Var.onComplete(completeArg.error);
    }

    public l0(MJCamoSession mJCamoSession, b0 b0Var) {
        super(mJCamoSession);
        this.f29471a = b0Var;
    }

    public l0(MJCamoSession mJCamoSession, b0 b0Var, boolean z16) {
        super(mJCamoSession, z16);
        this.f29471a = b0Var;
    }
}
