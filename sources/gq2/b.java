package gq2;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.plugin.fingerprint.faceid.auth.WalletFaceIdAuthUI;
import com.tencent.mm.plugin.fingerprint.ui.FingerPrintAuthUI;
import com.tencent.mm.plugin.fingerprint.ui.WalletOpenTouchPayApi31UI;
import com.tencent.mm.plugin.wallet_core.ui.WalletCheckPwdUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes10.dex */
public class b extends com.tencent.mm.wallet_core.h {

    /* renamed from: d, reason: collision with root package name */
    public String f255364d = "";

    /* renamed from: e, reason: collision with root package name */
    public boolean f255365e = true;

    @Override // com.tencent.mm.wallet_core.h
    public com.tencent.mm.wallet_core.h A(Activity activity, Bundle bundle) {
        m2.j("MicroMsg.FingerPrintAuthProcess", "FingerPrintAuthProcess start,forward to WalletCheckPwdUI", null);
        this.f255365e = bundle.getBoolean("key_show_succ_toast");
        B(activity, WalletCheckPwdUI.class, bundle);
        return this;
    }

    @Override // com.tencent.mm.wallet_core.h
    public void c(Activity activity, int i16) {
        f(activity, new Bundle());
    }

    @Override // com.tencent.mm.wallet_core.h
    public String e() {
        return "FingerprintAuth";
    }

    @Override // com.tencent.mm.wallet_core.h
    public void f(Activity activity, Bundle bundle) {
        Intent intent = new Intent();
        m2.j("MicroMsg.FingerPrintAuthProcess", "FingerPrintAuthProcess end", null);
        if (!x8.K0(this.f255364d)) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putString("token", this.f255364d);
        }
        if (this.f200444c.getInt("open_scene", 0) == 1) {
            k(activity, "wallet", ".pwd.ui.WalletBiometricPaySettingsUI", 0, intent, true);
        } else {
            l(activity, 0, bundle);
        }
    }

    @Override // com.tencent.mm.wallet_core.h
    public void o(Activity activity, int i16, Bundle bundle) {
        if (!(activity instanceof WalletCheckPwdUI)) {
            if (activity instanceof FingerPrintAuthUI) {
                f(activity, bundle);
                return;
            } else {
                if (activity instanceof WalletFaceIdAuthUI) {
                    f(activity, bundle);
                    return;
                }
                return;
            }
        }
        if (bundle != null) {
            this.f255364d = bundle.getString("key_bind_card_user_token", "");
        }
        m2.j("MicroMsg.FingerPrintAuthProcess", "forward to FingerPrintAuthUI", null);
        if (this.f200444c.getInt("key_open_biometric_type") != 1) {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("key_scene", 0);
            bundle2.putBoolean("key_show_succ_toast", this.f255365e);
            C(activity, WalletFaceIdAuthUI.class, bundle, bundle2);
            return;
        }
        boolean z16 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_soter_adopt_to_android12_by_device, 0) == 1 || v55.c1.f378898a.i(v55.y.RepairerConfig_Pay_UseBiometricPrompt_Int, 0) == 1;
        m2.j("MicroMsg.FingerPrintAuthProcess", "use biometric prompt: %s", Boolean.valueOf(z16));
        if (z16) {
            B(activity, WalletOpenTouchPayApi31UI.class, bundle);
            return;
        }
        if (bundle != null) {
            bundle.putBoolean("key_show_succ_toast", this.f255365e);
        }
        B(activity, FingerPrintAuthUI.class, bundle);
    }

    @Override // com.tencent.mm.wallet_core.h
    public w95.g p(MMActivity mMActivity, w95.b0 b0Var) {
        if (mMActivity instanceof WalletCheckPwdUI) {
            return new a(this, mMActivity, b0Var);
        }
        return null;
    }

    @Override // com.tencent.mm.wallet_core.h
    public boolean t(Activity activity, Bundle bundle) {
        return false;
    }
}
