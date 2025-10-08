package lm4;

import android.content.DialogInterface;
import com.tencent.mm.plugin.wxcredit.ui.WalletWXCreditChangeAmountUI;

/* loaded from: classes10.dex */
public class n implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletWXCreditChangeAmountUI f298783d;

    public n(WalletWXCreditChangeAmountUI walletWXCreditChangeAmountUI) {
        this.f298783d = walletWXCreditChangeAmountUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f298783d.showVKB();
    }
}
