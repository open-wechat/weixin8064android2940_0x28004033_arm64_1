package wu3;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.OverScrollRecyclerView;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class n extends BaseTimeLineItem.BaseViewHolder {
    public ViewGroup H0;
    public OverScrollRecyclerView I0;
    public View J0;
    public ViewStub K0;
    public ViewStub L0;

    public final View c() {
        SnsMethodCalculate.markStartTimeMs("getEdgeMaskView", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem$AdLookbookCardHolder");
        View view = this.J0;
        SnsMethodCalculate.markEndTimeMs("getEdgeMaskView", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem$AdLookbookCardHolder");
        return view;
    }

    public final ViewGroup d() {
        SnsMethodCalculate.markStartTimeMs("getRecyclerViewContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem$AdLookbookCardHolder");
        ViewGroup viewGroup = this.H0;
        SnsMethodCalculate.markEndTimeMs("getRecyclerViewContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardTimelineItem$AdLookbookCardHolder");
        return viewGroup;
    }
}
