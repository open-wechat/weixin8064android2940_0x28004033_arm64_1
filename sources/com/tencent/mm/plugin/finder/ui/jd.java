package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import java.io.IOException;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class jd implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSelectCoverUI f121724d;

    public jd(FinderSelectCoverUI finderSelectCoverUI) {
        this.f121724d = finderSelectCoverUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws IOException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderSelectCoverUI$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = FinderSelectCoverUI.H1;
        this.f121724d.k7(false);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderSelectCoverUI$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
