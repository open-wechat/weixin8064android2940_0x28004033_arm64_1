package com.tencent.mm.plugin.finder.activity.uic;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class e1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f96379d;

    public e1(h1 h1Var) {
        this.f96379d = h1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/uic/FinderActivitySelectCoverUIC$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        h1 h1Var = this.f96379d;
        if (h1Var.f96400r) {
            h1Var.getClass();
            h1Var.f96398p = "";
            h1Var.f96399q = true;
            h1Var.F3("");
            h1Var.D3();
        } else {
            h1.B3(h1Var);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/uic/FinderActivitySelectCoverUIC$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
