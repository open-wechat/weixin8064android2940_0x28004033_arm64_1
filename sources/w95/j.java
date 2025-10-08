package w95;

import android.content.DialogInterface;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;

/* loaded from: classes10.dex */
public class j implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletBaseUI f390015d;

    public j(WalletBaseUI walletBaseUI) {
        this.f390015d = walletBaseUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        WalletBaseUI walletBaseUI = this.f390015d;
        if (walletBaseUI.isTransparent()) {
            walletBaseUI.finish();
        }
    }
}
