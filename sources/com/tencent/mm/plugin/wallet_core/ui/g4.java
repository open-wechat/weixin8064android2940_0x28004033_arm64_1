package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class g4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m4 f170253d;

    public g4(m4 m4Var) {
        this.f170253d = m4Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletFavorDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m4 m4Var = this.f170253d;
        j4 j4Var = m4Var.f170461i;
        if (j4Var != null) {
            rf4.o0 o0Var = j4Var.f170325g;
            m4Var.f170462m.a(m4Var.f170460h.g(o0Var.a(o0Var.f345082c, -1)));
        }
        m4Var.dismiss();
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletFavorDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
