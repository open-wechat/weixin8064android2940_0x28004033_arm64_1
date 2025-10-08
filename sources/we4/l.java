package we4;

import android.content.DialogInterface;
import android.os.Bundle;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;

/* loaded from: classes10.dex */
public class l implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletBaseUI f391527d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f391528e;

    public l(m mVar, WalletBaseUI walletBaseUI) {
        this.f391528e = mVar;
        this.f391527d = walletBaseUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m mVar = this.f391528e;
        Bundle bundle = mVar.f200444c;
        WalletBaseUI walletBaseUI = this.f391527d;
        mVar.f(walletBaseUI, bundle);
        if (walletBaseUI.isTransparent()) {
            walletBaseUI.finish();
        }
        walletBaseUI.clearErr();
    }
}
