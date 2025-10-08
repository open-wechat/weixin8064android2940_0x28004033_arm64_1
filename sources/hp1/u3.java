package hp1;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;
import java.util.List;

/* loaded from: classes10.dex */
public class u3 implements com.tencent.mm.wallet_core.ui.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f264102a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f264103b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ WalletCollectQrCodeUI f264104c;

    public u3(WalletCollectQrCodeUI walletCollectQrCodeUI, int i16, List list) {
        this.f264104c = walletCollectQrCodeUI;
        this.f264102a = i16;
        this.f264103b = list;
    }

    @Override // com.tencent.mm.wallet_core.ui.z
    public void onClick(View view) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeUI", "click more tv", null);
        WalletCollectQrCodeUI walletCollectQrCodeUI = this.f264104c;
        walletCollectQrCodeUI.I = new com.tencent.mm.ui.widget.dialog.i1((Context) walletCollectQrCodeUI.getContext(), 1, false);
        com.tencent.mm.ui.widget.dialog.i1 i1Var = walletCollectQrCodeUI.I;
        i1Var.f198461i = new s3(this);
        i1Var.f198469q = new t3(this);
        i1Var.u();
    }
}
