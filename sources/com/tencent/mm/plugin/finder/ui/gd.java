package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class gd implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSelectCoverUI f121612d;

    public gd(FinderSelectCoverUI finderSelectCoverUI) {
        this.f121612d = finderSelectCoverUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderSelectCoverUI$initCropLayout$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderSelectCoverUI finderSelectCoverUI = this.f121612d;
        s65.f6 f6Var = finderSelectCoverUI.f121028r1;
        if (f6Var != null) {
            qq4.n nVar = (qq4.n) f6Var.getPresenter();
            nVar.getClass();
            new qq4.a(nVar).a(vj.k6.TEXT);
            f6Var.postDelayed(new fd(f6Var, finderSelectCoverUI), 350L);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderSelectCoverUI$initCropLayout$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
