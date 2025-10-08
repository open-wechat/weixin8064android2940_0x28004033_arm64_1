package com.tencent.maas.camstudio;

import com.tencent.maas.camstudio.MJCamSessionCallback$MJCamSessionCallbackArg;

/* loaded from: classes15.dex */
public class k0 extends MJCamSessionCallback$BaseCallback {

    /* renamed from: a */
    public final a0 f29469a;

    public k0(MJCamSession mJCamSession, a0 a0Var, boolean z16) {
        super(mJCamSession, z16);
        this.f29469a = a0Var;
    }

    @Override // com.tencent.maas.camstudio.MJCamSessionCallback$BaseCallback
    public void onInvoke(MJCamSession mJCamSession, Object obj) {
        MJCamSessionCallback$MJCamSessionCallbackArg.BeginRequestAIGCArg beginRequestAIGCArg = (MJCamSessionCallback$MJCamSessionCallbackArg.BeginRequestAIGCArg) obj;
        a0 a0Var = this.f29469a;
        if (a0Var == null || beginRequestAIGCArg == null) {
            return;
        }
        ((jr0.m) a0Var).a(beginRequestAIGCArg.params);
    }

    public k0(MJCamoSession mJCamoSession, a0 a0Var, boolean z16) {
        super(mJCamoSession, z16);
        this.f29469a = a0Var;
    }

    @Override // com.tencent.maas.camstudio.MJCamSessionCallback$BaseCallback
    public void onInvoke(MJCamoSession mJCamoSession, Object obj) {
        MJCamSessionCallback$MJCamSessionCallbackArg.BeginRequestAIGCArg beginRequestAIGCArg = (MJCamSessionCallback$MJCamSessionCallbackArg.BeginRequestAIGCArg) obj;
        a0 a0Var = this.f29469a;
        if (a0Var == null || beginRequestAIGCArg == null) {
            return;
        }
        ((jr0.m) a0Var).a(beginRequestAIGCArg.params);
    }
}
