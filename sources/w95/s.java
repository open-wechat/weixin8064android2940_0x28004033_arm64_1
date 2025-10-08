package w95;

import android.content.DialogInterface;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;

/* loaded from: classes10.dex */
public class s implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletBaseUI f390026d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f390027e;

    public s(WalletBaseUI walletBaseUI, int i16) {
        this.f390026d = walletBaseUI;
        this.f390027e = i16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        WalletBaseUI walletBaseUI = this.f390026d;
        com.tencent.mm.wallet_core.a.c(walletBaseUI, walletBaseUI.getInput(), this.f390027e);
        if (walletBaseUI.isTransparent()) {
            walletBaseUI.finish();
        }
    }
}
