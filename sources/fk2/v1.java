package fk2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.mmdata.rpt.FinderGlobalLoadingRptStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderMultiTaskEnterStruct;
import java.util.ArrayList;
import java.util.Set;
import nt0.kc;
import pp2.b8;

/* loaded from: classes2.dex */
public final class v1 {

    /* renamed from: a */
    public static final v1 f230666a = new v1();

    public final void a(s1 op5) {
        int size;
        kotlin.jvm.internal.o.g(op5, "op");
        FinderMultiTaskEnterStruct finderMultiTaskEnterStruct = new FinderMultiTaskEnterStruct();
        int i16 = op5.f230618d;
        finderMultiTaskEnterStruct.f54605d = i16;
        finderMultiTaskEnterStruct.f54606e = finderMultiTaskEnterStruct.b("opDesc", op5.f230619e, true);
        finderMultiTaskEnterStruct.k();
        StringBuilder sb6 = new StringBuilder("report23850: type = ");
        sb6.append(i16);
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        sb6.append("");
        com.tencent.mm.sdk.platformtools.m2.j("FinderMultiTaskReporter", sb6.toString(), null);
        if (op5 == s1.f230612s) {
            long jT = rg0.j1.u().d().t(com.tencent.mm.storage.y2.USERINFO_FINDER_BACKGROUND_TIMESTAMP_LONG_SYNC, 0L);
            if (jT != 0) {
                long jC = kc.c() - jT;
                bv4.m mVarC = bv4.n0.c(b8.class);
                com.tencent.mm.plugin.finder.service.l3 l3Var = mVarC instanceof com.tencent.mm.plugin.finder.service.l3 ? (com.tencent.mm.plugin.finder.service.l3) mVarC : null;
                if (l3Var != null) {
                    Set enterFinderActivity = l3Var.f118686s;
                    kotlin.jvm.internal.o.f(enterFinderActivity, "enterFinderActivity");
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : enterFinderActivity) {
                        AppCompatActivity appCompatActivity = (AppCompatActivity) obj;
                        kotlin.jvm.internal.o.d(appCompatActivity);
                        if (l3Var.ga(appCompatActivity)) {
                            arrayList.add(obj);
                        }
                    }
                    size = arrayList.size();
                } else {
                    size = 0;
                }
                FinderGlobalLoadingRptStruct finderGlobalLoadingRptStruct = new FinderGlobalLoadingRptStruct();
                finderGlobalLoadingRptStruct.f54097d = 10L;
                finderGlobalLoadingRptStruct.f54098e = 10L;
                finderGlobalLoadingRptStruct.f54101h = finderGlobalLoadingRptStruct.b("majorData", String.valueOf(jC), true);
                lf0.g gVar = new lf0.g();
                gVar.p("exitToReenterMultiTaskTime", jC);
                gVar.o("enterFinderTaskUISize", size);
                String string = gVar.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                finderGlobalLoadingRptStruct.f54099f = finderGlobalLoadingRptStruct.b("data", wk5.i0.r(string, ",", ";", false), true);
                finderGlobalLoadingRptStruct.k();
                com.tencent.mm.sdk.platformtools.m2.j("FinderMultiTaskReporter", "report21680 reportEnterMultiTask:" + finderGlobalLoadingRptStruct.n(), null);
            }
        }
        switch (op5.ordinal()) {
            case 0:
                com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1767L, 3L);
                break;
            case 1:
                com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1767L, 0L);
                break;
            case 2:
                com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1767L, 2L);
                break;
            case 3:
                com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1767L, 1L);
                break;
            case 4:
                com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1767L, 4L);
                break;
            case 5:
                com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1767L, 5L);
                break;
            case 6:
                com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1767L, 6L);
                break;
            case 7:
                com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1767L, 7L);
                break;
            case 8:
                com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1767L, 8L);
                break;
            case 9:
                com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1767L, 101L);
                break;
            case 10:
                com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1767L, 102L);
                break;
            case 11:
                com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1767L, 103L);
                break;
            case 12:
                com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1767L, 104L);
                break;
            case 13:
                com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1767L, 105L);
                break;
            case 14:
                com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1767L, 106L);
                break;
        }
    }
}
