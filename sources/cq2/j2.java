package cq2;

import android.os.Bundle;
import com.tencent.mm.plugin.fingerprint.faceid.auth.WalletFaceIdDialog;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;

@cv4.b
/* loaded from: classes10.dex */
public class j2 extends bv4.w implements e1 {
    public void aa(MMActivity mMActivity, bq2.a aVar, Bundle bundle) {
        WalletFaceIdDialog walletFaceIdDialog = new WalletFaceIdDialog(mMActivity, aVar, bundle);
        walletFaceIdDialog.setCancelable(false);
        mMActivity.getLifecycle().a(walletFaceIdDialog);
        walletFaceIdDialog.show();
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean da(android.app.Activity r22) {
        /*
            Method dump skipped, instructions count: 782
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cq2.j2.da(android.app.Activity):boolean");
    }

    public final boolean fa() {
        boolean z16 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_soter_adopt_to_android12_by_device, 0) == 1 || v55.c1.f378898a.i(v55.y.RepairerConfig_Pay_UseBiometricPrompt_Int, 0) == 1;
        m2.j("MicroMsg.WalletSoterService", "use biometric prompt: %s", Boolean.valueOf(z16));
        return z16;
    }
}
