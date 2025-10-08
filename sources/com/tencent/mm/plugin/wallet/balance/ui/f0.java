package com.tencent.mm.plugin.wallet.balance.ui;

import android.view.KeyEvent;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.platformtools.x8;
import tw4.u7;

/* loaded from: classes10.dex */
public class f0 implements TextView.OnEditorActionListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletBalanceFetchUI f167859d;

    public f0(WalletBalanceFetchUI walletBalanceFetchUI) {
        this.f167859d = walletBalanceFetchUI;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        String str;
        String str2;
        if (keyEvent != null && keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 66) {
            WalletBalanceFetchUI walletBalanceFetchUI = this.f167859d;
            walletBalanceFetchUI.f167758g = x8.F(walletBalanceFetchUI.f167761m.getText(), 0.0d);
            Bankcard bankcard = walletBalanceFetchUI.f167757f;
            if (bankcard != null) {
                String str3 = bankcard.field_bankcardType;
                str2 = bankcard.field_bindSerial;
                str = str3;
            } else {
                rf4.n nVarA = rf4.n.a();
                if (nVarA.b()) {
                    tw4.e1.r(walletBalanceFetchUI, nVarA.f345073b, walletBalanceFetchUI.getString(R.string.f46545yv));
                } else {
                    str = "";
                    str2 = str;
                }
            }
            Bankcard bankcard2 = walletBalanceFetchUI.f167757f;
            if (bankcard2 != null && !x8.K0(bankcard2.field_forbidWord)) {
                u7.makeText(walletBalanceFetchUI.getContext(), walletBalanceFetchUI.f167757f.field_forbidWord, 0).show();
            } else if (walletBalanceFetchUI.f167758g <= 0.0d || !walletBalanceFetchUI.f167761m.n()) {
                u7.makeText(walletBalanceFetchUI.getContext(), R.string.kfm, 0).show();
            } else if (walletBalanceFetchUI.f167758g > me4.f1.aa().da().f345170h.H2) {
                u7.makeText(walletBalanceFetchUI.getContext(), R.string.keq, 0).show();
            } else if (walletBalanceFetchUI.f167758g > me4.f1.aa().da().f345170h.J2) {
                u7.makeText(walletBalanceFetchUI.getContext(), R.string.ker, 0).show();
            } else {
                com.tencent.mm.wallet_core.b.a().getClass();
                com.tencent.mm.wallet_core.b.a().getClass();
                walletBalanceFetchUI.V6(21, walletBalanceFetchUI.f167758g, "1", str, str2, walletBalanceFetchUI.f167755J);
                walletBalanceFetchUI.hideWcKb();
            }
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr = new Object[4];
            objArr[0] = walletBalanceFetchUI.M;
            objArr[1] = 7;
            Bankcard bankcard3 = walletBalanceFetchUI.f167757f;
            objArr[2] = bankcard3 != null ? bankcard3.field_bankcardType : "";
            objArr[3] = bankcard3 != null ? bankcard3.field_bindSerial : "";
            g0Var.c(16398, objArr);
        }
        return true;
    }
}
