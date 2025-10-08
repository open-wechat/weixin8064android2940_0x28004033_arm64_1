package fk2;

import java.util.LinkedList;
import wq4.al2;
import wq4.hj0;

/* loaded from: classes2.dex */
public final class s3 {
    public s3(kotlin.jvm.internal.i iVar) {
    }

    public final void a(al2 al2Var, hj0 extStats) {
        kotlin.jvm.internal.o.g(extStats, "extStats");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSingleFeedFlowReporter", "sendExtStatsReport ".concat(ah0.v.t(extStats.getLong(0))), null);
        StringBuilder sb6 = new StringBuilder("sendExtStatsReport jumpInfoList=[");
        LinkedList list = extStats.getList(9);
        kotlin.jvm.internal.o.f(list, "getJumpinfo_report_list(...)");
        sb6.append(ph5.n0.e0(list, null, null, null, 0, null, r3.f230589d, 31, null));
        sb6.append(']');
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSingleFeedFlowReporter", sb6.toString(), null);
        rg0.j1.d().g(new g32.u4(al2Var, 18054, extStats, (String) null));
    }
}
