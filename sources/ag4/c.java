package ag4;

import android.content.DialogInterface;
import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import wq4.dy4;

/* loaded from: classes10.dex */
public class c implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ dy4 f3182d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletBaseUI f3183e;

    public c(dy4 dy4Var, WalletBaseUI walletBaseUI) {
        this.f3182d = dy4Var;
        this.f3183e = walletBaseUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        int i17 = this.f3182d.f397762h;
        WalletBaseUI walletBaseUI = this.f3183e;
        if (i17 == 14586999) {
            m2.j("MicroMsg.ECardUtil", "do end process", null);
            com.tencent.mm.wallet_core.h process = walletBaseUI.getProcess();
            if (process != null) {
                process.f(walletBaseUI, new Bundle());
            } else {
                walletBaseUI.finish();
            }
        } else if (i17 == 14586996) {
            m2.j("MicroMsg.ECardUtil", "back bank list", null);
            com.tencent.mm.wallet_core.h process2 = walletBaseUI.getProcess();
            if (process2 != null) {
                process2.c(walletBaseUI, 100);
            } else {
                walletBaseUI.finish();
            }
        }
        dialogInterface.dismiss();
    }
}
