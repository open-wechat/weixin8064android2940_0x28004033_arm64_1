package kw;

import bv4.w;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.autogen.mmdata.rpt.XFileOtherAppActionStruct;
import com.tencent.mm.pluginsdk.model.e3;
import com.tencent.mm.sdk.platformtools.m2;
import lw.d0;
import lw.g0;
import lw.h0;
import lw.i0;

@cv4.b
/* loaded from: classes6.dex */
public class m extends w implements d0, h0, i0 {
    public void aa(String str, String str2, String str3, long j16, String str4, g0 g0Var) {
        e3.a(str, str2, str3, j16, g0Var == null ? 0 : g0Var.a());
    }

    public void da(int i16, int i17, String otherInfo, String fileExt) {
        kotlin.jvm.internal.o.g(otherInfo, "otherInfo");
        kotlin.jvm.internal.o.g(fileExt, "fileExt");
        XFileOtherAppActionStruct xFileOtherAppActionStruct = new XFileOtherAppActionStruct();
        xFileOtherAppActionStruct.f60169d = i16;
        xFileOtherAppActionStruct.f60172g = xFileOtherAppActionStruct.b("FileFormat", fileExt, true);
        xFileOtherAppActionStruct.f60170e = i17;
        xFileOtherAppActionStruct.f60171f = xFileOtherAppActionStruct.b("OtherInfo", otherInfo, true);
        xFileOtherAppActionStruct.k();
        String strN = xFileOtherAppActionStruct.n();
        kotlin.jvm.internal.o.f(strN, "toShowString(...)");
        m2.j("QQBrowseEntranceReporterReporter", "report%s %s", 27653, wk5.i0.r(strN, APLogFileUtil.SEPARATOR_LINE, " ", false));
    }
}
