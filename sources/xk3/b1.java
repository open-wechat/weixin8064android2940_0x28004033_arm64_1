package xk3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitMoneyInputUI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import wq4.ff5;
import wq4.n6;

/* loaded from: classes10.dex */
public class b1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n6 f424458d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ vk3.m f424459e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BankRemitMoneyInputUI f424460f;

    public b1(BankRemitMoneyInputUI bankRemitMoneyInputUI, n6 n6Var, vk3.m mVar) {
        this.f424460f = bankRemitMoneyInputUI;
        this.f424458d = n6Var;
        this.f424459e = mVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        n6 n6Var = this.f424458d;
        boolean zK0 = x8.K0(n6Var.f405412h);
        BankRemitMoneyInputUI bankRemitMoneyInputUI = this.f424460f;
        if (!zK0) {
            if (x8.K0(n6Var.f405412h)) {
                return;
            }
            com.tencent.mm.wallet_core.ui.r1.Y(bankRemitMoneyInputUI.getContext(), n6Var.f405412h, false);
        } else {
            if (((WalletBaseUI) bankRemitMoneyInputUI).mKindaEnable) {
                bankRemitMoneyInputUI.showLoading();
            }
            ff5 ff5Var = this.f424459e.f383968s;
            BankRemitMoneyInputUI.M6(bankRemitMoneyInputUI, ff5Var.f399025f, ff5Var.f399028i, ff5Var.f399029m, ff5Var.f399027h);
        }
    }
}
