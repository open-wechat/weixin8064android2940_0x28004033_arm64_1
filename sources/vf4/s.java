package vf4;

import android.view.View;
import com.tencent.mm.plugin.wallet_core.ui.cashier.WcPayCashierDialog;
import com.tencent.mm.wallet_core.ui.z1;

/* loaded from: classes10.dex */
public class s extends z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WcPayCashierDialog f381461d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(WcPayCashierDialog wcPayCashierDialog) {
        super(false);
        this.f381461d = wcPayCashierDialog;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) throws Throwable {
        WcPayCashierDialog wcPayCashierDialog = this.f381461d;
        wcPayCashierDialog.j(false, 0, false, wcPayCashierDialog.N);
    }
}
