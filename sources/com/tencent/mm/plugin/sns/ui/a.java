package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ QTextView f157967d;

    public a(ActivityTestMultilineEllipse activityTestMultilineEllipse, QTextView qTextView) {
        this.f157967d = qTextView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.ActivityTestMultilineEllipse$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/ActivityTestMultilineEllipse$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        QTextView qTextView = this.f157967d;
        if (qTextView.getIsExpanded()) {
            qTextView.getClass();
            SnsMethodCalculate.markStartTimeMs("collapse", "com.tencent.mm.plugin.sns.ui.QTextView");
            qTextView.f156852p = false;
            qTextView.requestLayout();
            qTextView.invalidate();
            SnsMethodCalculate.markEndTimeMs("collapse", "com.tencent.mm.plugin.sns.ui.QTextView");
        } else {
            qTextView.getClass();
            SnsMethodCalculate.markStartTimeMs("expand", "com.tencent.mm.plugin.sns.ui.QTextView");
            qTextView.f156852p = true;
            qTextView.requestLayout();
            qTextView.invalidate();
            SnsMethodCalculate.markEndTimeMs("expand", "com.tencent.mm.plugin.sns.ui.QTextView");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/ActivityTestMultilineEllipse$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.ActivityTestMultilineEllipse$1");
    }
}
