package com.tencent.mm.plugin.card.ui.v3;

import android.view.View;
import java.util.ArrayList;
import wq4.br;
import wq4.er;

/* loaded from: classes4.dex */
public final class x implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CouponCardListUI f90016d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ er f90017e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ br f90018f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f90019g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f90020h;

    public x(CouponCardListUI couponCardListUI, er erVar, br brVar, int i16, int i17) {
        this.f90016d = couponCardListUI;
        this.f90017e = erVar;
        this.f90018f = brVar;
        this.f90019g = i16;
        this.f90020h = i17;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/v3/CouponCardListUI$CouponCardConverter$appendCouponView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        CouponCardListUI couponCardListUI = this.f90016d;
        couponCardListUI.f89886y = true;
        er erVar = this.f90017e;
        String card_pack_merchant_id = erVar.f398414d;
        kotlin.jvm.internal.o.f(card_pack_merchant_id, "card_pack_merchant_id");
        couponCardListUI.f89887z = card_pack_merchant_id;
        couponCardListUI.A = erVar.f398431x;
        br brVar = this.f90018f;
        String user_card_id = brVar.f395851d;
        kotlin.jvm.internal.o.f(user_card_id, "user_card_id");
        CouponCardListUI.O6(couponCardListUI, user_card_id);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19748, 1, Long.valueOf(System.currentTimeMillis() / 1000), brVar.f395851d, Integer.valueOf(this.f90019g), Integer.valueOf(this.f90020h), 1);
        ie0.a.h(this, "com/tencent/mm/plugin/card/ui/v3/CouponCardListUI$CouponCardConverter$appendCouponView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
