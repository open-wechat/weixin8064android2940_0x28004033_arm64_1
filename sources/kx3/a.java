package kx3;

import com.tencent.mm.autogen.mmdata.rpt.SnsActivityPostActionReportStruct;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import pw3.x0;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f294491a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static boolean f294492b;

    public final void a(int i16) {
        SnsMethodCalculate.markStartTimeMs("report", "com.tencent.mm.plugin.sns.spring.SnsActivityPostAction31314Reporter");
        SnsActivityPostActionReportStruct snsActivityPostActionReportStruct = new SnsActivityPostActionReportStruct();
        snsActivityPostActionReportStruct.f57515d = i16;
        if (i16 == 3 || i16 == 5) {
            snsActivityPostActionReportStruct.f57516e = snsActivityPostActionReportStruct.b("sessionid", x0.l(), true);
        }
        snsActivityPostActionReportStruct.k();
        SnsMethodCalculate.markEndTimeMs("report", "com.tencent.mm.plugin.sns.spring.SnsActivityPostAction31314Reporter");
    }
}
