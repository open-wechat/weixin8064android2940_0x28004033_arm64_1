package hp1;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;
import wq4.e85;
import wq4.g85;

/* loaded from: classes6.dex */
public class p3 implements com.tencent.mm.wallet_core.ui.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f264045a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ep1.a3 f264046b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ WalletCollectQrCodeUI f264047c;

    public p3(WalletCollectQrCodeUI walletCollectQrCodeUI, int i16, ep1.a3 a3Var) {
        this.f264047c = walletCollectQrCodeUI;
        this.f264045a = i16;
        this.f264046b = a3Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z
    public void onClick(View view) throws ClassNotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeUI", "click set money tv", null);
        ep1.a3 a3Var = this.f264046b;
        int i16 = this.f264045a;
        if (i16 == 1) {
            if (view == null || a3Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e("WalletCollectQrCode", "handlePersonalCodeClick: \u53c2\u6570\u4e3a\u7a7a view=" + view + ", dataModel=" + a3Var, null);
            } else {
                Context context = view.getContext();
                WalletCollectQrCodeUI walletCollectQrCodeUI = context instanceof WalletCollectQrCodeUI ? (WalletCollectQrCodeUI) context : null;
                if (walletCollectQrCodeUI == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletCollectQrCodeUIHelp", "Invalid context type, expected WalletCollectQrCodeUI", null);
                } else {
                    g85 g85Var = a3Var.f222650b0;
                    boolean z16 = g85Var != null ? g85Var.f399717d : false;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeUIHelp", "checkIfNeedShowSheetForPersonal: " + z16, null);
                    if (z16) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeUIHelp", "showReceiptSettingSheetForPersonal", null);
                        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) walletCollectQrCodeUI, 1, false);
                        i1Var.f198461i = new k6(walletCollectQrCodeUI, a3Var, i16);
                        i1Var.u();
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(25983, 22, Integer.valueOf(i16));
                    } else {
                        walletCollectQrCodeUI.E7(a3Var, i16);
                    }
                }
            }
        } else if (view == null || a3Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("WalletCollectQrCode", "handlePersonalCodeClick:  view=" + view + ", dataModel=" + a3Var, null);
        } else {
            Context context2 = view.getContext();
            WalletCollectQrCodeUI walletCollectQrCodeUI2 = context2 instanceof WalletCollectQrCodeUI ? (WalletCollectQrCodeUI) context2 : null;
            if (walletCollectQrCodeUI2 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletCollectQrCodeUIHelp", "Invalid context type, expected WalletCollectQrCodeUI", null);
            } else {
                e85 e85Var = a3Var.f222648a0;
                boolean z17 = e85Var != null ? e85Var.f398031d : false;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeUIHelp", "checkIfNeedShowSheet: " + z17, null);
                if (z17) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeUIHelp", "showReceiptSettingSheet", null);
                    com.tencent.mm.ui.widget.dialog.i1 i1Var2 = new com.tencent.mm.ui.widget.dialog.i1((Context) walletCollectQrCodeUI2, 1, false);
                    i1Var2.f198461i = new g6(walletCollectQrCodeUI2, a3Var);
                    i1Var2.f198469q = new h6(walletCollectQrCodeUI2, a3Var, i16);
                    i1Var2.u();
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(25983, 22, Integer.valueOf(i16));
                } else {
                    walletCollectQrCodeUI2.E7(a3Var, i16);
                }
            }
        }
        this.f264047c.T = 3;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(25983, 3, Integer.valueOf(i16));
    }
}
