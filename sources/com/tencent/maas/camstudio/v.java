package com.tencent.maas.camstudio;

import com.tencent.maas.camstudio.MJCamResourceManagerCallback$MJCamResourceManagerCallbackArg;

/* loaded from: classes15.dex */
public class v extends MJCamResourceManagerCallback$BaseCallback {

    /* renamed from: a, reason: collision with root package name */
    public final r f29497a;

    public v(MJCamResourceManager mJCamResourceManager, r rVar) {
        super(mJCamResourceManager);
        this.f29497a = rVar;
    }

    @Override // com.tencent.maas.camstudio.MJCamResourceManagerCallback$BaseCallback
    public void onInvoke(MJCamResourceManager mJCamResourceManager, Object obj) {
        MJCamResourceManagerCallback$MJCamResourceManagerCallbackArg.MaterialPackCompleteArg materialPackCompleteArg = (MJCamResourceManagerCallback$MJCamResourceManagerCallbackArg.MaterialPackCompleteArg) obj;
        r rVar = this.f29497a;
        if (rVar == null || materialPackCompleteArg == null) {
            return;
        }
        rVar.a(materialPackCompleteArg.materialPack, materialPackCompleteArg.error);
    }

    public v(MJCamoSession mJCamoSession, r rVar) {
        super(mJCamoSession);
        this.f29497a = rVar;
    }

    @Override // com.tencent.maas.camstudio.MJCamResourceManagerCallback$BaseCallback
    public void onInvoke(MJCamoSession mJCamoSession, Object obj) {
        MJCamResourceManagerCallback$MJCamResourceManagerCallbackArg.MaterialPackCompleteArg materialPackCompleteArg = (MJCamResourceManagerCallback$MJCamResourceManagerCallbackArg.MaterialPackCompleteArg) obj;
        r rVar = this.f29497a;
        if (rVar == null || materialPackCompleteArg == null) {
            return;
        }
        rVar.a(materialPackCompleteArg.materialPack, materialPackCompleteArg.error);
    }
}
