package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class bb implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderPostAtUI f121280d;

    public bb(FinderPostAtUI finderPostAtUI) {
        this.f121280d = finderPostAtUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderPostAtUI$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f121280d.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderPostAtUI$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
