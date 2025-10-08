package gx3;

import com.tencent.mm.autogen.mmdata.rpt.WCMomentsMenuActionReportStruct;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.g1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class v0 {

    /* renamed from: a, reason: collision with root package name */
    public static final v0 f256925a = new v0();

    /* renamed from: b, reason: collision with root package name */
    public static int f256926b;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f256927c;

    /* renamed from: d, reason: collision with root package name */
    public static boolean f256928d;

    public final void a(int i16, String snsLocalId, int i17, String commentator) {
        SnsMethodCalculate.markStartTimeMs("reportAction", "com.tencent.mm.plugin.sns.report.SnsMenuActionReporter");
        kotlin.jvm.internal.o.g(snsLocalId, "snsLocalId");
        kotlin.jvm.internal.o.g(commentator, "commentator");
        f256928d = false;
        SnsInfo snsInfoB = g1.b(snsLocalId);
        if (snsInfoB == null) {
            SnsMethodCalculate.markEndTimeMs("reportAction", "com.tencent.mm.plugin.sns.report.SnsMenuActionReporter");
            return;
        }
        String strT0 = pw3.x0.t0(snsInfoB.field_snsId);
        m2.j("MicroMsg.SnsMenuActionReporter", "reportAction " + strT0 + ", " + i16 + ' ' + i17, null);
        if (i17 == 1 && i16 == 10) {
            i16 = f256927c ? 11 : 10;
        }
        try {
            lf0.g gVar = new lf0.g();
            gVar.o("contenttype", i17);
            gVar.o("sendtype", snsInfoB.field_type);
            gVar.h("feedid", strT0);
            gVar.h("feedUsername", snsInfoB.getUserName());
            gVar.h("commentator", commentator);
            WCMomentsMenuActionReportStruct wCMomentsMenuActionReportStruct = new WCMomentsMenuActionReportStruct();
            wCMomentsMenuActionReportStruct.f59145f = i16;
            wCMomentsMenuActionReportStruct.f59143d = f256926b;
            String string = gVar.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            wCMomentsMenuActionReportStruct.f59144e = wCMomentsMenuActionReportStruct.b("snsinfo_", wk5.i0.r(string, ",", ";", false), true);
            wCMomentsMenuActionReportStruct.k();
        } catch (lf0.f e16) {
            m2.e("MicroMsg.SnsMenuActionReporter", "reportAction error " + e16, null);
        }
        SnsMethodCalculate.markEndTimeMs("reportAction", "com.tencent.mm.plugin.sns.report.SnsMenuActionReporter");
    }
}
