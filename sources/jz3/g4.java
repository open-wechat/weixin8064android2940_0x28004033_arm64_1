package jz3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.item.improve.view.ImproveVideoFrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class g4 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i4 f284981d;

    public g4(i4 i4Var) {
        this.f284981d = i4Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onLongClick", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem$onBindViewHolder$4");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/improve/item/VideoImproveTimelineItem$onBindViewHolder$4", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        SnsMethodCalculate.markStartTimeMs("access$getVideoContainer$p", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem");
        ImproveVideoFrameLayout improveVideoFrameLayout = this.f284981d.f285008r1;
        SnsMethodCalculate.markEndTimeMs("access$getVideoContainer$p", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem");
        if (improveVideoFrameLayout != null) {
            improveVideoFrameLayout.performLongClick();
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/sns/ui/improve/item/VideoImproveTimelineItem$onBindViewHolder$4", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        SnsMethodCalculate.markEndTimeMs("onLongClick", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem$onBindViewHolder$4");
        return true;
    }
}
