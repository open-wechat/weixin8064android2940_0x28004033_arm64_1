package com.tencent.maas.camstudio;

import com.tencent.maas.camstudio.MJCamResourceManagerCallback$MJCamResourceManagerCallbackArg;

/* loaded from: classes15.dex */
public class w extends MJCamResourceManagerCallback$BaseCallback {

    /* renamed from: a, reason: collision with root package name */
    public final s f29498a;

    /* renamed from: b, reason: collision with root package name */
    public final q f29499b;

    public w(MJCamResourceManager mJCamResourceManager, s sVar) {
        super(mJCamResourceManager, true);
        this.f29498a = sVar;
        this.f29499b = null;
    }

    @Override // com.tencent.maas.camstudio.MJCamResourceManagerCallback$BaseCallback
    public void onInvoke(MJCamResourceManager mJCamResourceManager, Object obj) {
        MJCamResourceManagerCallback$MJCamResourceManagerCallbackArg.MusicCompleteArg musicCompleteArg = (MJCamResourceManagerCallback$MJCamResourceManagerCallbackArg.MusicCompleteArg) obj;
        if (musicCompleteArg == null) {
            return;
        }
        s sVar = this.f29498a;
        if (sVar != null) {
            sVar.a(musicCompleteArg.musicInfo, musicCompleteArg.error);
            return;
        }
        q qVar = this.f29499b;
        if (qVar != null) {
            qVar.onComplete(musicCompleteArg.error);
        }
    }

    public w(MJCamoSession mJCamoSession, s sVar) {
        super(mJCamoSession, true);
        this.f29498a = sVar;
        this.f29499b = null;
    }

    @Override // com.tencent.maas.camstudio.MJCamResourceManagerCallback$BaseCallback
    public void onInvoke(MJCamoSession mJCamoSession, Object obj) {
        MJCamResourceManagerCallback$MJCamResourceManagerCallbackArg.MusicCompleteArg musicCompleteArg = (MJCamResourceManagerCallback$MJCamResourceManagerCallbackArg.MusicCompleteArg) obj;
        if (musicCompleteArg == null) {
            return;
        }
        s sVar = this.f29498a;
        if (sVar != null) {
            sVar.a(musicCompleteArg.musicInfo, musicCompleteArg.error);
            return;
        }
        q qVar = this.f29499b;
        if (qVar != null) {
            qVar.onComplete(musicCompleteArg.error);
        }
    }

    public w(MJCamResourceManager mJCamResourceManager, q qVar) {
        super(mJCamResourceManager);
        this.f29498a = null;
        this.f29499b = qVar;
    }

    public w(MJCamoSession mJCamoSession, q qVar) {
        super(mJCamoSession);
        this.f29498a = null;
        this.f29499b = qVar;
    }
}
