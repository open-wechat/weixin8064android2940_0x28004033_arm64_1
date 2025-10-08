package vf4;

import android.content.DialogInterface;
import com.tencent.mm.plugin.wallet_core.ui.cashier.WcPayCashierDialog;

/* loaded from: classes10.dex */
public class m implements DialogInterface.OnShowListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WcPayCashierDialog f381445d;

    public m(WcPayCashierDialog wcPayCashierDialog) {
        this.f381445d = wcPayCashierDialog;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public void onShow(DialogInterface dialogInterface) throws Throwable {
        WcPayCashierDialog wcPayCashierDialog = this.f381445d;
        wcPayCashierDialog.j(false, 0, true, wcPayCashierDialog.N);
        wcPayCashierDialog.setOnShowListener(null);
    }
}
