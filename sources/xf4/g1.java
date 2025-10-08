package xf4;

import android.content.DialogInterface;
import com.tencent.mm.plugin.wallet_core.ui.view.WalletPhoneInputView;

/* loaded from: classes4.dex */
public class g1 implements DialogInterface.OnClickListener {
    public g1(WalletPhoneInputView walletPhoneInputView) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
    }
}
