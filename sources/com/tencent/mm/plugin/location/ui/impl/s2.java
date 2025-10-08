package com.tencent.mm.plugin.location.ui.impl;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class s2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ p2 f136224d;

    public s2(p2 p2Var) {
        this.f136224d = p2Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/location/ui/impl/ViewMapUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f136224d.H();
        ie0.a.h(this, "com/tencent/mm/plugin/location/ui/impl/ViewMapUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
