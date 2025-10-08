package com.tencent.mm.plugin.appbrand.jsapi.finder;

import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import kotlin.Metadata;
import kotlinx.coroutines.h2;
import wq4.vi2;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014\u00a8\u0006\b"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/finder/JsApiNavigateToMiniProgramForFinderProductShare$NotifyClickTask", "Lcom/tencent/mm/plugin/appbrand/ipc/v;", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessRequest;", "request", "Loh5/f0;", "handleRequest", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final class JsApiNavigateToMiniProgramForFinderProductShare$NotifyClickTask extends com.tencent.mm.plugin.appbrand.ipc.v {
    @Override // com.tencent.mm.plugin.appbrand.ipc.v
    public void handleRequest(AppBrandProxyUIProcessTask$ProcessRequest appBrandProxyUIProcessTask$ProcessRequest) {
        vi2 productShareObject;
        JsApiNavigateToMiniProgramForFinderProductShare$NotifyClickRequest jsApiNavigateToMiniProgramForFinderProductShare$NotifyClickRequest = appBrandProxyUIProcessTask$ProcessRequest instanceof JsApiNavigateToMiniProgramForFinderProductShare$NotifyClickRequest ? (JsApiNavigateToMiniProgramForFinderProductShare$NotifyClickRequest) appBrandProxyUIProcessTask$ProcessRequest : null;
        if (jsApiNavigateToMiniProgramForFinderProductShare$NotifyClickRequest == null || (productShareObject = jsApiNavigateToMiniProgramForFinderProductShare$NotifyClickRequest.getProductShareObject()) == null) {
            finishProcess(null);
        } else {
            kotlinx.coroutines.l.d(h2.f293122d, null, null, new z(this, productShareObject, null), 3, null);
            getActivityContext().getLifecycle().a(new androidx.lifecycle.x() { // from class: com.tencent.mm.plugin.appbrand.jsapi.finder.JsApiNavigateToMiniProgramForFinderProductShare$NotifyClickTask$handleRequest$2
                @androidx.lifecycle.l0(androidx.lifecycle.m.ON_STOP)
                public final void onActivityStopped() {
                    JsApiNavigateToMiniProgramForFinderProductShare$NotifyClickTask jsApiNavigateToMiniProgramForFinderProductShare$NotifyClickTask = this.f76376d;
                    jsApiNavigateToMiniProgramForFinderProductShare$NotifyClickTask.getActivityContext().getLifecycle().c(this);
                    jsApiNavigateToMiniProgramForFinderProductShare$NotifyClickTask.finishProcess(null);
                }
            });
        }
    }
}
