package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class r1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ CollapsibleTextView f160425d;

    public r1(CollapsibleTextView collapsibleTextView) {
        this.f160425d = collapsibleTextView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.CollapsibleTextView$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/CollapsibleTextView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View.OnClickListener onClickListener = this.f160425d.f156538w;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/CollapsibleTextView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.CollapsibleTextView$1");
    }
}
