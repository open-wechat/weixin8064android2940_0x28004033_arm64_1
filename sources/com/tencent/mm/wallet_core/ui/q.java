package com.tencent.mm.wallet_core.ui;

import android.view.View;
import java.util.ArrayList;
import tw4.d5;

/* loaded from: classes7.dex */
public class q implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ w f200856d;

    public q(w wVar) {
        this.f200856d = wVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/wallet_core/ui/OfflinePopupWindow$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w wVar = this.f200856d;
        d5 d5Var = wVar.f200895h;
        if (d5Var != null && d5Var.isShowing()) {
            wVar.f200895h.dismiss();
        }
        ie0.a.h(this, "com/tencent/mm/wallet_core/ui/OfflinePopupWindow$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
