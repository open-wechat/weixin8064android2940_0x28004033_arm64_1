package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import wq4.r86;
import wq4.t86;
import wq4.w45;

/* loaded from: classes8.dex */
public class a0 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ WalletLqtBalanceAutoTransferUI f168069a;

    public a0(WalletLqtBalanceAutoTransferUI walletLqtBalanceAutoTransferUI) {
        this.f168069a = walletLqtBalanceAutoTransferUI;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtBalanceAutoTransferUI", "qry back: %s, %s, %s", Integer.valueOf(fVar.f66521b), Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66520a));
        int i16 = fVar.f66520a;
        WalletLqtBalanceAutoTransferUI walletLqtBalanceAutoTransferUI = this.f168069a;
        if (i16 != 0 || fVar.f66521b != 0) {
            com.tencent.mm.wallet_core.ui.r1.M(walletLqtBalanceAutoTransferUI.getContext(), fVar.f66522c);
            return null;
        }
        com.tencent.mm.plugin.wallet.balance.model.lqt.b3.c(((w45) fVar.f66523d).f413160o);
        w45 w45Var = (w45) fVar.f66523d;
        if (w45Var.f413152d != 0) {
            com.tencent.mm.wallet_core.ui.r1.O(walletLqtBalanceAutoTransferUI.getContext(), ((w45) fVar.f66523d).f413153e);
            return null;
        }
        walletLqtBalanceAutoTransferUI.f167914r = w45Var.f413158m;
        walletLqtBalanceAutoTransferUI.f167915s = w45Var.f413159n;
        walletLqtBalanceAutoTransferUI.f167908i.setText(w45Var.f413154f);
        walletLqtBalanceAutoTransferUI.f167909m.setText(w45Var.f413155g);
        wq4.e1 e1Var = w45Var.f413156h;
        if (e1Var != null) {
            walletLqtBalanceAutoTransferUI.f167905f.setText(e1Var.f397827d);
            int i17 = w45Var.f413156h.f397828e;
            if (i17 == 0) {
                walletLqtBalanceAutoTransferUI.O6();
            } else if (i17 == 1) {
                walletLqtBalanceAutoTransferUI.N6();
            } else if (i17 == 2) {
                walletLqtBalanceAutoTransferUI.f167904e.setCheck(false);
                walletLqtBalanceAutoTransferUI.f167904e.setEnabled(false);
                View view = walletLqtBalanceAutoTransferUI.f167916t;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtBalanceAutoTransferUI", "setAcctountDisabled", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtBalanceAutoTransferUI", "setAcctountDisabled", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                walletLqtBalanceAutoTransferUI.L6();
            }
        }
        r86 r86Var = w45Var.f413157i;
        if (r86Var == null) {
            return null;
        }
        walletLqtBalanceAutoTransferUI.f167906g.setText(r86Var.f408878d);
        t86 t86Var = w45Var.f413157i.f408879e;
        if (t86Var == null) {
            return null;
        }
        walletLqtBalanceAutoTransferUI.getClass();
        walletLqtBalanceAutoTransferUI.f167912p = t86Var.f410587d / 60;
        walletLqtBalanceAutoTransferUI.f167907h.setText(walletLqtBalanceAutoTransferUI.M6(t86Var, R.string.kop));
        return null;
    }
}
