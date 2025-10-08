package com.tencent.maas.camstudio;

import com.tencent.maas.camstudio.MJCamSessionCallback$MJCamSessionCallbackArg;

/* loaded from: classes15.dex */
public class j0 extends MJCamSessionCallback$BaseCallback {

    /* renamed from: a */
    public final z f29467a;

    public j0(MJCamSession mJCamSession, z zVar) {
        super(mJCamSession);
        this.f29467a = zVar;
    }

    @Override // com.tencent.maas.camstudio.MJCamSessionCallback$BaseCallback
    public void onInvoke(MJCamSession mJCamSession, Object obj) {
        MJCamSessionCallback$MJCamSessionCallbackArg.BeginAdjustSpatialDescCompleteArg beginAdjustSpatialDescCompleteArg = (MJCamSessionCallback$MJCamSessionCallbackArg.BeginAdjustSpatialDescCompleteArg) obj;
        z zVar = this.f29467a;
        if (zVar == null || beginAdjustSpatialDescCompleteArg == null) {
            return;
        }
        zVar.a(beginAdjustSpatialDescCompleteArg.desc, beginAdjustSpatialDescCompleteArg.originImage, beginAdjustSpatialDescCompleteArg.mjError);
    }

    public j0(MJCamoSession mJCamoSession, z zVar) {
        super(mJCamoSession);
        this.f29467a = zVar;
    }

    @Override // com.tencent.maas.camstudio.MJCamSessionCallback$BaseCallback
    public void onInvoke(MJCamoSession mJCamoSession, Object obj) {
        MJCamSessionCallback$MJCamSessionCallbackArg.BeginAdjustSpatialDescCompleteArg beginAdjustSpatialDescCompleteArg = (MJCamSessionCallback$MJCamSessionCallbackArg.BeginAdjustSpatialDescCompleteArg) obj;
        z zVar = this.f29467a;
        if (zVar == null || beginAdjustSpatialDescCompleteArg == null) {
            return;
        }
        zVar.a(beginAdjustSpatialDescCompleteArg.desc, beginAdjustSpatialDescCompleteArg.originImage, beginAdjustSpatialDescCompleteArg.mjError);
    }
}
