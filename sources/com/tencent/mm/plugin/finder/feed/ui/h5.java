package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class h5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderGameSelectUI f104352d;

    public h5(FinderGameSelectUI finderGameSelectUI) {
        this.f104352d = finderGameSelectUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderGameSelectUI$initViews$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f104352d.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderGameSelectUI$initViews$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
