package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class g6 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ NewRangeWidget f158614d;

    public g6(NewRangeWidget newRangeWidget) {
        this.f158614d = newRangeWidget;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.NewRangeWidget$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/NewRangeWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        String str = NewRangeWidget.f156651z;
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.NewRangeWidget");
        NewRangeWidget newRangeWidget = this.f158614d;
        View.OnClickListener onClickListener = newRangeWidget.f156667w;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.NewRangeWidget");
        if (onClickListener != null) {
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.NewRangeWidget");
            View.OnClickListener onClickListener2 = newRangeWidget.f156667w;
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.NewRangeWidget");
            onClickListener2.onClick(view);
            com.tencent.mm.plugin.sns.statistics.l0.f155111l0.E().f58317g = 1;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/NewRangeWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.NewRangeWidget$1");
    }
}
