package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final /* synthetic */ class rw$$c implements View.OnClickListener {
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = new Object();
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/TimeLineClickEvent", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", obj, array);
        SnsMethodCalculate.markStartTimeMs("lambda$new$3", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        Object obj2 = new Object();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(view);
        Object[] array2 = arrayList2.toArray();
        arrayList2.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/TimeLineClickEvent", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", obj2, array2);
        if (!(view.getTag() instanceof i2)) {
            ie0.a.h(new Object(), "com/tencent/mm/plugin/sns/ui/TimeLineClickEvent", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("lambda$new$3", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
            ie0.a.h(new Object(), "com/tencent/mm/plugin/sns/ui/TimeLineClickEvent", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        } else {
            rw.m((i2) view.getTag(), view.getContext(), rw.B);
            ie0.a.h(new Object(), "com/tencent/mm/plugin/sns/ui/TimeLineClickEvent", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("lambda$new$3", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
            ie0.a.h(new Object(), "com/tencent/mm/plugin/sns/ui/TimeLineClickEvent", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }
}
