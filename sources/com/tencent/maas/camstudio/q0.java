package com.tencent.maas.camstudio;

import com.tencent.maas.camstudio.MJCamSessionCallback$MJCamSessionCallbackArg;

/* loaded from: classes15.dex */
public class q0 extends MJCamSessionCallback$BaseCallback {

    /* renamed from: a */
    public final g0 f29488a;

    public q0(MJCamSession mJCamSession, g0 g0Var) {
        super(mJCamSession);
        this.f29488a = g0Var;
    }

    @Override // com.tencent.maas.camstudio.MJCamSessionCallback$BaseCallback
    public void onInvoke(MJCamSession mJCamSession, Object obj) {
        MJCamSessionCallback$MJCamSessionCallbackArg.SaveAIGCCraftCompleteArg saveAIGCCraftCompleteArg = (MJCamSessionCallback$MJCamSessionCallbackArg.SaveAIGCCraftCompleteArg) obj;
        g0 g0Var = this.f29488a;
        if (g0Var == null || saveAIGCCraftCompleteArg == null) {
            return;
        }
        ((ar0.l) g0Var).a(saveAIGCCraftCompleteArg.asyncAIGCInfo, saveAIGCCraftCompleteArg.mjError);
    }

    public q0(MJCamoSession mJCamoSession, g0 g0Var) {
        super(mJCamoSession);
        this.f29488a = g0Var;
    }

    @Override // com.tencent.maas.camstudio.MJCamSessionCallback$BaseCallback
    public void onInvoke(MJCamoSession mJCamoSession, Object obj) {
        MJCamSessionCallback$MJCamSessionCallbackArg.SaveAIGCCraftCompleteArg saveAIGCCraftCompleteArg = (MJCamSessionCallback$MJCamSessionCallbackArg.SaveAIGCCraftCompleteArg) obj;
        g0 g0Var = this.f29488a;
        if (g0Var == null || saveAIGCCraftCompleteArg == null) {
            return;
        }
        ((ar0.l) g0Var).a(saveAIGCCraftCompleteArg.asyncAIGCInfo, saveAIGCCraftCompleteArg.mjError);
    }
}
