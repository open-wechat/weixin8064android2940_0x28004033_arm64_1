package com.tencent.mm.plugin.appbrand.jsapi.finder;

import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import kotlin.Metadata;
import org.json.JSONObject;
import pp2.f5;

@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\b\u0010\tJ\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0014J\b\u0010\u0007\u001a\u00020\u0005H\u0007\u00a8\u0006\n"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/finder/OpenFinderChattingUIProxy$FinderChattingUITask", "Lcom/tencent/mm/plugin/appbrand/ipc/v;", "Landroidx/lifecycle/x;", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessRequest;", "request", "Loh5/f0;", "handleRequest", "onActivityStopped", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
final class OpenFinderChattingUIProxy$FinderChattingUITask extends com.tencent.mm.plugin.appbrand.ipc.v implements androidx.lifecycle.x {
    @Override // com.tencent.mm.plugin.appbrand.ipc.v
    public void handleRequest(AppBrandProxyUIProcessTask$ProcessRequest appBrandProxyUIProcessTask$ProcessRequest) {
        Throwable th6;
        String strOptString;
        int iOptInt;
        MMActivity activityContext;
        androidx.lifecycle.o lifecycle;
        JSONObject jSONObject;
        kotlin.jvm.internal.o.e(appBrandProxyUIProcessTask$ProcessRequest, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.jsapi.finder.OpenFinderChattingUIProxy.OpenFinderChattingUIRequest");
        try {
            jSONObject = new JSONObject(((OpenFinderChattingUIProxy$OpenFinderChattingUIRequest) appBrandProxyUIProcessTask$ProcessRequest).getReqData());
            strOptString = jSONObject.optString("userName");
            kotlin.jvm.internal.o.f(strOptString, "optString(...)");
        } catch (Throwable th7) {
            th6 = th7;
            strOptString = "";
        }
        try {
            iOptInt = jSONObject.optInt("sourceType");
        } catch (Throwable th8) {
            th6 = th8;
            m2.n("OpenFinderChattingUIProxy", th6, "parse data failed", new Object[0]);
            iOptInt = -1;
            ((f5) bv4.n0.c(f5.class)).getClass();
            b32.a1 a1Var = b32.a1.f11528a;
            MMActivity activityContext2 = getActivityContext();
            kotlin.jvm.internal.o.f(activityContext2, "getActivityContext(...)");
            a1Var.j(activityContext2, strOptString, iOptInt);
            activityContext = getActivityContext();
            if (activityContext != null) {
                return;
            } else {
                return;
            }
        }
        ((f5) bv4.n0.c(f5.class)).getClass();
        b32.a1 a1Var2 = b32.a1.f11528a;
        MMActivity activityContext22 = getActivityContext();
        kotlin.jvm.internal.o.f(activityContext22, "getActivityContext(...)");
        a1Var2.j(activityContext22, strOptString, iOptInt);
        activityContext = getActivityContext();
        if (activityContext != null || (lifecycle = activityContext.getLifecycle()) == null) {
            return;
        }
        lifecycle.a(this);
    }

    @androidx.lifecycle.l0(androidx.lifecycle.m.ON_STOP)
    public final void onActivityStopped() {
        finishProcess(null);
    }
}
