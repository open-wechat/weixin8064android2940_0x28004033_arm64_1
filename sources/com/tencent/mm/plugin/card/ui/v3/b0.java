package com.tencent.mm.plugin.card.ui.v3;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import wq4.er;
import wq4.qr;

/* loaded from: classes4.dex */
public final class b0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CouponCardListUI f89911d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f89912e;

    public b0(CouponCardListUI couponCardListUI, c75.s0 s0Var) {
        this.f89911d = couponCardListUI;
        this.f89912e = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/v3/CouponCardListUI$CouponCardConverter$onBindViewHolder$headerClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        CouponCardListUI couponCardListUI = this.f89911d;
        String str = couponCardListUI.f89874m;
        StringBuilder sb6 = new StringBuilder("click header view: ");
        c75.s0 s0Var = this.f89912e;
        sb6.append(s0Var.getAdapterPosition());
        m2.j(str, sb6.toString(), null);
        er erVarA = ((w) s0Var.f20435i).a();
        int i16 = erVarA.f398419i;
        if (i16 == 1) {
            couponCardListUI.f89886y = true;
            String card_pack_merchant_id = erVarA.f398414d;
            kotlin.jvm.internal.o.f(card_pack_merchant_id, "card_pack_merchant_id");
            couponCardListUI.f89887z = card_pack_merchant_id;
            couponCardListUI.A = erVarA.f398431x;
            AppCompatActivity context = couponCardListUI.getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            um1.d.j((MMActivity) context, erVarA.f398420m, 0);
        } else if (i16 == 2) {
            couponCardListUI.f89886y = true;
            String card_pack_merchant_id2 = erVarA.f398414d;
            kotlin.jvm.internal.o.f(card_pack_merchant_id2, "card_pack_merchant_id");
            couponCardListUI.f89887z = card_pack_merchant_id2;
            couponCardListUI.A = erVarA.f398431x;
            qr qrVar = erVarA.f398421n;
            um1.d.f(qrVar.f408458d, qrVar.f408459e, qrVar.f408460f);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/card/ui/v3/CouponCardListUI$CouponCardConverter$onBindViewHolder$headerClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
