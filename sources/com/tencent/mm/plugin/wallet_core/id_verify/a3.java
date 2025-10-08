package com.tencent.mm.plugin.wallet_core.id_verify;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import wq4.qz5;

/* loaded from: classes10.dex */
public class a3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WcPayRealnameVerifyIdInputUI f169315d;

    public a3(WcPayRealnameVerifyIdInputUI wcPayRealnameVerifyIdInputUI) {
        this.f169315d = wcPayRealnameVerifyIdInputUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/id_verify/WcPayRealnameVerifyIdInputUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WcPayRealnameVerifyIdInputUI wcPayRealnameVerifyIdInputUI = this.f169315d;
        com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(wcPayRealnameVerifyIdInputUI.getContext(), 1, 2);
        o3Var.q(wcPayRealnameVerifyIdInputUI.H.f408600e);
        qz5 qz5Var = wcPayRealnameVerifyIdInputUI.H;
        o3Var.m(qz5Var.f408602g, qz5Var.f408604i);
        o2 o2Var = new o2(this, o3Var);
        p2 p2Var = new p2(this, o3Var);
        o3Var.D = o2Var;
        o3Var.E = p2Var;
        View viewInflate = LayoutInflater.from(wcPayRealnameVerifyIdInputUI.getContext()).inflate(R.layout.d9h, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(R.id.pqz)).setText(wcPayRealnameVerifyIdInputUI.H.f408601f);
        o3Var.j(viewInflate);
        o3Var.A();
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/id_verify/WcPayRealnameVerifyIdInputUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
