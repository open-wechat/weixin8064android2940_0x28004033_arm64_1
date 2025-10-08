package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class zj implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderTeenModeTipsUI f104970d;

    public zj(FinderTeenModeTipsUI finderTeenModeTipsUI) {
        this.f104970d = finderTeenModeTipsUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderTeenModeTipsUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f104970d.onBackPressed();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderTeenModeTipsUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
