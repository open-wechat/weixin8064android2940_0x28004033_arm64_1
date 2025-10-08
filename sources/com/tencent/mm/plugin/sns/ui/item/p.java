package com.tencent.mm.plugin.sns.ui.item;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Arrays;

/* loaded from: classes4.dex */
public final class p extends BaseTimeLineItem.BaseViewHolder {
    public boolean H0;
    public View I0;
    public String J0 = "";
    public ImageView K0;
    public View L0;
    public ImageView M0;
    public TextView N0;
    public TextView O0;
    public View P0;
    public View Q0;
    public long R0;

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem.BaseViewHolder
    public String b() {
        SnsMethodCalculate.markStartTimeMs("getAccessibilityDesc", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$FinderLiveViewHolder");
        String string = this.f159370i.getContext().getString(R.string.jcc);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        View view = this.Q0;
        boolean z16 = false;
        if (view != null && view.getVisibility() == 0) {
            z16 = true;
        }
        if (z16) {
            string = this.f159370i.getContext().getString(R.string.ja3);
            kotlin.jvm.internal.o.f(string, "getString(...)");
        }
        StringBuilder sb6 = new StringBuilder("\uff0c");
        sb6.append(string);
        sb6.append('\uff0c');
        String string2 = this.f159370i.getContext().getString(R.string.ja6);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        String str = String.format(string2, Arrays.copyOf(new Object[]{this.J0}, 1));
        kotlin.jvm.internal.o.f(str, "format(...)");
        sb6.append(str);
        String string3 = sb6.toString();
        SnsMethodCalculate.markEndTimeMs("getAccessibilityDesc", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$FinderLiveViewHolder");
        return string3;
    }

    public final ImageView c() {
        SnsMethodCalculate.markStartTimeMs("getActivityInfoIcon", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$FinderLiveViewHolder");
        ImageView imageView = this.M0;
        SnsMethodCalculate.markEndTimeMs("getActivityInfoIcon", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$FinderLiveViewHolder");
        return imageView;
    }

    public final ImageView d() {
        SnsMethodCalculate.markStartTimeMs("getCoverIv", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$FinderLiveViewHolder");
        ImageView imageView = this.K0;
        SnsMethodCalculate.markEndTimeMs("getCoverIv", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$FinderLiveViewHolder");
        return imageView;
    }

    public final TextView e() {
        SnsMethodCalculate.markStartTimeMs("getFinderBansTv", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$FinderLiveViewHolder");
        TextView textView = this.N0;
        SnsMethodCalculate.markEndTimeMs("getFinderBansTv", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$FinderLiveViewHolder");
        return textView;
    }

    public final View f() {
        SnsMethodCalculate.markStartTimeMs("getFinderLiveFeedTag", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$FinderLiveViewHolder");
        View view = this.Q0;
        SnsMethodCalculate.markEndTimeMs("getFinderLiveFeedTag", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$FinderLiveViewHolder");
        return view;
    }

    public final View g() {
        SnsMethodCalculate.markStartTimeMs("getFinderLiveTag", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$FinderLiveViewHolder");
        View view = this.L0;
        SnsMethodCalculate.markEndTimeMs("getFinderLiveTag", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$FinderLiveViewHolder");
        return view;
    }

    public final View h() {
        SnsMethodCalculate.markStartTimeMs("getFinderMediaRoot", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$FinderLiveViewHolder");
        View view = this.I0;
        SnsMethodCalculate.markEndTimeMs("getFinderMediaRoot", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$FinderLiveViewHolder");
        return view;
    }

    public final View i() {
        SnsMethodCalculate.markStartTimeMs("getFinderOlympicView", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$FinderLiveViewHolder");
        View view = this.P0;
        SnsMethodCalculate.markEndTimeMs("getFinderOlympicView", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$FinderLiveViewHolder");
        return view;
    }

    public final long j() {
        SnsMethodCalculate.markStartTimeMs("getLiveId", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$FinderLiveViewHolder");
        long j16 = this.R0;
        SnsMethodCalculate.markEndTimeMs("getLiveId", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$FinderLiveViewHolder");
        return j16;
    }

    public final TextView k() {
        SnsMethodCalculate.markStartTimeMs("getReasonTv", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$FinderLiveViewHolder");
        TextView textView = this.O0;
        SnsMethodCalculate.markEndTimeMs("getReasonTv", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$FinderLiveViewHolder");
        return textView;
    }
}
