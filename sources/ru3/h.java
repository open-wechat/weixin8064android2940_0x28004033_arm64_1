package ru3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class h implements xv3.e {

    /* renamed from: a */
    public final /* synthetic */ BaseTimeLineItem.BaseViewHolder f349688a;

    public h(j jVar, BaseTimeLineItem.BaseViewHolder baseViewHolder) {
        this.f349688a = baseViewHolder;
    }

    @Override // xv3.e
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onShake", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem$4");
        View view = this.f349688a.f159365f0.f158537h;
        if (view != null) {
            m2.j("SnsAd.AdSightTimeLineItem", "doOnShake, succ", null);
            view.performClick();
        } else {
            m2.e("SnsAd.AdSightTimeLineItem", "doOnShake, clickView==null", null);
        }
        SnsMethodCalculate.markEndTimeMs("onShake", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem$4");
    }
}
