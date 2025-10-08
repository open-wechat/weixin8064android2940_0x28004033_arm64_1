package w95;

import android.content.DialogInterface;
import android.os.Bundle;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;

/* loaded from: classes10.dex */
public class m implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletBaseUI f390019d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f390020e;

    public m(WalletBaseUI walletBaseUI, int i16) {
        this.f390019d = walletBaseUI;
        this.f390020e = i16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        Bundle bundle = new Bundle();
        int i17 = this.f390020e;
        WalletBaseUI walletBaseUI = this.f390019d;
        com.tencent.mm.wallet_core.a.c(walletBaseUI, bundle, i17);
        if (walletBaseUI.isTransparent()) {
            walletBaseUI.finish();
        }
    }
}
