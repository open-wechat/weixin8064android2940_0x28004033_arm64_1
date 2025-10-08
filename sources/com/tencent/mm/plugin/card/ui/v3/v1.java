package com.tencent.mm.plugin.card.ui.v3;

import android.content.Context;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class v1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VipCardListUI f90009d;

    public v1(VipCardListUI vipCardListUI) {
        this.f90009d = vipCardListUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/v3/VipCardListUI$updateTopHeaderLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        VipCardListUI vipCardListUI = this.f90009d;
        m2.j(vipCardListUI.f89889m, "show sort dialog", null);
        if (vipCardListUI.F != null) {
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) vipCardListUI.getContext(), 1, false);
            i1Var.f198461i = new l1(vipCardListUI);
            i1Var.f198469q = new o1(vipCardListUI);
            i1Var.u();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/card/ui/v3/VipCardListUI$updateTopHeaderLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
