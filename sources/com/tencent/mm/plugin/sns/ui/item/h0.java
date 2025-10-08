package com.tencent.mm.plugin.sns.ui.item;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.ting.widget.TingCategoryView;

/* loaded from: classes4.dex */
public final class h0 extends BaseTimeLineItem.BaseViewHolder {
    public boolean H0;
    public View I0;
    public TingCategoryView J0;

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem.BaseViewHolder
    public String b() {
        String accessibilityDesc;
        SnsMethodCalculate.markStartTimeMs("getAccessibilityDesc", "com.tencent.mm.plugin.sns.ui.item.MusicTingCategoryTimeLineItem$MusicTingCategoryViewHolder");
        TingCategoryView tingCategoryView = this.J0;
        if (tingCategoryView == null || (accessibilityDesc = tingCategoryView.getAccessibilityDesc()) == null) {
            accessibilityDesc = "";
        }
        SnsMethodCalculate.markEndTimeMs("getAccessibilityDesc", "com.tencent.mm.plugin.sns.ui.item.MusicTingCategoryTimeLineItem$MusicTingCategoryViewHolder");
        return accessibilityDesc;
    }

    public final View c() {
        SnsMethodCalculate.markStartTimeMs("getTingRootView", "com.tencent.mm.plugin.sns.ui.item.MusicTingCategoryTimeLineItem$MusicTingCategoryViewHolder");
        View view = this.I0;
        SnsMethodCalculate.markEndTimeMs("getTingRootView", "com.tencent.mm.plugin.sns.ui.item.MusicTingCategoryTimeLineItem$MusicTingCategoryViewHolder");
        return view;
    }
}
