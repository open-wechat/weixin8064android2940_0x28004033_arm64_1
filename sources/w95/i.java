package w95;

import android.content.DialogInterface;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;

/* loaded from: classes10.dex */
public class i implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletBaseUI f390013d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f390014e;

    public i(WalletBaseUI walletBaseUI, int i16) {
        this.f390013d = walletBaseUI;
        this.f390014e = i16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        WalletBaseUI walletBaseUI = this.f390013d;
        com.tencent.mm.wallet_core.a.c(walletBaseUI, walletBaseUI.getInput(), this.f390014e);
        if (walletBaseUI.isTransparent() || walletBaseUI.getContentViewVisibility() != 0) {
            walletBaseUI.finish();
        }
    }
}
