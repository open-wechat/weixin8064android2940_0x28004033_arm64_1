package gx3;

import com.tencent.mm.autogen.mmdata.rpt.WCMomentsStarActionReporterLogIDStruct;
import com.tencent.mm.plugin.sns.model.s5;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.z1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.sdk.platformtools.m2;
import pw3.c1;
import pw3.d1;
import wq4.fy5;

/* loaded from: classes4.dex */
public final class x0 {

    /* renamed from: a, reason: collision with root package name */
    public static final x0 f256933a = new x0();

    /* renamed from: b, reason: collision with root package name */
    public static int f256934b;

    public final void a(int i16, int i17, SnsInfo snsInfo) {
        int i18;
        SnsMethodCalculate.markStartTimeMs("doReport", "com.tencent.mm.plugin.sns.report.SnsStarActionReporter");
        kotlin.jvm.internal.o.g(snsInfo, "snsInfo");
        String strT0 = pw3.x0.t0(snsInfo.field_snsId);
        m2.j("MicroMsg.SnsStarActionReporter", "doReport >> " + i16 + ", " + strT0, null);
        SnsObject snsObjectE = s5.e(snsInfo);
        kotlin.jvm.internal.o.f(snsObjectE, "getMergeSnsObject(...)");
        WCMomentsStarActionReporterLogIDStruct wCMomentsStarActionReporterLogIDStruct = new WCMomentsStarActionReporterLogIDStruct();
        wCMomentsStarActionReporterLogIDStruct.f59150d = (long) i16;
        wCMomentsStarActionReporterLogIDStruct.f59151e = i17;
        int i19 = 1;
        wCMomentsStarActionReporterLogIDStruct.f59153g = wCMomentsStarActionReporterLogIDStruct.b("feedID", strT0, true);
        wCMomentsStarActionReporterLogIDStruct.f59156j = snsInfo.getCreateTime();
        wCMomentsStarActionReporterLogIDStruct.f59152f = f256934b;
        wCMomentsStarActionReporterLogIDStruct.f59155i = snsObjectE.CommentCount;
        wCMomentsStarActionReporterLogIDStruct.f59154h = snsObjectE.LikeCount;
        c1 c1Var = d1.f331405a;
        if (c1Var.e(snsObjectE)) {
            wCMomentsStarActionReporterLogIDStruct.f59158l = 2L;
        } else if (c1Var.c(snsObjectE)) {
            wCMomentsStarActionReporterLogIDStruct.f59158l = 3L;
        } else if (s5.i(snsInfo.getLocalPrivate(), true)) {
            wCMomentsStarActionReporterLogIDStruct.f59158l = 4L;
        } else {
            wCMomentsStarActionReporterLogIDStruct.f59158l = 1L;
        }
        String userName = snsInfo.getUserName();
        kotlin.jvm.internal.o.f(userName, "getUserName(...)");
        SnsMethodCalculate.markStartTimeMs("getVisibleType", "com.tencent.mm.plugin.sns.report.SnsStarActionReporter");
        fy5 fy5VarG1 = cw3.q0.c() != null ? ((z1) cw3.q0.c()).g1(userName) : null;
        if (fy5VarG1 == null) {
            m2.e("MicroMsg.SnsStarActionReporter", "userinfo is null", null);
            SnsMethodCalculate.markEndTimeMs("getVisibleType", "com.tencent.mm.plugin.sns.report.SnsStarActionReporter");
            i18 = -1;
        } else {
            int i26 = fy5VarG1.f399503g;
            int i27 = fy5VarG1.f399504h;
            if (i27 == 4320 && (i26 & 4096) > 0) {
                i19 = 2;
            } else if (i27 == 72 && (i26 & 4096) > 0) {
                i19 = 4;
            } else if (i27 == 720 && (i26 & 4096) > 0) {
                i19 = 3;
            }
            SnsMethodCalculate.markEndTimeMs("getVisibleType", "com.tencent.mm.plugin.sns.report.SnsStarActionReporter");
            i18 = i19;
        }
        wCMomentsStarActionReporterLogIDStruct.f59157k = i18;
        wCMomentsStarActionReporterLogIDStruct.k();
        SnsMethodCalculate.markEndTimeMs("doReport", "com.tencent.mm.plugin.sns.report.SnsStarActionReporter");
    }
}
