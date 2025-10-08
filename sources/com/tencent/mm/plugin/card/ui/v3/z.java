package com.tencent.mm.plugin.card.ui.v3;

import android.view.View;
import java.util.ArrayList;
import wq4.br;
import wq4.er;

/* loaded from: classes4.dex */
public final class z implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CouponCardListUI f90027d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ er f90028e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ br f90029f;

    public z(CouponCardListUI couponCardListUI, er erVar, br brVar) {
        this.f90027d = couponCardListUI;
        this.f90028e = erVar;
        this.f90029f = brVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/v3/CouponCardListUI$CouponCardConverter$appendCouponView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        CouponCardListUI couponCardListUI = this.f90027d;
        couponCardListUI.f89886y = true;
        er erVar = this.f90028e;
        String card_pack_merchant_id = erVar.f398414d;
        kotlin.jvm.internal.o.f(card_pack_merchant_id, "card_pack_merchant_id");
        couponCardListUI.f89887z = card_pack_merchant_id;
        couponCardListUI.A = erVar.f398431x;
        String user_card_id = this.f90029f.f395851d;
        kotlin.jvm.internal.o.f(user_card_id, "user_card_id");
        CouponCardListUI.O6(couponCardListUI, user_card_id);
        ie0.a.h(this, "com/tencent/mm/plugin/card/ui/v3/CouponCardListUI$CouponCardConverter$appendCouponView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
