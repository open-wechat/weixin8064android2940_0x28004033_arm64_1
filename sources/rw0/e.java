package rw0;

import com.tencent.mm.msgsubscription.report.SubscribeMsgReporter$SubscribeMsgSettingReportInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.n0;
import ql3.f;

/* loaded from: classes9.dex */
public final class e {

    /* renamed from: a */
    public static final e f350287a = new e();

    /* renamed from: b */
    public static final List f350288b = new ArrayList();

    /* renamed from: c */
    public static List f350289c = new ArrayList();

    /* renamed from: d */
    public static int f350290d;

    public static final void a(int i16, c reportInfo, int i17, int i18, String str) {
        o.g(reportInfo, "reportInfo");
        m2.j("MicroMsg.SubscribeMsgReporter", "reportFooterRejectMsgOp opType: %s, username: %s, jumpType: %s, jumpInfo: %s businessType: " + i17 + " containerType: " + i18 + ' ', Integer.valueOf(i16), reportInfo.f350269a, Integer.valueOf(reportInfo.f350275g), reportInfo.f350276h);
        f fVar = f.INSTANCE;
        Object[] objArr = new Object[23];
        objArr[0] = reportInfo.f350269a;
        objArr[1] = reportInfo.f350271c;
        objArr[2] = Integer.valueOf(reportInfo.f350272d);
        objArr[3] = reportInfo.f350273e;
        objArr[4] = reportInfo.f350274f;
        objArr[5] = Integer.valueOf(i16);
        objArr[6] = Long.valueOf(System.currentTimeMillis());
        objArr[7] = Integer.valueOf(reportInfo.f350275g);
        objArr[8] = reportInfo.f350276h;
        objArr[9] = Integer.valueOf(reportInfo.f350270b);
        objArr[10] = Integer.valueOf(i17);
        objArr[11] = Integer.valueOf(i18);
        objArr[12] = Integer.valueOf(reportInfo.f350277i);
        objArr[13] = Integer.valueOf(reportInfo.f350278j);
        objArr[14] = Integer.valueOf(reportInfo.f350279k);
        objArr[15] = reportInfo.f350280l;
        objArr[16] = Integer.valueOf(reportInfo.f350281m);
        objArr[17] = reportInfo.f350283o;
        objArr[18] = reportInfo.f350282n;
        objArr[19] = str;
        objArr[20] = i16 == 17 ? reportInfo.f350284p : null;
        objArr[21] = reportInfo.f350285q;
        objArr[22] = Integer.valueOf(reportInfo.f350286r);
        fVar.c(21811, objArr);
    }

    public static final void b(int i16, c reportInfo, int i17, String str) {
        o.g(reportInfo, "reportInfo");
        m2.j("MicroMsg.SubscribeMsgReporter", "reportNewBizTypeMsgOp opType: %s, username: %s, jumpType: %s, jumpInfo: %s businessType: " + i17, Integer.valueOf(i16), reportInfo.f350269a, Integer.valueOf(reportInfo.f350275g), reportInfo.f350276h);
        f fVar = f.INSTANCE;
        Object[] objArr = new Object[23];
        objArr[0] = reportInfo.f350269a;
        objArr[1] = reportInfo.f350271c;
        objArr[2] = Integer.valueOf(reportInfo.f350272d);
        objArr[3] = reportInfo.f350273e;
        objArr[4] = reportInfo.f350274f;
        objArr[5] = Integer.valueOf(i16);
        objArr[6] = Long.valueOf(System.currentTimeMillis());
        objArr[7] = Integer.valueOf(reportInfo.f350275g);
        objArr[8] = reportInfo.f350276h;
        objArr[9] = Integer.valueOf(reportInfo.f350270b);
        objArr[10] = Integer.valueOf(i17);
        objArr[11] = 0;
        objArr[12] = Integer.valueOf(reportInfo.f350277i);
        objArr[13] = Integer.valueOf(reportInfo.f350278j);
        objArr[14] = Integer.valueOf(reportInfo.f350279k);
        objArr[15] = reportInfo.f350280l;
        objArr[16] = Integer.valueOf(reportInfo.f350281m);
        objArr[17] = reportInfo.f350283o;
        objArr[18] = reportInfo.f350282n;
        objArr[19] = str;
        objArr[20] = i16 == 17 ? reportInfo.f350284p : null;
        objArr[21] = reportInfo.f350285q;
        objArr[22] = Integer.valueOf(reportInfo.f350286r);
        fVar.c(21811, objArr);
    }

    public static final void d(int i16, SubscribeMsgReporter$SubscribeMsgSettingReportInfo reportInfo) {
        o.g(reportInfo, "reportInfo");
        f.INSTANCE.c(21814, reportInfo.f67720e, Long.valueOf(reportInfo.f67721f), Integer.valueOf(i16), Long.valueOf(System.currentTimeMillis()), Integer.valueOf(reportInfo.f67722g ? 1 : 0), Integer.valueOf(reportInfo.f67723h), n0.e0(reportInfo.f67724i, "#", null, null, 0, null, null, 62, null), n0.e0(reportInfo.f67727o, "#", null, null, 0, null, null, 62, null), n0.e0(reportInfo.f67726n, "#", null, null, 0, null, null, 62, null), n0.e0(reportInfo.f67725m, "#", null, null, 0, null, null, 62, null), n0.e0(reportInfo.f67728p, "#", null, null, 0, null, null, 62, null), Integer.valueOf(reportInfo.f67719d));
    }

    public final void c(int i16, b reportInfo) {
        o.g(reportInfo, "reportInfo");
        if (i16 != 5) {
            f.INSTANCE.c(21802, reportInfo.f350263a, reportInfo.f350265c, Integer.valueOf(i16), Long.valueOf(System.currentTimeMillis()), n0.e0(reportInfo.f350266d, "#", null, null, 0, null, null, 62, null), n0.e0(reportInfo.f350267e, "#", null, null, 0, null, null, 62, null), Integer.valueOf(reportInfo.f350268f), reportInfo.f350264b, 1);
        } else {
            f.INSTANCE.c(21802, reportInfo.f350263a, reportInfo.f350265c, Integer.valueOf(i16), Long.valueOf(System.currentTimeMillis()), "", "", 0, reportInfo.f350264b);
        }
    }

    public final void e(String bizUsername, int i16, String templateId, int i17, String templateName, int i18) {
        o.g(bizUsername, "bizUsername");
        o.g(templateId, "templateId");
        o.g(templateName, "templateName");
        f.INSTANCE.c(17638, bizUsername, Integer.valueOf(i16), templateId, Integer.valueOf(i17), templateName, Integer.valueOf(i18));
    }
}
