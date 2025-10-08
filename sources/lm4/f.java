package lm4;

import android.content.DialogInterface;
import com.tencent.mm.plugin.wxcredit.ui.WalletWXCreditChangeAmountUI;

/* loaded from: classes10.dex */
public class f implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletWXCreditChangeAmountUI f298775d;

    public f(WalletWXCreditChangeAmountUI walletWXCreditChangeAmountUI) {
        this.f298775d = walletWXCreditChangeAmountUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        WalletWXCreditChangeAmountUI walletWXCreditChangeAmountUI = this.f298775d;
        com.tencent.mm.wallet_core.h hVarG = com.tencent.mm.wallet_core.a.g(walletWXCreditChangeAmountUI);
        if (hVarG != null) {
            hVarG.f(walletWXCreditChangeAmountUI, walletWXCreditChangeAmountUI.getInput());
        } else {
            walletWXCreditChangeAmountUI.finish();
        }
    }
}
