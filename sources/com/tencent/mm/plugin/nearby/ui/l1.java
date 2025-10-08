package com.tencent.mm.plugin.nearby.ui;

import android.view.View;
import java.util.ArrayList;
import tw4.e6;

/* loaded from: classes7.dex */
public class l1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ n1 f143349d;

    public l1(n1 n1Var) {
        this.f143349d = n1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/nearby/ui/NearbySayHiListUI$SayHiAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        n1 n1Var = this.f143349d;
        n1Var.f143365u.b();
        e6 e6Var = n1Var.f143364t;
        if (e6Var != null) {
            e6Var.a(view.getTag());
        }
        ie0.a.h(this, "com/tencent/mm/plugin/nearby/ui/NearbySayHiListUI$SayHiAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
