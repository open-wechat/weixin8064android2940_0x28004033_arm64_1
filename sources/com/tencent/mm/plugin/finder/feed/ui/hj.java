package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class hj implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderSharePostUI f104370d;

    public hj(FinderSharePostUI finderSharePostUI) {
        this.f104370d = finderSharePostUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderSharePostUI$initMaskView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = FinderSharePostUI.f103799y;
        this.f104370d.T6();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderSharePostUI$initMaskView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
