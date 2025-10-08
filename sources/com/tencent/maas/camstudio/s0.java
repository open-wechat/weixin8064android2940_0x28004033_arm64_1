package com.tencent.maas.camstudio;

import com.tencent.maas.camstudio.MJCamSessionCallback$MJCamSessionCallbackArg;

/* loaded from: classes15.dex */
public class s0 extends MJCamSessionCallback$BaseCallback {

    /* renamed from: a */
    public final i0 f29490a;

    public s0(MJCamSession mJCamSession, i0 i0Var) {
        super(mJCamSession);
        this.f29490a = i0Var;
    }

    @Override // com.tencent.maas.camstudio.MJCamSessionCallback$BaseCallback
    public void onInvoke(MJCamSession mJCamSession, Object obj) {
        i0 i0Var;
        MJCamSessionCallback$MJCamSessionCallbackArg.UseTemplateCompleteArg useTemplateCompleteArg = (MJCamSessionCallback$MJCamSessionCallbackArg.UseTemplateCompleteArg) obj;
        if (useTemplateCompleteArg == null || (i0Var = this.f29490a) == null) {
            return;
        }
        i0Var.a(useTemplateCompleteArg.finishInfo, useTemplateCompleteArg.error);
    }

    public s0(MJCamoSession mJCamoSession, i0 i0Var) {
        super(mJCamoSession);
        this.f29490a = i0Var;
    }

    @Override // com.tencent.maas.camstudio.MJCamSessionCallback$BaseCallback
    public void onInvoke(MJCamoSession mJCamoSession, Object obj) {
        i0 i0Var;
        MJCamSessionCallback$MJCamSessionCallbackArg.UseTemplateCompleteArg useTemplateCompleteArg = (MJCamSessionCallback$MJCamSessionCallbackArg.UseTemplateCompleteArg) obj;
        if (useTemplateCompleteArg == null || (i0Var = this.f29490a) == null) {
            return;
        }
        i0Var.a(useTemplateCompleteArg.finishInfo, useTemplateCompleteArg.error);
    }
}
