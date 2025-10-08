package com.tencent.mm.plugin.finder.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class fe implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ je f124193d;

    public fe(je jeVar) {
        this.f124193d = jeVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderPoiClaimPanel$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.ui.widget.dialog.o3 o3Var = this.f124193d.f124435f;
        if (o3Var == null) {
            kotlin.jvm.internal.o.o("bottomDialog");
            throw null;
        }
        o3Var.z();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderPoiClaimPanel$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
