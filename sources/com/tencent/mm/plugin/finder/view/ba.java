package com.tencent.mm.plugin.finder.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class ba implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderHighLightTopicEditView f123859d;

    public ba(FinderHighLightTopicEditView finderHighLightTopicEditView) {
        this.f123859d = finderHighLightTopicEditView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderHighLightTopicEditView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.a aVar = this.f123859d.f123353m;
        if (aVar != null) {
            aVar.invoke();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderHighLightTopicEditView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
