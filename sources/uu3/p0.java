package uu3;

import android.view.ViewGroup;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class p0 extends BaseTimeLineItem.BaseViewHolder {
    public ViewGroup H0;
    public ViewGroup I0;
    public boolean J0;

    public final ViewGroup c() {
        SnsMethodCalculate.markStartTimeMs("getMainContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem$AdDynamicViewHolder");
        ViewGroup viewGroup = this.I0;
        SnsMethodCalculate.markEndTimeMs("getMainContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem$AdDynamicViewHolder");
        return viewGroup;
    }
}
