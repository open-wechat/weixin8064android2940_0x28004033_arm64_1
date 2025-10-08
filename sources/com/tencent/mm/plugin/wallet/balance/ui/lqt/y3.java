package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import wq4.e25;

/* loaded from: classes10.dex */
public class y3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletLqtPlanAddUI f168433d;

    public y3(WalletLqtPlanAddUI walletLqtPlanAddUI) {
        this.f168433d = walletLqtPlanAddUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtPlanAddUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletLqtPlanAddUI walletLqtPlanAddUI = this.f168433d;
        if (walletLqtPlanAddUI.f167975x.isShown()) {
            walletLqtPlanAddUI.hideWcKb();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanAddUI", "click btn", null);
        WalletLqtPlanAddUI.Q6(walletLqtPlanAddUI);
        if (!walletLqtPlanAddUI.f167972u.isEnabled()) {
            ie0.a.h(this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtPlanAddUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        e25 e25Var = walletLqtPlanAddUI.I;
        if (e25Var == null || x8.K0(e25Var.f397861d)) {
            if (walletLqtPlanAddUI.D == 1) {
                walletLqtPlanAddUI.U6(0);
            } else {
                walletLqtPlanAddUI.U6(4);
            }
            ie0.a.h(this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtPlanAddUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(walletLqtPlanAddUI.getContext(), 1, 3);
        o3Var.m(walletLqtPlanAddUI.getString(R.string.f46344t6), walletLqtPlanAddUI.getString(R.string.f45981i9));
        v3 v3Var = new v3(walletLqtPlanAddUI, o3Var);
        w3 w3Var = new w3(walletLqtPlanAddUI, o3Var);
        o3Var.D = v3Var;
        o3Var.E = w3Var;
        View viewInflate = View.inflate(walletLqtPlanAddUI.getContext(), R.layout.bt7, null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.iu7);
        textView.setText(walletLqtPlanAddUI.getString(R.string.kpw));
        oj.o0(textView.getPaint(), 0.8f);
        o3Var.r(viewInflate);
        View viewInflate2 = View.inflate(walletLqtPlanAddUI.getContext(), R.layout.bt6, null);
        TextView textView2 = (TextView) viewInflate2.findViewById(R.id.iu6);
        oj.o0(textView2.getPaint(), 0.8f);
        String string = walletLqtPlanAddUI.getString(R.string.kpv, walletLqtPlanAddUI.I.f397861d);
        ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
        com.tencent.mm.wallet_core.ui.r1.y0(textView2, string, 0, com.tencent.mm.pluginsdk.ui.span.a0.i(walletLqtPlanAddUI, string).length(), new com.tencent.mm.wallet_core.ui.a0((com.tencent.mm.wallet_core.ui.z) new x3(walletLqtPlanAddUI), true), walletLqtPlanAddUI.getContext());
        o3Var.j(viewInflate2);
        o3Var.A();
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtPlanAddUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
