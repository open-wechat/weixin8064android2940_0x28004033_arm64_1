package jz3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.MaskImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public final class a4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ i4 f284918d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a4(i4 i4Var) {
        super(0);
        this.f284918d = i4Var;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem$buildCustomView$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem$buildCustomView$1");
        i4 i4Var = this.f284918d;
        i4Var.x("MicroMsg.Improve.VideoTimelineItem", "video view remove");
        SnsMethodCalculate.markStartTimeMs("access$setVideoView$p", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem");
        i4Var.f285011u1 = null;
        SnsMethodCalculate.markEndTimeMs("access$setVideoView$p", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem");
        SnsMethodCalculate.markStartTimeMs("access$getVideoBtn$p", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem");
        View view = i4Var.f285010t1;
        SnsMethodCalculate.markEndTimeMs("access$getVideoBtn$p", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem");
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/improve/item/VideoImproveTimelineItem$buildCustomView$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/improve/item/VideoImproveTimelineItem$buildCustomView$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        SnsMethodCalculate.markStartTimeMs("access$getThumbImg$p", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem");
        MaskImageView maskImageView = i4Var.f285009s1;
        SnsMethodCalculate.markEndTimeMs("access$getThumbImg$p", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem");
        if (maskImageView != null) {
            maskImageView.setVisibility(0);
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem$buildCustomView$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem$buildCustomView$1");
        return f0Var;
    }
}
