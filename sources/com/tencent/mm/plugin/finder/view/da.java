package com.tencent.mm.plugin.finder.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class da implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderHighLightTopicEditView f124030d;

    public da(FinderHighLightTopicEditView finderHighLightTopicEditView) {
        this.f124030d = finderHighLightTopicEditView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderHighLightTopicEditView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderHighLightTopicEditView finderHighLightTopicEditView = this.f124030d;
        di5.l lVar = finderHighLightTopicEditView.f123352i;
        if (lVar == null) {
            kotlin.jvm.internal.o.o("onAddListener");
            throw null;
        }
        lVar.invoke(finderHighLightTopicEditView.f123354n);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderHighLightTopicEditView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
