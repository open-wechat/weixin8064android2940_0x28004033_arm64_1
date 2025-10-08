package pe4;

import android.content.DialogInterface;
import android.os.Bundle;
import com.tencent.live.TXLivePluginDef;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;

/* loaded from: classes10.dex */
public class g implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletBaseUI f326766d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f326767e;

    public g(u uVar, WalletBaseUI walletBaseUI) {
        this.f326767e = uVar;
        this.f326766d = walletBaseUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        u uVar = this.f326767e;
        uVar.f200444c.putInt("key_err_code", TXLivePluginDef.ErrorCode.CODE_PLATFORMVIEWNOTFOUND);
        Bundle bundle = uVar.f200444c;
        WalletBaseUI walletBaseUI = this.f326766d;
        uVar.o(walletBaseUI, 0, bundle);
        if (walletBaseUI.isTransparent()) {
            walletBaseUI.finish();
        }
    }
}
