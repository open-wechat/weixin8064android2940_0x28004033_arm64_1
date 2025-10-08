package bq2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fingerprint.faceid.auth.WalletFaceIdDialog;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.z1;

/* loaded from: classes14.dex */
public class p extends z1 {

    /* renamed from: d */
    public final /* synthetic */ WalletFaceIdDialog f17394d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(WalletFaceIdDialog walletFaceIdDialog) {
        super(false);
        this.f17394d = walletFaceIdDialog;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        w wVar = this.f17394d.f128797n;
        wVar.getClass();
        m2.j("MicroMsg.WalletFaceIdDialog", "click right btn", null);
        WalletFaceIdDialog walletFaceIdDialog = wVar.f17402d;
        walletFaceIdDialog.f128792f.setEnabled(false);
        walletFaceIdDialog.f128791e.setText(R.string.c8r);
        walletFaceIdDialog.f128791e.post(new r(walletFaceIdDialog));
        wVar.c();
    }
}
