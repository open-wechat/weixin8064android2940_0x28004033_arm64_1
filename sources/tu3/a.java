package tu3;

import android.view.ViewGroup;
import android.view.ViewStub;
import com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class a extends BaseTimeLineItem.BaseViewHolder {
    public ViewGroup H0;
    public boolean I0;
    public ViewStub J0;
    public ViewStub K0;
    public AdLivingStreamContainer L0;
    public int M0;
    public int N0;

    public final AdLivingStreamContainer c() {
        SnsMethodCalculate.markStartTimeMs("getAdLivingContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$AdCombineGridCardItemHolder");
        AdLivingStreamContainer adLivingStreamContainer = this.L0;
        SnsMethodCalculate.markEndTimeMs("getAdLivingContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$AdCombineGridCardItemHolder");
        return adLivingStreamContainer;
    }

    public final int d() {
        SnsMethodCalculate.markStartTimeMs("getAdLivingContainerWidth", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$AdCombineGridCardItemHolder");
        int i16 = this.M0;
        SnsMethodCalculate.markEndTimeMs("getAdLivingContainerWidth", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$AdCombineGridCardItemHolder");
        return i16;
    }

    public final void e(int i16) {
        SnsMethodCalculate.markStartTimeMs("setAdLivingContainerHeight", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$AdCombineGridCardItemHolder");
        this.N0 = i16;
        SnsMethodCalculate.markEndTimeMs("setAdLivingContainerHeight", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$AdCombineGridCardItemHolder");
    }

    public final void f(int i16) {
        SnsMethodCalculate.markStartTimeMs("setAdLivingContainerWidth", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$AdCombineGridCardItemHolder");
        this.M0 = i16;
        SnsMethodCalculate.markEndTimeMs("setAdLivingContainerWidth", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$AdCombineGridCardItemHolder");
    }
}
