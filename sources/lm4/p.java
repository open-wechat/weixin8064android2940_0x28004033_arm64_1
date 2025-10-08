package lm4;

import android.content.DialogInterface;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.plugin.wxcredit.ui.WalletWXCreditDetailUI;

/* loaded from: classes10.dex */
public class p implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletWXCreditDetailUI f298785d;

    public p(WalletWXCreditDetailUI walletWXCreditDetailUI) {
        this.f298785d = walletWXCreditDetailUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        WalletWXCreditDetailUI walletWXCreditDetailUI = this.f298785d;
        w95.b0 b0VarM6 = walletWXCreditDetailUI.M6();
        Bankcard bankcard = walletWXCreditDetailUI.f178329m;
        b0VarM6.d(new km4.i(bankcard.field_bankcardType, bankcard.C2), true);
    }
}
