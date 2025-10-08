package com.tencent.mm.plugin.appbrand.floatball;

import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes8.dex */
final class s extends com.tencent.mm.plugin.appbrand.ipc.v {
    private s() {
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.v
    public void handleRequest(AppBrandProxyUIProcessTask$ProcessRequest appBrandProxyUIProcessTask$ProcessRequest) {
        if (appBrandProxyUIProcessTask$ProcessRequest instanceof AppBrandFloatBallPermissionHelper$CheckFloatBallPermissionRequest) {
            int i16 = ((AppBrandFloatBallPermissionHelper$CheckFloatBallPermissionRequest) appBrandProxyUIProcessTask$ProcessRequest).f73633d;
            MMActivity activityContext = getActivityContext();
            wt.i0 i0Var = (wt.i0) bv4.n0.c(wt.i0.class);
            r rVar = new r(this);
            ((vt.k0) i0Var).getClass();
            ji1.q.a(activityContext, i16, false, rVar, null);
        }
    }
}
