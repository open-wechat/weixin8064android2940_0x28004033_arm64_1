package ru3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.f9;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class e implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BaseTimeLineItem.BaseViewHolder f349685d;

    public e(j jVar, BaseTimeLineItem.BaseViewHolder baseViewHolder) {
        this.f349685d = baseViewHolder;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        View view2;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/timeline/item/AdNormalSightTimeLineItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        f9 f9Var = this.f349685d.f159365f0;
        if (f9Var != null && (view2 = f9Var.f158537h) != null) {
            view2.performClick();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/timeline/item/AdNormalSightTimeLineItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem$1");
    }
}
