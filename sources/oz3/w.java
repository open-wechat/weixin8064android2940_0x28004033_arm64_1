package oz3;

import com.tencent.mm.autogen.events.SnsSessionChangeEvent;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import dl.sw;
import rg0.j1;

/* loaded from: classes4.dex */
public final class w extends com.tencent.mm.sdk.event.n {
    public w() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5 = "callback";
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242SessionChangeListener");
        SnsSessionChangeEvent event = (SnsSessionChangeEvent) iEvent;
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242SessionChangeListener");
        kotlin.jvm.internal.o.g(event, "event");
        sw swVar = event.f52178g;
        if (swVar != null) {
            String str6 = swVar.f214129b;
            String str7 = swVar.f214128a;
            kotlin.jvm.internal.o.d(str7);
            SnsMethodCalculate.markStartTimeMs("isNewTimeLineActivity", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242SessionChangeListener");
            boolean zB = kotlin.jvm.internal.o.b("com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI", str7);
            SnsMethodCalculate.markEndTimeMs("isNewTimeLineActivity", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242SessionChangeListener");
            if (zB) {
                b0 b0Var = b0.f323496a;
                kotlin.jvm.internal.o.d(str6);
                SnsMethodCalculate.markStartTimeMs("markEnterTimeline", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil");
                if (str6.length() == 0) {
                    SnsMethodCalculate.markEndTimeMs("markEnterTimeline", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil");
                    str = "callback";
                } else {
                    StringBuilder sb6 = new StringBuilder("markEnterTimeline old:");
                    v vVar = b0.f323497b;
                    sb6.append(vVar != null ? vVar.a() : null);
                    sb6.append(" new:");
                    sb6.append(str6);
                    m2.j("MicroMsg.SnsReportUtil", sb6.toString(), null);
                    v vVar2 = b0.f323497b;
                    if (kotlin.jvm.internal.o.b(vVar2 != null ? vVar2.a() : null, str6)) {
                        str = "callback";
                        str3 = "markEnterTimeline";
                        str4 = "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil";
                    } else {
                        b0.f323500e.clear();
                        long jP = r4.E("mmkv_report_16242", j1.b().h(), 1).p("MicroMsg.SnsReportUtil", 0L);
                        if (jP <= 0) {
                            jP = l4.ic().m3(0L, 1, true);
                        }
                        str3 = "markEnterTimeline";
                        str4 = "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil";
                        str = "callback";
                        b0.f323497b = new v(str6, jP, 0, null, null, null, null, 124, null);
                    }
                    b0.f323499d = b0.f323497b;
                    SnsMethodCalculate.markEndTimeMs(str3, str4);
                }
            } else {
                str = "callback";
                SnsMethodCalculate.markStartTimeMs("isSnsWsFoldDetailUI", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242SessionChangeListener");
                boolean z16 = kotlin.jvm.internal.o.b("com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDetailUIV3", str7) || kotlin.jvm.internal.o.b("com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI", str7);
                SnsMethodCalculate.markEndTimeMs("isSnsWsFoldDetailUI", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242SessionChangeListener");
                if (z16) {
                    b0 b0Var2 = b0.f323496a;
                    kotlin.jvm.internal.o.d(str6);
                    SnsMethodCalculate.markStartTimeMs("markEnterWsDetail", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil");
                    if (str6.length() == 0) {
                        SnsMethodCalculate.markEndTimeMs("markEnterWsDetail", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil");
                    } else {
                        StringBuilder sb7 = new StringBuilder("markEnterWsDetail old:");
                        v vVar3 = b0.f323498c;
                        sb7.append(vVar3 != null ? vVar3.a() : null);
                        sb7.append(" new:");
                        sb7.append(str6);
                        m2.j("MicroMsg.SnsReportUtil", sb7.toString(), null);
                        v vVar4 = b0.f323498c;
                        if (kotlin.jvm.internal.o.b(vVar4 != null ? vVar4.a() : null, str6)) {
                            str2 = "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil";
                        } else {
                            str2 = "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil";
                            b0.f323498c = new v(str6, l4.ic().m3(0L, 1, true), 0, null, null, null, null, 124, null);
                        }
                        b0.f323499d = b0.f323498c;
                        SnsMethodCalculate.markEndTimeMs("markEnterWsDetail", str2);
                    }
                }
            }
            m2.j("MicroMsg.Report16242SessionChangeListener", "report16242SessionChangeListener callback, sessionId = " + str6 + ", sessionPageName = " + str7, null);
            str5 = str;
        }
        SnsMethodCalculate.markEndTimeMs(str5, "com.tencent.mm.plugin.sns.ui.improve.report.Report16242SessionChangeListener");
        SnsMethodCalculate.markEndTimeMs(str5, "com.tencent.mm.plugin.sns.ui.improve.report.Report16242SessionChangeListener");
        return false;
    }
}
