package com.tencent.mm.plugin.card.ui.v3;

import android.content.Context;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class j0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ CouponCardListUI f89955d;

    public j0(CouponCardListUI couponCardListUI) {
        this.f89955d = couponCardListUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/v3/CouponCardListUI$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        CouponCardListUI couponCardListUI = this.f89955d;
        m2.j(couponCardListUI.f89874m, "show sort dialog", null);
        if (couponCardListUI.D != null) {
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) couponCardListUI.getContext(), 1, false);
            i1Var.f198461i = new n0(couponCardListUI);
            i1Var.f198469q = new p0(couponCardListUI);
            i1Var.u();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/card/ui/v3/CouponCardListUI$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
