package com.tencent.mm.plugin.appbrand.task;

import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import com.tencent.mm.ui.MMActivity;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/task/o1;", "Lcom/tencent/mm/plugin/appbrand/ipc/v;", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessRequest;", "request", "Loh5/f0;", "handleRequest", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final class o1 extends com.tencent.mm.plugin.appbrand.ipc.v {
    @Override // com.tencent.mm.plugin.appbrand.ipc.v
    public void handleRequest(AppBrandProxyUIProcessTask$ProcessRequest appBrandProxyUIProcessTask$ProcessRequest) {
        try {
            LaunchInBackgroundGuard$StartActivityRequest launchInBackgroundGuard$StartActivityRequest = appBrandProxyUIProcessTask$ProcessRequest instanceof LaunchInBackgroundGuard$StartActivityRequest ? (LaunchInBackgroundGuard$StartActivityRequest) appBrandProxyUIProcessTask$ProcessRequest : null;
            if (launchInBackgroundGuard$StartActivityRequest != null) {
                di5.l lVar = (di5.l) p1.f83915a.remove(Integer.valueOf(launchInBackgroundGuard$StartActivityRequest.getHash()));
                if (lVar == null) {
                    return;
                }
                MMActivity activityContext = getActivityContext();
                kotlin.jvm.internal.o.f(activityContext, "getActivityContext(...)");
                lVar.invoke(activityContext);
            }
        } finally {
            finishProcess(null);
        }
    }
}
