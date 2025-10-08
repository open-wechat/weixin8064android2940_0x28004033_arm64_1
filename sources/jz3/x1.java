package jz3;

import android.view.View;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveTimelineItemExposeHandle;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class x1 extends s65.n0 {

    /* renamed from: a */
    public final /* synthetic */ y1 f285180a;

    public x1(y1 y1Var) {
        this.f285180a = y1Var;
    }

    @Override // s65.n0
    public long getExposedId(View view) {
        nz3.p pVarK;
        SnsMethodCalculate.markStartTimeMs("getExposedId", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemExpose$1");
        kotlin.jvm.internal.o.g(view, "view");
        pz3.a data = this.f285180a.getData();
        long jZ0 = (data == null || (pVarK = data.k()) == null) ? 0L : pVarK.Z0();
        SnsMethodCalculate.markEndTimeMs("getExposedId", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemExpose$1");
        return jZ0;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        nz3.p pVarK;
        SnsInfo snsInfoG1;
        SnsMethodCalculate.markStartTimeMs("onViewExposed", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemExpose$1");
        kotlin.jvm.internal.o.g(view, "view");
        pz3.a data = this.f285180a.getData();
        if (data == null || (pVarK = data.k()) == null || (snsInfoG1 = pVarK.g1()) == null) {
            SnsMethodCalculate.markEndTimeMs("onViewExposed", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemExpose$1");
        } else {
            ImproveTimelineItemExposeHandle.INSTANCE.onViewExposed(snsInfoG1, view, j16, j17, z16);
            SnsMethodCalculate.markEndTimeMs("onViewExposed", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemExpose$1");
        }
    }
}
