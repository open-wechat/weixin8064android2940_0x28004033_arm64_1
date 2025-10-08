package fy3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class x implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ y f234234d;

    public x(y yVar) {
        this.f234234d = yVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarSlotAdapter$onBindViewHolder$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/adapter/SnsStarSlotAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SnsMethodCalculate.markStartTimeMs("access$getOnClickFun$p", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarSlotAdapter");
        this.f234234d.getClass();
        SnsMethodCalculate.markEndTimeMs("access$getOnClickFun$p", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarSlotAdapter");
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/adapter/SnsStarSlotAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarSlotAdapter$onBindViewHolder$1");
    }
}
