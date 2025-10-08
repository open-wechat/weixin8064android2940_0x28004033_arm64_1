package kz2;

import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.autogen.mmdata.rpt.ContactTagManagementReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import wk5.i0;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public static final l f294663a = new l();

    public static void a(l lVar, int i16, int i17, int i18, int i19, int i26, int i27, Object obj) {
        if ((i27 & 4) != 0) {
            i18 = 0;
        }
        if ((i27 & 8) != 0) {
            i19 = 0;
        }
        if ((i27 & 16) != 0) {
            i26 = 0;
        }
        lVar.getClass();
        ContactTagManagementReportStruct contactTagManagementReportStruct = new ContactTagManagementReportStruct();
        contactTagManagementReportStruct.f53018d = i16;
        contactTagManagementReportStruct.f53019e = i17;
        contactTagManagementReportStruct.f53020f = i18;
        contactTagManagementReportStruct.f53021g = i19;
        contactTagManagementReportStruct.f53022h = i26;
        contactTagManagementReportStruct.k();
        String strN = contactTagManagementReportStruct.n();
        kotlin.jvm.internal.o.f(strN, "toShowString(...)");
        m2.j("MicroMsg.LabelReporter", "report%s %s", 24176, i0.r(strN, APLogFileUtil.SEPARATOR_LINE, " ", false));
    }
}
