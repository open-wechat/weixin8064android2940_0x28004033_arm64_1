package com.tencent.mm.plugin.sns.ui.item;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class g implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseTimeLineItem f159434d;

    public g(BaseTimeLineItem baseTimeLineItem) {
        this.f159434d = baseTimeLineItem;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$7");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/item/BaseTimeLineItem$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f159434d.f159344h.f160244b.h();
        com.tencent.mm.plugin.sns.statistics.l0.f155111l0.F().f58363q = 1L;
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/item/BaseTimeLineItem$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$7");
    }
}
