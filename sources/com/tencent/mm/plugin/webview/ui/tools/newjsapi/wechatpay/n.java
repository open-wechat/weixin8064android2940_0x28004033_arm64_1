package com.tencent.mm.plugin.webview.ui.tools.newjsapi.wechatpay;

import bv4.n0;
import com.tencent.kinda.gen.KindaGlobalReporter;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import mq4.p;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/wechatpay/n;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/wechatpay/JsApiReportCrossPlatformPayParameter;", "Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/wechatpay/JsApiReportCrossPlatformPayResponse;", "<init>", "()V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
final class n implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) {
        JsApiReportCrossPlatformPayParameter jsApiReportCrossPlatformPayParameter = (JsApiReportCrossPlatformPayParameter) obj;
        m2.j("MicroMsg.JsApiReportCrossPlatformPay", "ReportCrossPlatformPayTask data:" + jsApiReportCrossPlatformPayParameter, null);
        KindaGlobalReporter kindaGlobalReporterCreateReporter = KindaGlobalReporter.createReporter();
        if (kindaGlobalReporterCreateReporter == null) {
            m2.e("MicroMsg.JsApiReportCrossPlatformPay", "reporter is null", null);
            if (rVar != null) {
                rVar.a(new JsApiReportCrossPlatformPayResponse(""));
                return;
            }
            return;
        }
        String cppSessionId = kindaGlobalReporterCreateReporter.getCppSessionId();
        if (cppSessionId == null) {
            m2.e("MicroMsg.JsApiReportCrossPlatformPay", "reporter.cppSessionId is null", null);
            if (rVar != null) {
                rVar.a(new JsApiReportCrossPlatformPayResponse(""));
                return;
            }
            return;
        }
        if (jsApiReportCrossPlatformPayParameter == null) {
            m2.e("MicroMsg.JsApiReportCrossPlatformPay", "data is null", null);
            if (rVar != null) {
                rVar.a(new JsApiReportCrossPlatformPayResponse(cppSessionId));
                return;
            }
            return;
        }
        boolean zB = o.b(jsApiReportCrossPlatformPayParameter.f176478d, "stopListen");
        String str = jsApiReportCrossPlatformPayParameter.f176479e;
        if (zB) {
            m2.j("MicroMsg.JsApiReportCrossPlatformPay", "task stopListen: " + str, null);
            ((p) n0.c(p.class)).stopListen(str);
            return;
        }
        m2.j("MicroMsg.JsApiReportCrossPlatformPay", "task startListen: " + str, null);
        if (rVar != null) {
            rVar.a(new JsApiReportCrossPlatformPayResponse(cppSessionId));
        }
        ((p) n0.c(p.class)).startListen(str, new m(rVar));
    }
}
