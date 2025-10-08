package ru3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.pp;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class g implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ j f349687d;

    public g(j jVar) {
        this.f349687d = jVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        j jVar = this.f349687d;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem$3");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/timeline/item/AdNormalSightTimeLineItem$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("SnsAd.AdSightTimeLineItem", "ProxySightClickListener onClick", null);
        try {
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
            pp ppVar = jVar.f159344h;
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
            if (ppVar.f160244b.m() == 0) {
                SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
                pp ppVar2 = jVar.f159344h;
                SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
                ppVar2.f160248f.I.onClick(view);
            } else {
                SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
                pp ppVar3 = jVar.f159344h;
                SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
                if (ppVar3.f160244b.m() == 1) {
                    SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
                    pp ppVar4 = jVar.f159344h;
                    SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
                    ppVar4.f160248f.I.onClick(view);
                }
            }
            SnsMethodCalculate.markStartTimeMs("access$502", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
            jVar.f349691v = true;
            SnsMethodCalculate.markEndTimeMs("access$502", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
        } catch (Exception e16) {
            m2.e("SnsAd.AdSightTimeLineItem", "ProxySightClickListener onClick, exp=" + e16.toString(), null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/timeline/item/AdNormalSightTimeLineItem$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem$3");
    }
}
