package com.tencent.mm.plugin.finder.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class c3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderChooseOriginalView f123906d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w2 f123907e;

    public c3(FinderChooseOriginalView finderChooseOriginalView, w2 w2Var) {
        this.f123906d = finderChooseOriginalView;
        this.f123907e = w2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderChooseOriginalView$1$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f123906d.setOriginalFlag(1);
        this.f123907e.h();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderChooseOriginalView$1$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
