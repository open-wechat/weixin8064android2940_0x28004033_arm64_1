package jz3;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class d3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ f3 f284949d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d3(f3 f3Var) {
        super(0);
        this.f284949d = f3Var;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.MusicTingCategoryImproveTimelineItem$tingCategoryRoot$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.MusicTingCategoryImproveTimelineItem$tingCategoryRoot$2");
        SnsMethodCalculate.markStartTimeMs("access$getConvertView$p", "com.tencent.mm.plugin.sns.ui.improve.item.MusicTingCategoryImproveTimelineItem");
        View view = this.f284949d.f284967p1;
        SnsMethodCalculate.markEndTimeMs("access$getConvertView$p", "com.tencent.mm.plugin.sns.ui.improve.item.MusicTingCategoryImproveTimelineItem");
        View viewFindViewById = view != null ? view.findViewById(R.id.n96) : null;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.MusicTingCategoryImproveTimelineItem$tingCategoryRoot$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.MusicTingCategoryImproveTimelineItem$tingCategoryRoot$2");
        return viewFindViewById;
    }
}
