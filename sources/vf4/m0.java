package vf4;

import android.view.View;
import com.tencent.mm.plugin.wallet_core.ui.cashier.WcPayCashierFingerprintDialog;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.z1;

/* loaded from: classes10.dex */
public class m0 extends z1 {

    /* renamed from: d */
    public final /* synthetic */ WcPayCashierFingerprintDialog f381446d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(WcPayCashierFingerprintDialog wcPayCashierFingerprintDialog) {
        super(false);
        this.f381446d = wcPayCashierFingerprintDialog;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        m2.j("MicroMsg.WcPayCashierFingerprintDialog", "click back icon", null);
        this.f381446d.cancel();
    }
}
