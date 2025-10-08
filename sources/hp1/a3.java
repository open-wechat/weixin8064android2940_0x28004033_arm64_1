package hp1;

import android.content.DialogInterface;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeSettingUI;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class a3 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ep1.t1 f263861d;

    /* renamed from: e */
    public final /* synthetic */ WalletCollectQrCodeSettingUI f263862e;

    public a3(WalletCollectQrCodeSettingUI walletCollectQrCodeSettingUI, ep1.t1 t1Var) {
        this.f263862e = walletCollectQrCodeSettingUI;
        this.f263861d = t1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        ep1.t1 t1Var = this.f263861d;
        if (x8.K0(t1Var.f222850p)) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeSettingUI", "goto h5: %s", t1Var.f222850p);
        com.tencent.mm.wallet_core.ui.r1.Y(this.f263862e.getContext(), t1Var.f222850p, true);
    }
}
