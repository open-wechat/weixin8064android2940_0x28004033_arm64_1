package hp1;

import android.view.View;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;

/* loaded from: classes10.dex */
public class r3 implements com.tencent.mm.wallet_core.ui.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ep1.a3 f264067a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f264068b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ WalletCollectQrCodeUI f264069c;

    public r3(WalletCollectQrCodeUI walletCollectQrCodeUI, ep1.a3 a3Var, int i16) {
        this.f264069c = walletCollectQrCodeUI;
        this.f264067a = a3Var;
        this.f264068b = i16;
    }

    @Override // com.tencent.mm.wallet_core.ui.z
    public void onClick(View view) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeUI", "click clear money tv", null);
        ep1.a3 a3Var = this.f264067a;
        WalletCollectQrCodeUI walletCollectQrCodeUI = this.f264069c;
        walletCollectQrCodeUI.v7(a3Var);
        int i16 = this.f264068b;
        walletCollectQrCodeUI.t7(i16);
        walletCollectQrCodeUI.A7(i16);
        walletCollectQrCodeUI.Y6(i16, true);
    }
}
