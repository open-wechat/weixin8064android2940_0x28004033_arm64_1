package hf4;

import android.content.DialogInterface;
import android.os.Bundle;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;

/* loaded from: classes10.dex */
public class a implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletBaseUI f261278d;

    /* renamed from: e */
    public final /* synthetic */ b f261279e;

    public a(b bVar, WalletBaseUI walletBaseUI) {
        this.f261279e = bVar;
        this.f261278d = walletBaseUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        b bVar = this.f261279e;
        Bundle bundle = bVar.f200444c;
        WalletBaseUI walletBaseUI = this.f261278d;
        bVar.f(walletBaseUI, bundle);
        if (walletBaseUI.isTransparent()) {
            walletBaseUI.finish();
        }
        walletBaseUI.clearErr();
    }
}
