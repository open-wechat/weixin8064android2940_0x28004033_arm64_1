package com.tencent.mm.plugin.appbrand.backgroundrunning;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class q implements com.tencent.mm.plugin.appbrand.ipc.i0 {
    @Override // com.tencent.mm.plugin.appbrand.ipc.i0
    public void a(Object obj) {
        if (obj instanceof MMBackgroundRunningOperationParcel) {
            MMBackgroundRunningOperationParcel mMBackgroundRunningOperationParcel = (MMBackgroundRunningOperationParcel) obj;
            m2.j("MicroMsg.AppBrandBackgroundRunningMonitor", "app received data, operation:%s", mMBackgroundRunningOperationParcel);
            if (bv4.n0.c(v0.class) != null) {
                ((k) ((v0) bv4.n0.c(v0.class))).da(mMBackgroundRunningOperationParcel);
            }
        }
    }
}
