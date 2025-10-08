package vf4;

import android.view.View;
import com.tencent.mm.plugin.wallet_core.ui.cashier.WcPayCashierDialog;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.z1;

/* loaded from: classes10.dex */
public class z extends z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WcPayCashierDialog f381471d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(WcPayCashierDialog wcPayCashierDialog) {
        super(false);
        this.f381471d = wcPayCashierDialog;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        m2.j("MicroMsg.WcPayCashierDialog", "click close icon", null);
        this.f381471d.cancel();
    }
}
