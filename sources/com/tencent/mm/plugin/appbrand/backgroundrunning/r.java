package com.tencent.mm.plugin.appbrand.backgroundrunning;

import com.tencent.mm.plugin.appbrand.jsapi.EventLocationBackgroundStateChanged;

/* loaded from: classes8.dex */
final class r implements com.tencent.mm.ipcinvoker.j {
    private r() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        AppBrandBackgroundRunningMonitor$NotifyLocationBackgroundChanged appBrandBackgroundRunningMonitor$NotifyLocationBackgroundChanged = (AppBrandBackgroundRunningMonitor$NotifyLocationBackgroundChanged) obj;
        if (appBrandBackgroundRunningMonitor$NotifyLocationBackgroundChanged != null) {
            com.tencent.mm.plugin.appbrand.ipc.i0 i0Var = t.f72575a;
            com.tencent.mm.plugin.appbrand.ipc.j0.b(appBrandBackgroundRunningMonitor$NotifyLocationBackgroundChanged.f72513d, new EventLocationBackgroundStateChanged(appBrandBackgroundRunningMonitor$NotifyLocationBackgroundChanged.f72514e));
        }
    }
}
