package com.tencent.mm.plugin.appbrand.jsapi.auth;

import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.ui.MMActivity;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/auth/d2;", "Lcom/tencent/mm/plugin/appbrand/ipc/v;", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessRequest;", "request", "Loh5/f0;", "handleRequest", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class d2 extends com.tencent.mm.plugin.appbrand.ipc.v {
    @Override // com.tencent.mm.plugin.appbrand.ipc.v
    public void handleRequest(AppBrandProxyUIProcessTask$ProcessRequest appBrandProxyUIProcessTask$ProcessRequest) {
        if (!(appBrandProxyUIProcessTask$ProcessRequest instanceof JsApiGetPhoneNumberForFakeNative$GetPhoneNumRequest)) {
            finishProcess(new JsApiGetPhoneNumberForFakeNative$GetPhoneNumResponse("", -1, "unknown request"));
            return;
        }
        i90.n0 n0Var = (i90.n0) bv4.n0.c(i90.n0.class);
        MMActivity activityContext = getActivityContext();
        kotlin.jvm.internal.o.f(activityContext, "getActivityContext(...)");
        i90.b bVar = new i90.b();
        JsApiGetPhoneNumberForFakeNative$GetPhoneNumRequest jsApiGetPhoneNumberForFakeNative$GetPhoneNumRequest = (JsApiGetPhoneNumberForFakeNative$GetPhoneNumRequest) appBrandProxyUIProcessTask$ProcessRequest;
        bVar.f268493a = jsApiGetPhoneNumberForFakeNative$GetPhoneNumRequest.getBusinessId();
        String displayName = jsApiGetPhoneNumberForFakeNative$GetPhoneNumRequest.getDisplayName();
        kotlin.jvm.internal.o.g(displayName, "<set-?>");
        bVar.f268494b = displayName;
        String string = getString(R.string.meh);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        bVar.f268495c = string;
        String usageDescription = jsApiGetPhoneNumberForFakeNative$GetPhoneNumRequest.getUsageDescription();
        kotlin.jvm.internal.o.g(usageDescription, "<set-?>");
        bVar.f268496d = usageDescription;
        bVar.f268497e = new b2(appBrandProxyUIProcessTask$ProcessRequest);
        c2 c2Var = new c2(this);
        ((h90.a) n0Var).getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ApplyForPhoneNumberUtil", "requestTicket: " + bVar, null);
        us4.i.d(new LifecycleScope("MicroMsg.ApplyForPhoneNumberUtil", activityContext, 0, 4, null), null, new lp3.a(c2Var, activityContext, bVar, null), 1, null);
    }
}
