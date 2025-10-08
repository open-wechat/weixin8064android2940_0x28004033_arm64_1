package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class j3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderCreateContactUI f121711d;

    public j3(FinderCreateContactUI finderCreateContactUI) {
        this.f121711d = finderCreateContactUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderCreateContactUI$initAvatarView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
        FinderCreateContactUI finderCreateContactUI = this.f121711d;
        ((i70.e) oVar).getClass();
        com.tencent.mm.pluginsdk.ui.tools.g7.e(finderCreateContactUI, 1000, 1, 5, null, false);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderCreateContactUI$initAvatarView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
