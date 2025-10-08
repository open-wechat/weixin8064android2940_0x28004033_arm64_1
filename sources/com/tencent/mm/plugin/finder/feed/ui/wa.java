package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class wa implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveOperationUI f104851d;

    public wa(FinderLiveOperationUI finderLiveOperationUI) {
        this.f104851d = finderLiveOperationUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderLiveOperationUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f104851d.onBackPressed();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveOperationUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
