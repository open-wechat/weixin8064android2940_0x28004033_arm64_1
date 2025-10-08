package hp1;

import android.os.Handler;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;
import wq4.w35;
import wq4.ws;

/* loaded from: classes10.dex */
public class v4 implements com.tencent.mm.ui.widget.dialog.l3 {

    /* renamed from: a */
    public final /* synthetic */ ws f264112a;

    /* renamed from: b */
    public final /* synthetic */ WalletCollectQrCodeUI f264113b;

    public v4(WalletCollectQrCodeUI walletCollectQrCodeUI, ws wsVar) {
        this.f264113b = walletCollectQrCodeUI;
        this.f264112a = wsVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public void a() {
        new Handler().postDelayed(new u4(this), 200L);
        w35 w35Var = this.f264112a.f413670h;
        int i16 = WalletCollectQrCodeUI.V;
        WalletCollectQrCodeUI walletCollectQrCodeUI = this.f264113b;
        walletCollectQrCodeUI.L6(w35Var, null);
        com.tencent.mm.ui.widget.dialog.o3 o3Var = walletCollectQrCodeUI.f91017J;
        if (o3Var == null || !o3Var.h()) {
            return;
        }
        walletCollectQrCodeUI.f91017J.z();
        walletCollectQrCodeUI.f91017J = null;
    }
}
