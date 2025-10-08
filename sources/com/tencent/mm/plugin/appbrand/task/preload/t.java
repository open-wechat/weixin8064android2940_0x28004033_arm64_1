package com.tencent.mm.plugin.appbrand.task.preload;

import android.content.Intent;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.plugin.appbrand.task.AppBrandTaskPreloadReceiver;

@ve0.a
/* loaded from: classes8.dex */
public class t implements com.tencent.mm.ipcinvoker.i<Intent, IPCVoid> {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        AppBrandTaskPreloadReceiver.a("PreloadIPCTaskImpl", (Intent) obj);
        rVar.a(IPCVoid.f64407d);
    }
}
