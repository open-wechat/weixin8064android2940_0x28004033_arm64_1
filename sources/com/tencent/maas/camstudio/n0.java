package com.tencent.maas.camstudio;

import com.tencent.maas.camstudio.MJCamSessionCallback$MJCamSessionCallbackArg;

/* loaded from: classes15.dex */
public class n0 extends MJCamSessionCallback$BaseCallback {

    /* renamed from: a */
    public final d0 f29476a;

    public n0(MJCamSession mJCamSession, d0 d0Var, boolean z16) {
        super(mJCamSession, z16);
        this.f29476a = d0Var;
    }

    @Override // com.tencent.maas.camstudio.MJCamSessionCallback$BaseCallback
    public void onInvoke(MJCamSession mJCamSession, Object obj) {
        MJCamSessionCallback$MJCamSessionCallbackArg.GestureEventArg gestureEventArg = (MJCamSessionCallback$MJCamSessionCallbackArg.GestureEventArg) obj;
        d0 d0Var = this.f29476a;
        if (d0Var == null || gestureEventArg == null) {
            return;
        }
        ((kr0.k) d0Var).a(gestureEventArg.gestureEvent);
    }

    public n0(MJCamoSession mJCamoSession, d0 d0Var, boolean z16) {
        super(mJCamoSession, z16);
        this.f29476a = d0Var;
    }

    @Override // com.tencent.maas.camstudio.MJCamSessionCallback$BaseCallback
    public void onInvoke(MJCamoSession mJCamoSession, Object obj) {
        MJCamSessionCallback$MJCamSessionCallbackArg.GestureEventArg gestureEventArg = (MJCamSessionCallback$MJCamSessionCallbackArg.GestureEventArg) obj;
        d0 d0Var = this.f29476a;
        if (d0Var == null || gestureEventArg == null) {
            return;
        }
        ((kr0.k) d0Var).a(gestureEventArg.gestureEvent);
    }
}
