package com.tencent.mm.plugin.finder.activity.uic;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class d1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ h1 f96375d;

    public d1(h1 h1Var) {
        this.f96375d = h1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/uic/FinderActivitySelectCoverUIC$initView$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        h1 h1Var = this.f96375d;
        h1Var.getClass();
        h1Var.f96398p = "";
        h1Var.f96399q = true;
        h1Var.F3("");
        h1Var.D3();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/uic/FinderActivitySelectCoverUIC$initView$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
