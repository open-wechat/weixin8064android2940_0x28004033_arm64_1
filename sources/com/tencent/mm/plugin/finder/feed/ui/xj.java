package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class xj implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderTeenModeTipsUI f104900d;

    public xj(FinderTeenModeTipsUI finderTeenModeTipsUI) {
        this.f104900d = finderTeenModeTipsUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderTeenModeTipsUI$onCreate$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((l44.a0) bv4.n0.c(l44.a0.class)).K2(this.f104900d);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderTeenModeTipsUI$onCreate$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
