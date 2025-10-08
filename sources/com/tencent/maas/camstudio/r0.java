package com.tencent.maas.camstudio;

import com.tencent.maas.camstudio.MJCamSessionCallback$MJCamSessionCallbackArg;

/* loaded from: classes15.dex */
public class r0 extends MJCamSessionCallback$BaseCallback {

    /* renamed from: a */
    public final h0 f29489a;

    public r0(MJCamSession mJCamSession, h0 h0Var) {
        super(mJCamSession);
        this.f29489a = h0Var;
    }

    @Override // com.tencent.maas.camstudio.MJCamSessionCallback$BaseCallback
    public void onInvoke(MJCamSession mJCamSession, Object obj) {
        MJCamSessionCallback$MJCamSessionCallbackArg.StopRecordingArg stopRecordingArg = (MJCamSessionCallback$MJCamSessionCallbackArg.StopRecordingArg) obj;
        h0 h0Var = this.f29489a;
        if (h0Var == null || stopRecordingArg == null) {
            return;
        }
        h0Var.a(stopRecordingArg.finishInfo, stopRecordingArg.error);
    }

    public r0(MJCamoSession mJCamoSession, h0 h0Var) {
        super(mJCamoSession);
        this.f29489a = h0Var;
    }

    @Override // com.tencent.maas.camstudio.MJCamSessionCallback$BaseCallback
    public void onInvoke(MJCamoSession mJCamoSession, Object obj) {
        MJCamSessionCallback$MJCamSessionCallbackArg.StopRecordingArg stopRecordingArg = (MJCamSessionCallback$MJCamSessionCallbackArg.StopRecordingArg) obj;
        h0 h0Var = this.f29489a;
        if (h0Var == null || stopRecordingArg == null) {
            return;
        }
        h0Var.a(stopRecordingArg.finishInfo, stopRecordingArg.error);
    }
}
