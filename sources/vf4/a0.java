package vf4;

import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.ui.cashier.WcPayCashierDialog;

/* loaded from: classes10.dex */
public class a0 implements z95.t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WcPayCashierDialog f381404a;

    public a0(WcPayCashierDialog wcPayCashierDialog) {
        this.f381404a = wcPayCashierDialog;
    }

    @Override // z95.t
    public void onInputValidChange(boolean z16) {
        WcPayCashierDialog wcPayCashierDialog = this.f381404a;
        if (z16) {
            WcPayCashierDialog.e(wcPayCashierDialog, wcPayCashierDialog.f170176o.getText(), wcPayCashierDialog.L, wcPayCashierDialog.N);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11977, 0, 0, 0, 0, 0, 0);
            return;
        }
        int pwdInputTextLength = wcPayCashierDialog.f170176o.getPwdInputTextLength();
        wcPayCashierDialog.f170176o.setContentDescription(wcPayCashierDialog.H.getString(R.string.l3p, pwdInputTextLength + ""));
    }
}
