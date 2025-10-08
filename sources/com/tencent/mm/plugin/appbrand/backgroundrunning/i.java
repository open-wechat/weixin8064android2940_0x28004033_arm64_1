package com.tencent.mm.plugin.appbrand.backgroundrunning;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class i implements com.tencent.mm.ipcinvoker.r {
    public i(k kVar) {
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        IPCBoolean iPCBoolean = (IPCBoolean) obj;
        if (iPCBoolean != null) {
            m2.j("MicroMsg.AppBrandBackgroundRunningManagerService", "sendOperation(appbrand process), result:%s", Boolean.valueOf(iPCBoolean.f64400d));
        }
    }
}
