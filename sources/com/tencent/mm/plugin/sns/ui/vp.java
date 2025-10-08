package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class vp implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pp f160838d;

    public vp(pp ppVar) {
        this.f160838d = ppVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$7");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsTimeLineBaseAdapter$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        pp ppVar = this.f160838d;
        if (!ppVar.f160255m || ppVar.f160254l <= 0) {
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsTimeLineBaseAdapter$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$7");
            return;
        }
        if (!(view.getTag() instanceof BaseTimeLineItem.BaseViewHolder)) {
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsTimeLineBaseAdapter$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$7");
            return;
        }
        BaseTimeLineItem.BaseViewHolder baseViewHolder = (BaseTimeLineItem.BaseViewHolder) view.getTag();
        if (baseViewHolder == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsTimeLineBaseAdapter$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$7");
            return;
        }
        if (ppVar.f160261s.containsKey(baseViewHolder.f159366g) && (((Integer) ppVar.f160261s.get(baseViewHolder.f159366g)).equals(1) || ((Integer) ppVar.f160261s.get(baseViewHolder.f159366g)).equals(3))) {
            ppVar.f160261s.put(baseViewHolder.f159366g, 2);
            com.tencent.mm.plugin.sns.statistics.l0.f155111l0.p(pw3.x0.t0(baseViewHolder.f159362e), true);
        } else {
            ppVar.f160261s.put(baseViewHolder.f159366g, 1);
            com.tencent.mm.plugin.sns.statistics.l0.f155111l0.p(pw3.x0.t0(baseViewHolder.f159362e), false);
        }
        ppVar.f160243a.notifyDataSetChanged();
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsTimeLineBaseAdapter$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$7");
    }
}
