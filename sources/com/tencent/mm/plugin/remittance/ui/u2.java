package com.tencent.mm.plugin.remittance.ui;

import android.view.View;
import java.util.ArrayList;
import wq4.ko;

/* loaded from: classes10.dex */
public final class u2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ f3 f148663d;

    /* renamed from: e */
    public final /* synthetic */ ko f148664e;

    public u2(f3 f3Var, ko koVar) {
        this.f148663d = f3Var;
        this.f148664e = koVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/remittance/ui/RemittanceDetailReceiveAccountInfoAdapter$onBindViewHolder$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        f3 f3Var = this.f148663d;
        com.tencent.mm.plugin.wallet_core.utils.y1.c(f3Var.f148394d, this.f148664e.f403296e, null);
        f3Var.f148404q = true;
        ie0.a.h(this, "com/tencent/mm/plugin/remittance/ui/RemittanceDetailReceiveAccountInfoAdapter$onBindViewHolder$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
