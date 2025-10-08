package com.tencent.mm.plugin.wallet_core.utils;

import android.view.View;
import com.tencent.mm.ui.widget.dialog.o3;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class h0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ o3 f170867d;

    public h0(k0 k0Var, o3 o3Var) {
        this.f170867d = o3Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/utils/WCPayInterceptWinLogic$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o3 o3Var = this.f170867d;
        if (o3Var != null) {
            o3Var.z();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/utils/WCPayInterceptWinLogic$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
