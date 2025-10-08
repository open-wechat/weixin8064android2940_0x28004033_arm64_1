package com.tencent.mm.plugin.card.ui.v3;

import android.view.View;
import java.util.ArrayList;
import wq4.qr;

/* loaded from: classes4.dex */
public final class w1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VipCardListUI f90015d;

    public w1(VipCardListUI vipCardListUI) {
        this.f90015d = vipCardListUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/v3/VipCardListUI$updateTopHeaderLayout$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        VipCardListUI vipCardListUI = this.f90015d;
        vipCardListUI.B = true;
        qr qrVar = vipCardListUI.G;
        kotlin.jvm.internal.o.d(qrVar);
        String str = qrVar.f408458d;
        qr qrVar2 = vipCardListUI.G;
        kotlin.jvm.internal.o.d(qrVar2);
        String str2 = qrVar2.f408459e;
        qr qrVar3 = vipCardListUI.G;
        kotlin.jvm.internal.o.d(qrVar3);
        um1.d.f(str, str2, qrVar3.f408460f);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19747, 1, 8);
        ie0.a.h(this, "com/tencent/mm/plugin/card/ui/v3/VipCardListUI$updateTopHeaderLayout$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
