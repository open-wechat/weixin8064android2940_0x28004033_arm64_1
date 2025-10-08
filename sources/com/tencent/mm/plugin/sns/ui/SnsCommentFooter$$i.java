package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final /* synthetic */ class SnsCommentFooter$$i implements View.OnClickListener {
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str = SnsCommentFooter.A1;
        SnsMethodCalculate.markStartTimeMs("lambda$initPostContentLayout$3", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        Object obj = new Object();
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsCommentFooter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", obj, array);
        ie0.a.h(new Object(), "com/tencent/mm/plugin/sns/ui/SnsCommentFooter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("lambda$initPostContentLayout$3", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
    }
}
