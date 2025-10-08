package com.tencent.mm.pluginsdk.model;

import android.content.Context;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.autogen.mmdata.rpt.XFilesActionNewStruct;

/* loaded from: classes6.dex */
public final class e3 {
    public static final void a(String str, String str2, String str3, long j16, int i16) {
        long j17 = g3.p(com.tencent.mm.sdk.platformtools.a3.f181960a) ? 1L : 2L;
        XFilesActionNewStruct xFilesActionNewStruct = new XFilesActionNewStruct();
        xFilesActionNewStruct.f60176g = j16;
        xFilesActionNewStruct.f60173d = xFilesActionNewStruct.b("ContextId", str, true);
        if (str2 == null) {
            str2 = "";
        }
        xFilesActionNewStruct.f60175f = xFilesActionNewStruct.b("FileFormat", str2, true);
        if (str3 == null) {
            str3 = "";
        }
        xFilesActionNewStruct.f60174e = xFilesActionNewStruct.b("FileId", str3, true);
        xFilesActionNewStruct.f60177h = j17;
        xFilesActionNewStruct.f60178i = i16;
        xFilesActionNewStruct.k();
        String strN = xFilesActionNewStruct.n();
        kotlin.jvm.internal.o.f(strN, "toShowString(...)");
        com.tencent.mm.sdk.platformtools.m2.j("QQBrowseEntranceReporterReporter", "report%s %s", 25696, wk5.i0.r(strN, APLogFileUtil.SEPARATOR_LINE, " ", false));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(String str, String str2, String str3, long j16, Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        a(str, str2, str3, j16, context instanceof com.tencent.mm.pluginsdk.ui.tools.n3 ? ((com.tencent.mm.pluginsdk.ui.tools.n3) context).b5().a() : 0);
    }
}
