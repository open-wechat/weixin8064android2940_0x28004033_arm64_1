package bq2;

import android.view.View;
import com.tencent.mm.plugin.fingerprint.faceid.auth.WalletFaceIdDialog;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.z1;

/* loaded from: classes14.dex */
public class o extends z1 {

    /* renamed from: d */
    public final /* synthetic */ WalletFaceIdDialog f17393d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(WalletFaceIdDialog walletFaceIdDialog) {
        super(false);
        this.f17393d = walletFaceIdDialog;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        WalletFaceIdDialog walletFaceIdDialog = this.f17393d;
        w wVar = walletFaceIdDialog.f128797n;
        wVar.getClass();
        m2.j("MicroMsg.WalletFaceIdDialog", "click left btn", null);
        if (wVar.f17407i) {
            wVar.b(-1);
        } else {
            wVar.a();
        }
        walletFaceIdDialog.dismiss();
    }
}
