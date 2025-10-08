package bq2;

import android.os.Bundle;
import android.view.MenuItem;
import com.tencent.mm.plugin.fingerprint.faceid.auth.WalletFaceIdAuthUI;

/* loaded from: classes10.dex */
public class d implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletFaceIdAuthUI f17378d;

    public d(WalletFaceIdAuthUI walletFaceIdAuthUI) {
        this.f17378d = walletFaceIdAuthUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        com.tencent.mm.wallet_core.a.c(this.f17378d, new Bundle(), 2000);
        return false;
    }
}
