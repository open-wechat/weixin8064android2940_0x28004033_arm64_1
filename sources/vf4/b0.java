package vf4;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.wallet_core.ui.cashier.WcPayCashierDialog;
import com.tencent.mm.wallet_core.ui.z1;

/* loaded from: classes10.dex */
public class b0 extends z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WcPayCashierDialog f381406d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(WcPayCashierDialog wcPayCashierDialog) {
        super(false);
        this.f381406d = wcPayCashierDialog;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) throws Resources.NotFoundException {
        int i16 = WcPayCashierDialog.f170166y0;
        this.f381406d.z();
    }
}
