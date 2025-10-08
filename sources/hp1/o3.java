package hp1;

import android.view.View;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;

/* loaded from: classes10.dex */
public class o3 implements com.tencent.mm.wallet_core.ui.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ep1.a3 f264032a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f264033b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ WalletCollectQrCodeUI f264034c;

    public o3(WalletCollectQrCodeUI walletCollectQrCodeUI, ep1.a3 a3Var, int i16) {
        this.f264034c = walletCollectQrCodeUI;
        this.f264032a = a3Var;
        this.f264033b = i16;
    }

    @Override // com.tencent.mm.wallet_core.ui.z
    public void onClick(View view) {
        ep1.a3 a3Var = this.f264032a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeUI", "click save code tv\uff0cusage_needed :%s", Boolean.valueOf(a3Var.N));
        WalletCollectQrCodeUI walletCollectQrCodeUI = this.f264034c;
        int i16 = walletCollectQrCodeUI.f91018e;
        int i17 = this.f264033b;
        if (i16 == 1 && a3Var.N) {
            walletCollectQrCodeUI.V6();
        } else {
            a3Var.f222670v = 2;
            walletCollectQrCodeUI.a7(i17, null);
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(25983, 6, Integer.valueOf(i17));
    }
}
