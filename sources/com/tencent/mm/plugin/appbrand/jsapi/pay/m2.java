package com.tencent.mm.plugin.appbrand.jsapi.pay;

import com.tencent.kinda.gen.KindaGlobalReporter;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/pay/m2;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/plugin/appbrand/jsapi/pay/JsApiReportCrossPlatformPayParameter;", "Lcom/tencent/mm/plugin/appbrand/jsapi/pay/JsApiReportCrossPlatformPayResponse;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
final class m2 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        JsApiReportCrossPlatformPayParameter jsApiReportCrossPlatformPayParameter = (JsApiReportCrossPlatformPayParameter) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiReportCrossPlatformPay", "ReportCrossPlatformPayTask data:" + jsApiReportCrossPlatformPayParameter, null);
        KindaGlobalReporter kindaGlobalReporterCreateReporter = KindaGlobalReporter.createReporter();
        if (kindaGlobalReporterCreateReporter == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiReportCrossPlatformPay", "reporter is null", null);
            if (rVar != null) {
                rVar.a(new JsApiReportCrossPlatformPayResponse(""));
                return;
            }
            return;
        }
        String cppSessionId = kindaGlobalReporterCreateReporter.getCppSessionId();
        if (cppSessionId == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiReportCrossPlatformPay", "reporter.cppSessionId is null", null);
            if (rVar != null) {
                rVar.a(new JsApiReportCrossPlatformPayResponse(""));
                return;
            }
            return;
        }
        if (jsApiReportCrossPlatformPayParameter == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiReportCrossPlatformPay", "data is null", null);
            if (rVar != null) {
                rVar.a(new JsApiReportCrossPlatformPayResponse(cppSessionId));
                return;
            }
            return;
        }
        boolean zB = kotlin.jvm.internal.o.b(jsApiReportCrossPlatformPayParameter.f77679d, "stopListen");
        String str = jsApiReportCrossPlatformPayParameter.f77680e;
        if (zB) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiReportCrossPlatformPay", "task stopListen " + str, null);
            ((mq4.p) bv4.n0.c(mq4.p.class)).stopListen(str);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiReportCrossPlatformPay", "task startListen " + str, null);
        if (rVar != null) {
            rVar.a(new JsApiReportCrossPlatformPayResponse(cppSessionId));
        }
        ((mq4.p) bv4.n0.c(mq4.p.class)).startListen(str, new l2(rVar));
    }
}
