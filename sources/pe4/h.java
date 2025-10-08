package pe4;

import android.content.DialogInterface;
import android.os.Bundle;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;

/* loaded from: classes10.dex */
public class h implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletBaseUI f326768d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f326769e;

    public h(u uVar, WalletBaseUI walletBaseUI) {
        this.f326769e = uVar;
        this.f326768d = walletBaseUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        u uVar = this.f326769e;
        Bundle bundle = uVar.f200444c;
        WalletBaseUI walletBaseUI = this.f326768d;
        uVar.f(walletBaseUI, bundle);
        if (walletBaseUI.isTransparent()) {
            walletBaseUI.finish();
        }
    }
}
