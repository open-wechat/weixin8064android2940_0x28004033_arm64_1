package ru3;

import android.view.View;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SnsInfo f349675d;

    /* renamed from: e */
    public final /* synthetic */ c f349676e;

    public a(c cVar, SnsInfo snsInfo) {
        this.f349676e = cVar;
        this.f349675d = snsInfo;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        c cVar = this.f349676e;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.timeline.item.AdFinderTopicTimeLineItem$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/timeline/item/AdFinderTopicTimeLineItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        try {
            xu3.b bVar = cVar.A;
            if (bVar != null) {
                SnsMethodCalculate.markStartTimeMs("updateBarClickCount", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardAdChannelData");
                bVar.f427700d++;
                SnsMethodCalculate.markEndTimeMs("updateBarClickCount", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardAdChannelData");
            }
            cVar.H(view, this.f349675d);
        } catch (Throwable unused) {
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/timeline/item/AdFinderTopicTimeLineItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.timeline.item.AdFinderTopicTimeLineItem$1");
    }
}
