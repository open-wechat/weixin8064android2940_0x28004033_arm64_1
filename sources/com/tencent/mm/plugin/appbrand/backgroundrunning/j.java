package com.tencent.mm.plugin.appbrand.backgroundrunning;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.sdk.platformtools.m2;

@ve0.a
/* loaded from: classes8.dex */
class j implements com.tencent.mm.ipcinvoker.j {
    private j() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        AppBrandBackgroundRunningOperationParcel appBrandBackgroundRunningOperationParcel = (AppBrandBackgroundRunningOperationParcel) obj;
        if (appBrandBackgroundRunningOperationParcel == null) {
            m2.s("MicroMsg.AppBrandBackgroundRunningManagerService", "sendOperation(MM process), data is null", null);
            rVar.a(new IPCBoolean(false));
        } else if (!bv4.n0.h(x0.class)) {
            rVar.a(new IPCBoolean(false));
        } else {
            ((b1) ((x0) bv4.n0.c(x0.class))).ga(appBrandBackgroundRunningOperationParcel);
            rVar.a(new IPCBoolean(true));
        }
    }
}
