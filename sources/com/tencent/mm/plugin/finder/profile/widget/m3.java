package com.tencent.mm.plugin.finder.profile.widget;

import android.view.View;
import java.util.ArrayList;
import wq4.sv1;

/* loaded from: classes3.dex */
public final class m3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b4 f117767d;

    public m3(b4 b4Var) {
        this.f117767d = b4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/widget/MoreLiveNoticeListWidget$RecyclerAdapter$updateSectionHeader$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b4 b4Var = this.f117767d;
        if (b4Var.f117652y) {
            di5.a aVar = b4Var.A;
            if (aVar != null) {
                aVar.invoke();
            }
        } else {
            sv1 sv1Var = b4Var.f117645r;
            if (sv1Var != null && sv1Var.getInteger(2) == sv1Var.getInteger(3)) {
                com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(b4Var.f117629b, 1, false);
                b4Var.f117649v = i1Var;
                i1Var.f198461i = new y3(b4Var);
                i1Var.f198469q = new z3(b4Var);
                i1Var.u();
            } else {
                b4Var.c(null, 3, -1);
                b4.b(b4Var);
                b4Var.e();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/widget/MoreLiveNoticeListWidget$RecyclerAdapter$updateSectionHeader$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
