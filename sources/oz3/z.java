package oz3;

import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import bv4.n0;
import com.tencent.mm.plugin.sns.ui.improve.component.n1;
import com.tencent.mm.plugin.sns.ui.improve.component.o1;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveRecyclerView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import dz0.a8;
import pp2.i9;

/* loaded from: classes4.dex */
public final class z extends f {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(n1 uic) {
        super(uic);
        kotlin.jvm.internal.o.g(uic, "uic");
    }

    @Override // oz3.f
    public void b(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.improve.report.Report21053");
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.improve.report.BaseReport");
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.improve.report.BaseReport");
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.improve.report.Report21053");
    }

    @Override // oz3.f
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.improve.report.Report21053");
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.improve.report.BaseReport");
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.improve.report.BaseReport");
        SnsMethodCalculate.markStartTimeMs("getUic", "com.tencent.mm.plugin.sns.ui.improve.report.BaseReport");
        SnsMethodCalculate.markEndTimeMs("getUic", "com.tencent.mm.plugin.sns.ui.improve.report.BaseReport");
        n1 n1Var = this.f323508d;
        n1Var.getClass();
        SnsMethodCalculate.markStartTimeMs("getRecyclerview", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveReportUIC");
        ImproveRecyclerView recycleView = n1Var.getRecycleView();
        SnsMethodCalculate.markEndTimeMs("getRecyclerview", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveReportUIC");
        i9 i9Var = (i9) n0.c(i9.class);
        c2 adapter = recycleView.getAdapter();
        ux1.m mVar = ux1.m.f376750d;
        ((a8) i9Var).Ba(recycleView, adapter, 3, -1, -1, 1L, "61", 3, false);
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.improve.report.Report21053");
    }

    @Override // oz3.f
    public void e() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.improve.report.Report21053");
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.improve.report.BaseReport");
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.improve.report.BaseReport");
        SnsMethodCalculate.markStartTimeMs("getUic", "com.tencent.mm.plugin.sns.ui.improve.report.BaseReport");
        SnsMethodCalculate.markEndTimeMs("getUic", "com.tencent.mm.plugin.sns.ui.improve.report.BaseReport");
        n1 n1Var = this.f323508d;
        n1Var.getClass();
        SnsMethodCalculate.markStartTimeMs("getRecyclerview", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveReportUIC");
        ImproveRecyclerView recycleView = n1Var.getRecycleView();
        SnsMethodCalculate.markEndTimeMs("getRecyclerview", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveReportUIC");
        i9 i9Var = (i9) n0.c(i9.class);
        c2 adapter = recycleView.getAdapter();
        ux1.m mVar = ux1.m.f376750d;
        ((a8) i9Var).Ba(recycleView, adapter, 2, -1, -1, 1L, "61", 2, false);
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.improve.report.Report21053");
    }

    @Override // oz3.f
    public void f(RecyclerView recyclerView, o1 struct, int i16) {
        SnsMethodCalculate.markStartTimeMs("onScrollStateChangedInMain", "com.tencent.mm.plugin.sns.ui.improve.report.Report21053");
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(struct, "struct");
        SnsMethodCalculate.markStartTimeMs("onScrollStateChangedInMain", "com.tencent.mm.plugin.sns.ui.improve.report.BaseReport");
        SnsMethodCalculate.markEndTimeMs("onScrollStateChangedInMain", "com.tencent.mm.plugin.sns.ui.improve.report.BaseReport");
        i9 i9Var = (i9) n0.c(i9.class);
        c2 adapter = recyclerView.getAdapter();
        ux1.m mVar = ux1.m.f376750d;
        SnsMethodCalculate.markStartTimeMs("getFirstVisiblePosition", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveSnapshotStruct");
        SnsMethodCalculate.markEndTimeMs("getFirstVisiblePosition", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveSnapshotStruct");
        ((a8) i9Var).Ba(recyclerView, adapter, 1, struct.f159075a, struct.a().size(), 1L, "61", 1, false);
        SnsMethodCalculate.markEndTimeMs("onScrollStateChangedInMain", "com.tencent.mm.plugin.sns.ui.improve.report.Report21053");
    }
}
