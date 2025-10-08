package rz3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveFinderTierView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class p extends s65.n0 {

    /* renamed from: a */
    public final /* synthetic */ ImproveFinderTierView f351209a;

    public p(ImproveFinderTierView improveFinderTierView) {
        this.f351209a = improveFinderTierView;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onViewExposed", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveFinderTierView$1");
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            hz3.e eVar = hz3.e.f265863a;
            SnsMethodCalculate.markStartTimeMs("viewExposed", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
            hz3.a aVar = hz3.e.f265868f;
            if (aVar != null) {
                int iA = aVar.a() + 1;
                SnsMethodCalculate.markStartTimeMs("setExposeCount", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$TierReportData");
                aVar.f265849b = iA;
                SnsMethodCalculate.markEndTimeMs("setExposeCount", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$TierReportData");
            }
            hz3.e.f265864b.y("FinderTierManager.EXPOSE_KEY", System.currentTimeMillis());
            SnsMethodCalculate.markEndTimeMs("viewExposed", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Jb(this.f351209a, "click_timestamp");
        }
        SnsMethodCalculate.markEndTimeMs("onViewExposed", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveFinderTierView$1");
    }
}
