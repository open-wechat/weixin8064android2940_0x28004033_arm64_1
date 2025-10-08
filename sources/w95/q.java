package w95;

import android.content.DialogInterface;
import android.os.Bundle;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;

/* loaded from: classes10.dex */
public class q implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletBaseUI f390023d;

    public q(WalletBaseUI walletBaseUI) {
        this.f390023d = walletBaseUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("key_is_bind_bankcard", false);
        com.tencent.mm.wallet_core.a.k(this.f390023d, "wallet", "BindCardProcess", bundle, new p(this));
    }
}
