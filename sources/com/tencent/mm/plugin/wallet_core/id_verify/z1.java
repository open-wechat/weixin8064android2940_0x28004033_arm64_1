package com.tencent.mm.plugin.wallet_core.id_verify;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class z1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WcPayRealnameVerifyCodeUI f169518d;

    public z1(WcPayRealnameVerifyCodeUI wcPayRealnameVerifyCodeUI) {
        this.f169518d = wcPayRealnameVerifyCodeUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/id_verify/WcPayRealnameVerifyCodeUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WcPayRealnameVerifyCodeUI wcPayRealnameVerifyCodeUI = this.f169518d;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) wcPayRealnameVerifyCodeUI.getContext(), 1, false);
        View viewInflate = wcPayRealnameVerifyCodeUI.getLayoutInflater().inflate(R.layout.d9b, (ViewGroup) null);
        ((Button) viewInflate.findViewById(R.id.h5h)).setOnClickListener(new x1(this, i1Var));
        i1Var.f198461i = new y1(this, i1Var, viewInflate);
        i1Var.e(true);
        i1Var.u();
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/id_verify/WcPayRealnameVerifyCodeUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
