package com.tencent.mm.plugin.sns.ui.item;

import android.os.Vibrator;
import android.view.ViewGroup;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseTimeLineItem f159429d;

    public f(BaseTimeLineItem baseTimeLineItem) {
        this.f159429d = baseTimeLineItem;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$6");
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
        BaseTimeLineItem baseTimeLineItem = this.f159429d;
        ViewGroup viewGroup = baseTimeLineItem.f159346m;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
        ViewGroup viewGroup2 = baseTimeLineItem.f159346m;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
        Float fValueOf = Float.valueOf(viewGroup2.getMeasuredHeight() / 2.0f);
        Vibrator vibrator = pw3.x0.f331597a;
        SnsMethodCalculate.markStartTimeMs("roundCorner", "com.tencent.mm.plugin.sns.data.SnsUtil");
        viewGroup.setOutlineProvider(new pw3.w0(fValueOf));
        viewGroup.setClipToOutline(true);
        SnsMethodCalculate.markEndTimeMs("roundCorner", "com.tencent.mm.plugin.sns.data.SnsUtil");
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
        ViewGroup viewGroup3 = baseTimeLineItem.f159346m;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
        viewGroup3.invalidate();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$6");
    }
}
