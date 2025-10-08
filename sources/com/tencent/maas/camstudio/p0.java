package com.tencent.maas.camstudio;

import com.tencent.maas.camstudio.MJCamSessionCallback$MJCamSessionCallbackArg;

/* loaded from: classes15.dex */
public class p0 extends MJCamSessionCallback$BaseCallback {

    /* renamed from: a */
    public final f0 f29487a;

    public p0(MJCamSession mJCamSession, f0 f0Var, boolean z16) {
        super(mJCamSession, z16);
        this.f29487a = f0Var;
    }

    @Override // com.tencent.maas.camstudio.MJCamSessionCallback$BaseCallback
    public void onInvoke(MJCamSession mJCamSession, Object obj) {
        MJCamSessionCallback$MJCamSessionCallbackArg.RecordingTimeChangeArg recordingTimeChangeArg = (MJCamSessionCallback$MJCamSessionCallbackArg.RecordingTimeChangeArg) obj;
        f0 f0Var = this.f29487a;
        if (f0Var == null || recordingTimeChangeArg == null) {
            return;
        }
        ((jr0.q) f0Var).a(recordingTimeChangeArg.lastFrameTime, recordingTimeChangeArg.maxRecordingDuration);
    }

    public p0(MJCamoSession mJCamoSession, f0 f0Var, boolean z16) {
        super(mJCamoSession, z16);
        this.f29487a = f0Var;
    }

    @Override // com.tencent.maas.camstudio.MJCamSessionCallback$BaseCallback
    public void onInvoke(MJCamoSession mJCamoSession, Object obj) {
        MJCamSessionCallback$MJCamSessionCallbackArg.RecordingTimeChangeArg recordingTimeChangeArg = (MJCamSessionCallback$MJCamSessionCallbackArg.RecordingTimeChangeArg) obj;
        f0 f0Var = this.f29487a;
        if (f0Var == null || recordingTimeChangeArg == null) {
            return;
        }
        ((jr0.q) f0Var).a(recordingTimeChangeArg.lastFrameTime, recordingTimeChangeArg.maxRecordingDuration);
    }
}
