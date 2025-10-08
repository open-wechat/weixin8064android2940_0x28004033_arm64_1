package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes4.dex */
public class tp implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pp f160659d;

    public tp(pp ppVar) {
        this.f160659d = ppVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$5");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsTimeLineBaseAdapter$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (!(view.getTag() instanceof BaseTimeLineItem.BaseViewHolder)) {
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsTimeLineBaseAdapter$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$5");
            return;
        }
        BaseTimeLineItem.BaseViewHolder baseViewHolder = (BaseTimeLineItem.BaseViewHolder) view.getTag();
        pp ppVar = this.f160659d;
        ppVar.getClass();
        SnsMethodCalculate.markStartTimeMs("refreshCollapseibleMapState", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        if (baseViewHolder == null || baseViewHolder.isAd) {
            SnsMethodCalculate.markEndTimeMs("refreshCollapseibleMapState", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        } else {
            HashMap map = ppVar.f160260r;
            if (map.containsKey(baseViewHolder.f159366g) && ((Integer) map.get(baseViewHolder.f159366g)).equals(0)) {
                SnsMethodCalculate.markEndTimeMs("refreshCollapseibleMapState", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
            } else if (map.containsKey(baseViewHolder.f159366g) && ((Integer) map.get(baseViewHolder.f159366g)).equals(1)) {
                map.put(baseViewHolder.f159366g, 2);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineBaseAdapter", "descCollapListener onClick: SPREAD", null);
                SnsMethodCalculate.markEndTimeMs("refreshCollapseibleMapState", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
            } else {
                map.put(baseViewHolder.f159366g, 1);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineBaseAdapter", "descCollapListener onClick: SHRINK", null);
                SnsMethodCalculate.markEndTimeMs("refreshCollapseibleMapState", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
            }
        }
        ppVar.f160243a.notifyDataSetChanged();
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsTimeLineBaseAdapter$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$5");
    }
}
