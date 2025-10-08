package r11;

import com.tencent.mm.plugin.appbrand.AppBrandRuntimeSuspendingWatchDog$watch$1;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class d implements o0.a {
    public d(e eVar) {
    }

    @Override // o0.a
    public Object apply(Object obj) {
        m2.j("MicroMsg.AppBrandRuntimeSuspendingWatchDog", "onRunningStateSuspendTimeout, runtime(" + ((AppBrandRuntimeSuspendingWatchDog$watch$1) ((g) obj)).f70536h.f70470m + ')', null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1761, 1);
        return null;
    }
}
