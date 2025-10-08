package com.tencent.mm.plugin.wallet_index.ui;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.pluginsdk.ui.AutoLoginActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.b2;
import me4.f1;
import rf4.x1;
import rg0.j1;
import tw4.e1;
import vn.v1;

/* loaded from: classes10.dex */
public class WalletOpenFingerprintPayRedirectUI extends AutoLoginActivity implements com.tencent.mm.modelbase.u0 {

    /* renamed from: e, reason: collision with root package name */
    public Dialog f171078e = null;

    /* renamed from: f, reason: collision with root package name */
    public boolean f171079f = false;

    @Override // com.tencent.mm.pluginsdk.ui.AutoLoginActivity
    public void M6(com.tencent.mm.pluginsdk.ui.p pVar, Intent intent) {
        m2.j("MicroMsg.WalletOpenFingerprintPayRedirectUI", "postLogin, loginResult = " + pVar, null);
        int iOrdinal = pVar.ordinal();
        if (iOrdinal == 0) {
            m2.j("MicroMsg.WalletOpenFingerprintPayRedirectUI", "hy: login ok.", null);
            j1.i();
            j1.n().f345592b.g(new jf4.e0(null, 19));
            Dialog dialog = this.f171078e;
            if (dialog != null) {
                dialog.dismiss();
                this.f171078e = null;
            }
            this.f171078e = b2.j(this, true, false, new b0(this));
            return;
        }
        if (iOrdinal == 1 || iOrdinal == 2) {
            m2.e("MicroMsg.WalletOpenFingerprintPayRedirectUI", "postLogin fail, loginResult = " + pVar, null);
            O6(1, false, "");
        } else {
            m2.e("MicroMsg.WalletOpenFingerprintPayRedirectUI", "postLogin, unknown login result = " + pVar, null);
        }
        O6(2, true, getString(R.string.kea));
    }

    @Override // com.tencent.mm.pluginsdk.ui.AutoLoginActivity
    public boolean N6(Intent intent) {
        return true;
    }

    public final void O6(int i16, boolean z16, String str) {
        m2.e("MicroMsg.WalletOpenFingerprintPayRedirectUI", "hy: redirect to open fingerprint failed. errCode: %d", Integer.valueOf(i16));
        Dialog dialog = this.f171078e;
        if (dialog != null && dialog.isShowing()) {
            this.f171078e.dismiss();
            this.f171078e = null;
        }
        if (z16) {
            e1.F(this, str, "", false, new c0(this));
        } else {
            finish();
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.AutoLoginActivity, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.pluginsdk.ui.AutoLoginActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        j1.i();
        j1.n().f345592b.a(385, this);
    }

    @Override // com.tencent.mm.pluginsdk.ui.AutoLoginActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        j1.i();
        j1.n().f345592b.s(385, this);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var instanceof jf4.e0) {
            if (this.f171079f) {
                m2.s("MicroMsg.WalletOpenFingerprintPayRedirectUI", "hy: is already handled", null);
                return;
            }
            this.f171079f = true;
            if (i16 != 0 || i17 != 0) {
                m2.e("MicroMsg.WalletOpenFingerprintPayRedirectUI", "hy: bind query failed. inform fail.", null);
                O6(3, true, getString(R.string.kea));
                return;
            }
            m2.j("MicroMsg.WalletOpenFingerprintPayRedirectUI", "hy: bind query ok. start judge.", null);
            x1 x1VarDa = f1.aa().da();
            if (x1VarDa == null || !x1VarDa.w()) {
                m2.j("MicroMsg.WalletOpenFingerprintPayRedirectUI", "hy: not open wechat payment. hint bind bankcard", null);
                O6(5, true, getString(R.string.klw));
            } else if (!ze4.a.c() || v1.f384938f.f384980b != 1) {
                m2.e("MicroMsg.WalletOpenFingerprintPayRedirectUI", "hy: not support wechat fp pay or not allow", null);
                O6(6, true, getString(R.string.kly));
            } else {
                Intent intent = new Intent();
                intent.putExtra("key_is_from_system", true);
                oq4.l.j(this, "wallet", ".pwd.ui.WalletPasswordSettingUI", intent, null);
                finish();
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        Dialog dialog = this.f171078e;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        this.f171078e.dismiss();
        this.f171078e = null;
    }
}
