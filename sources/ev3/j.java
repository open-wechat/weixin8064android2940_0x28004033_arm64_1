package ev3;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class j extends m2 {

    /* renamed from: d */
    public final /* synthetic */ u f224249d;

    public j(u uVar) {
        this.f224249d = uVar;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        Integer numValueOf;
        int iIntValue;
        SnsMethodCalculate.markStartTimeMs("getItemOffsets", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent$initRecycleView$1$1");
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        u uVar = this.f224249d;
        String strJ = uVar.j();
        try {
            numValueOf = Integer.valueOf(parent.t0(view));
        } catch (Throwable th6) {
            pw3.p.c(strJ, th6);
        }
        if (numValueOf.intValue() == -1) {
            SnsMethodCalculate.markEndTimeMs("getItemOffsets", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent$initRecycleView$1$1");
            return;
        }
        c2 adapter = parent.getAdapter();
        int itemCount = adapter != null ? adapter.getItemCount() : 0;
        boolean z16 = numValueOf.intValue() == itemCount + (-1);
        com.tencent.mm.sdk.platformtools.m2.j(uVar.j(), "itemPosition is " + numValueOf + ", childCount is " + itemCount + ", isLastItem is " + z16, null);
        if (z16) {
            iIntValue = 0;
        } else {
            SnsMethodCalculate.markStartTimeMs("access$getMItemSpace", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
            SnsMethodCalculate.markStartTimeMs("getMItemSpace", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
            iIntValue = ((Number) ((oh5.n) uVar.K).getValue()).intValue();
            SnsMethodCalculate.markEndTimeMs("getMItemSpace", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
            SnsMethodCalculate.markEndTimeMs("access$getMItemSpace", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
        }
        outRect.left = 0;
        outRect.top = 0;
        outRect.right = iIntValue;
        outRect.bottom = 0;
        SnsMethodCalculate.markEndTimeMs("getItemOffsets", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent$initRecycleView$1$1");
    }
}
