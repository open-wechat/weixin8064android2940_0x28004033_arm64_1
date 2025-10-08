package com.tencent.maas.camstudio;

import com.tencent.maas.camstudio.MJCamSessionCallback$MJCamSessionCallbackArg;
import s65.a1;

/* loaded from: classes15.dex */
public class o0 extends MJCamSessionCallback$BaseCallback {

    /* renamed from: a */
    public final e0 f29482a;

    public o0(MJCamSession mJCamSession, e0 e0Var, boolean z16) {
        super(mJCamSession, z16);
        this.f29482a = e0Var;
    }

    @Override // com.tencent.maas.camstudio.MJCamSessionCallback$BaseCallback
    public void onInvoke(MJCamSession mJCamSession, Object obj) {
        MJCamSessionCallback$MJCamSessionCallbackArg.ProgressArg progressArg = (MJCamSessionCallback$MJCamSessionCallbackArg.ProgressArg) obj;
        e0 e0Var = this.f29482a;
        if (e0Var == null || progressArg == null) {
            return;
        }
        a1.f(new hr0.n0(((hr0.o0) e0Var).f264477a, progressArg.progress));
    }

    public o0(MJCamoSession mJCamoSession, e0 e0Var, boolean z16) {
        super(mJCamoSession, z16);
        this.f29482a = e0Var;
    }

    @Override // com.tencent.maas.camstudio.MJCamSessionCallback$BaseCallback
    public void onInvoke(MJCamoSession mJCamoSession, Object obj) {
        MJCamSessionCallback$MJCamSessionCallbackArg.ProgressArg progressArg = (MJCamSessionCallback$MJCamSessionCallbackArg.ProgressArg) obj;
        e0 e0Var = this.f29482a;
        if (e0Var == null || progressArg == null) {
            return;
        }
        a1.f(new hr0.n0(((hr0.o0) e0Var).f264477a, progressArg.progress));
    }
}
