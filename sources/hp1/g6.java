package hp1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;
import wq4.ba4;
import wq4.ft3;

/* loaded from: classes6.dex */
public final class g6 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletCollectQrCodeUI f263937d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ep1.a3 f263938e;

    public g6(WalletCollectQrCodeUI walletCollectQrCodeUI, ep1.a3 a3Var) {
        this.f263937d = walletCollectQrCodeUI;
        this.f263938e = a3Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        ba4 ba4Var;
        WalletCollectQrCodeUI walletCollectQrCodeUI = this.f263937d;
        g4Var.f(0, walletCollectQrCodeUI.getString(R.string.b_7));
        ft3 ft3VarA = l6.f264005a.a(this.f263938e);
        String string = (ft3VarA == null || (ba4Var = ft3VarA.f399363e) == null) ? null : ba4Var.f395390e;
        if (string == null) {
            string = walletCollectQrCodeUI != null ? walletCollectQrCodeUI.getString(R.string.n8z) : null;
            if (string == null) {
                string = "";
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeUIHelp", "getReceiptSettingText result: ".concat(string), null);
        g4Var.f(1, string);
    }
}
