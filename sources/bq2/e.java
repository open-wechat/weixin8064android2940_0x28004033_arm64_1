package bq2;

import android.view.View;
import com.tencent.mm.plugin.fingerprint.faceid.auth.WalletFaceIdAuthUI;
import com.tencent.mm.wallet_core.ui.z1;

/* loaded from: classes10.dex */
public class e extends z1 {

    /* renamed from: d */
    public final /* synthetic */ WalletFaceIdAuthUI f17379d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(WalletFaceIdAuthUI walletFaceIdAuthUI) {
        super(false);
        this.f17379d = walletFaceIdAuthUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        this.f17379d.f128786f.e();
    }
}
