package com.tencent.mm.plugin.finder.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class x implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ CollapsibleTextView f125288d;

    public x(CollapsibleTextView collapsibleTextView) {
        this.f125288d = collapsibleTextView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/CollapsibleTextView$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        CollapsibleTextView collapsibleTextView = this.f125288d;
        di5.a onExpandBtnClickListener = collapsibleTextView.getOnExpandBtnClickListener();
        if (onExpandBtnClickListener != null) {
            onExpandBtnClickListener.invoke();
        }
        collapsibleTextView.setExpand(!collapsibleTextView.f123045r);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/CollapsibleTextView$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
