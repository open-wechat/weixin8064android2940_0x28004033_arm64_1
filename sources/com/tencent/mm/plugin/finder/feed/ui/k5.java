package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class k5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderGameSelectUI f104471d;

    public k5(FinderGameSelectUI finderGameSelectUI) {
        this.f104471d = finderGameSelectUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderGameSelectUI$initViews$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.finder.assist.x2.f97169a.g(3, null);
        FinderGameSelectUI.V6(this.f104471d);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderGameSelectUI$initViews$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
