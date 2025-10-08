package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class rc implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveDescEditView f113027d;

    public rc(FinderLiveDescEditView finderLiveDescEditView) {
        this.f113027d = finderLiveDescEditView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveDescEditView$show$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = FinderLiveDescEditView.f111125o;
        FinderLiveDescEditView finderLiveDescEditView = this.f113027d;
        finderLiveDescEditView.a();
        di5.a aVar = finderLiveDescEditView.f111129g;
        if (aVar != null) {
            aVar.invoke();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveDescEditView$show$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
