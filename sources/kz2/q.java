package kz2;

import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.autogen.mmdata.rpt.MultiSelectContactsReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import wk5.i0;

/* loaded from: classes.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public static final q f294672a = new q();

    public final void a(int i16, int i17, int i18, int i19, String sessionId, String selectedContainerOp, int i26, int i27, int i28, int i29) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        kotlin.jvm.internal.o.g(selectedContainerOp, "selectedContainerOp");
        MultiSelectContactsReportStruct multiSelectContactsReportStruct = new MultiSelectContactsReportStruct();
        multiSelectContactsReportStruct.f56447d = i16;
        multiSelectContactsReportStruct.f56448e = i17;
        multiSelectContactsReportStruct.f56449f = i18;
        multiSelectContactsReportStruct.f56450g = i19;
        multiSelectContactsReportStruct.f56451h = multiSelectContactsReportStruct.b("friend_selector_page_sessionid", sessionId, true);
        multiSelectContactsReportStruct.f56452i = multiSelectContactsReportStruct.b("selected_container_op", i0.s(selectedContainerOp, ',', ' ', false, 4, null), true);
        multiSelectContactsReportStruct.f56453j = i26;
        multiSelectContactsReportStruct.f56454k = i27;
        multiSelectContactsReportStruct.f56455l = i28;
        multiSelectContactsReportStruct.f56456m = i29;
        multiSelectContactsReportStruct.k();
        String strN = multiSelectContactsReportStruct.n();
        kotlin.jvm.internal.o.f(strN, "toShowString(...)");
        m2.j("MicroMsg.SelectContactReporter", "report%s %s", 29308, i0.r(strN, APLogFileUtil.SEPARATOR_LINE, " ", false));
    }
}
