package we4;

import android.content.DialogInterface;
import android.os.Bundle;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;

/* loaded from: classes10.dex */
public class f implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletBaseUI f391521d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f391522e;

    public f(h hVar, WalletBaseUI walletBaseUI) {
        this.f391522e = hVar;
        this.f391521d = walletBaseUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        h hVar = this.f391522e;
        Bundle bundle = hVar.f200444c;
        WalletBaseUI walletBaseUI = this.f391521d;
        hVar.f(walletBaseUI, bundle);
        if (walletBaseUI.isTransparent()) {
            walletBaseUI.finish();
        }
        walletBaseUI.clearErr();
    }
}
