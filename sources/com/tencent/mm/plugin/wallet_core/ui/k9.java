package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class k9 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ Bankcard f170349d;

    /* renamed from: e */
    public final /* synthetic */ WalletVerifyCodeUI f170350e;

    public k9(WalletVerifyCodeUI walletVerifyCodeUI, Bankcard bankcard) {
        this.f170350e = walletVerifyCodeUI;
        this.f170349d = bankcard;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletVerifyCodeUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletVerifyCodeUI walletVerifyCodeUI = this.f170350e;
        com.tencent.mm.wallet_core.h process = walletVerifyCodeUI.getProcess();
        if (walletVerifyCodeUI.f170091u && process != null && "PayProcess".equals(process.e())) {
            Bankcard bankcard = this.f170349d;
            int i16 = bankcard != null ? bankcard.E0() ? 1 : bankcard.K0() ? 3 : 2 : 0;
            com.tencent.mm.ui.widget.dialog.f0 f0Var = new com.tencent.mm.ui.widget.dialog.f0(walletVerifyCodeUI.getContext());
            f0Var.g(R.string.l0l);
            String string = walletVerifyCodeUI.getString(R.string.l0k, walletVerifyCodeUI.M6());
            com.tencent.mm.ui.widget.dialog.a aVar = f0Var.f198396b;
            aVar.f198335s = string;
            aVar.A = true;
            f0Var.f(R.string.l0j);
            f0Var.e(R.string.l0i);
            aVar.E = new g9(this, i16);
            aVar.F = new h9(this, i16);
            f0Var.h();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15443, 1);
            walletVerifyCodeUI.f170091u = false;
        } else {
            walletVerifyCodeUI.N6();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletVerifyCodeUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
