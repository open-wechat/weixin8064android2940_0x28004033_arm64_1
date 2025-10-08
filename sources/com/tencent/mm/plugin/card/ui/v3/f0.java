package com.tencent.mm.plugin.card.ui.v3;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import wq4.er;
import wq4.qr;

/* loaded from: classes4.dex */
public final class f0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ er f89937d;

    public f0(er erVar) {
        this.f89937d = erVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/v3/CouponCardListUI$CouponCardConverter$showMiniAppLayout$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        er erVar = this.f89937d;
        qr qrVar = erVar.f398426s;
        if (qrVar != null) {
            Object[] objArr = new Object[1];
            objArr[0] = Boolean.valueOf(qrVar != null);
            m2.j("MicroMsg.CardHomePageNewUI", "detail goto mini app %s", objArr);
            qr qrVar2 = erVar.f398426s;
            um1.d.f(qrVar2.f408458d, qrVar2.f408459e, qrVar2.f408460f);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/card/ui/v3/CouponCardListUI$CouponCardConverter$showMiniAppLayout$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
