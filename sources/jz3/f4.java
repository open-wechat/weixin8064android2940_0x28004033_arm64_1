package jz3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.item.improve.view.ImproveVideoFrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class f4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i4 f284970d;

    public f4(i4 i4Var) {
        this.f284970d = i4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem$onBindViewHolder$3");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/improve/item/VideoImproveTimelineItem$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SnsMethodCalculate.markStartTimeMs("access$getVideoContainer$p", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem");
        ImproveVideoFrameLayout improveVideoFrameLayout = this.f284970d.f285008r1;
        SnsMethodCalculate.markEndTimeMs("access$getVideoContainer$p", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem");
        if (improveVideoFrameLayout != null) {
            improveVideoFrameLayout.performClick();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/improve/item/VideoImproveTimelineItem$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem$onBindViewHolder$3");
    }
}
