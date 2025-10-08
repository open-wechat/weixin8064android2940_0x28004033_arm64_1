package hp1;

import android.os.Handler;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;
import wq4.w35;
import wq4.ws;

/* loaded from: classes10.dex */
public class t4 implements com.tencent.mm.ui.widget.dialog.l3 {

    /* renamed from: a */
    public final /* synthetic */ ws f264090a;

    /* renamed from: b */
    public final /* synthetic */ WalletCollectQrCodeUI f264091b;

    public t4(WalletCollectQrCodeUI walletCollectQrCodeUI, ws wsVar) {
        this.f264091b = walletCollectQrCodeUI;
        this.f264090a = wsVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public void a() {
        w35 w35Var = this.f264090a.f413669g;
        int i16 = WalletCollectQrCodeUI.V;
        WalletCollectQrCodeUI walletCollectQrCodeUI = this.f264091b;
        walletCollectQrCodeUI.L6(w35Var, null);
        com.tencent.mm.ui.widget.dialog.o3 o3Var = walletCollectQrCodeUI.f91017J;
        if (o3Var != null && o3Var.h()) {
            walletCollectQrCodeUI.f91017J.z();
            walletCollectQrCodeUI.f91017J = null;
        }
        new Handler().postDelayed(new s4(this), 200L);
    }
}
