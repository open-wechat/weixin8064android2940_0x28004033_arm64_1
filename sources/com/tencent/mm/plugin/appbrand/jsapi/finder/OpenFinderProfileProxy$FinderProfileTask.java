package com.tencent.mm.plugin.appbrand.jsapi.finder;

import android.content.Intent;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import com.tencent.mm.ui.MMActivity;
import kotlin.Metadata;
import pp2.f5;

@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\b\u0010\tJ\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0014J\b\u0010\u0007\u001a\u00020\u0005H\u0007\u00a8\u0006\n"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/finder/OpenFinderProfileProxy$FinderProfileTask", "Lcom/tencent/mm/plugin/appbrand/ipc/v;", "Landroidx/lifecycle/x;", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessRequest;", "request", "Loh5/f0;", "handleRequest", "onActivityStopped", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
final class OpenFinderProfileProxy$FinderProfileTask extends com.tencent.mm.plugin.appbrand.ipc.v implements androidx.lifecycle.x {
    @Override // com.tencent.mm.plugin.appbrand.ipc.v
    public void handleRequest(AppBrandProxyUIProcessTask$ProcessRequest appBrandProxyUIProcessTask$ProcessRequest) {
        Intent intent;
        androidx.lifecycle.o lifecycle;
        OpenFinderProfileProxy$FinderProfileRequest openFinderProfileProxy$FinderProfileRequest = appBrandProxyUIProcessTask$ProcessRequest instanceof OpenFinderProfileProxy$FinderProfileRequest ? (OpenFinderProfileProxy$FinderProfileRequest) appBrandProxyUIProcessTask$ProcessRequest : null;
        if (openFinderProfileProxy$FinderProfileRequest == null || (intent = openFinderProfileProxy$FinderProfileRequest.getIntent()) == null) {
            finishProcess(null);
            return;
        }
        ((f5) bv4.n0.c(f5.class)).getClass();
        b32.a1 a1Var = b32.a1.f11528a;
        MMActivity activityContext = getActivityContext();
        kotlin.jvm.internal.o.f(activityContext, "getActivityContext(...)");
        a1Var.t(activityContext, intent);
        MMActivity activityContext2 = getActivityContext();
        if (activityContext2 == null || (lifecycle = activityContext2.getLifecycle()) == null) {
            return;
        }
        lifecycle.a(this);
    }

    @androidx.lifecycle.l0(androidx.lifecycle.m.ON_STOP)
    public final void onActivityStopped() {
        finishProcess(null);
    }
}
