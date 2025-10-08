package nu1;

import com.tencent.mm.autogen.mmdata.rpt.EmoticonStoreActionStruct;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.n0;

/* loaded from: classes10.dex */
public final class i {
    public i(kotlin.jvm.internal.i iVar) {
    }

    public final void a(EmoticonStoreActionStruct actionReport, List dataList) {
        o.g(actionReport, "actionReport");
        o.g(dataList, "dataList");
        String strE0 = n0.e0(dataList, "#", null, null, 0, null, g.f314732d, 30, null);
        String strE02 = n0.e0(dataList, "#", null, null, 0, null, c.f314728d, 30, null);
        String strE03 = n0.e0(dataList, "#", null, null, 0, null, b.f314727d, 30, null);
        String strE04 = n0.e0(dataList, "#", null, null, 0, null, d.f314729d, 30, null);
        String strE05 = n0.e0(dataList, "#", null, null, 0, null, f.f314731d, 30, null);
        String strE06 = n0.e0(dataList, "#", null, null, 0, null, e.f314730d, 30, null);
        String strE07 = n0.e0(dataList, "#", null, null, 0, null, h.f314733d, 30, null);
        actionReport.u(strE0);
        actionReport.q(strE02);
        actionReport.p(strE03);
        actionReport.r(strE04);
        actionReport.t(strE05);
        actionReport.s(strE06);
        actionReport.v(strE07);
    }
}
