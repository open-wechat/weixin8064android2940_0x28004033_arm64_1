package hp1;

import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;
import wq4.w35;

/* loaded from: classes10.dex */
public class d5 implements com.tencent.mm.ui.widget.dialog.l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ep1.a3 f263902a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w35 f263903b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ WalletCollectQrCodeUI f263904c;

    public d5(WalletCollectQrCodeUI walletCollectQrCodeUI, ep1.a3 a3Var, w35 w35Var) {
        this.f263904c = walletCollectQrCodeUI;
        this.f263902a = a3Var;
        this.f263903b = w35Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public void a() {
        WalletCollectQrCodeUI walletCollectQrCodeUI = this.f263904c;
        walletCollectQrCodeUI.S = 1;
        this.f263902a.getClass();
        walletCollectQrCodeUI.L6(this.f263903b, null);
        walletCollectQrCodeUI.F.z();
        walletCollectQrCodeUI.F = null;
    }
}
