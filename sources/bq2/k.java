package bq2;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.fingerprint.faceid.auth.WalletFaceIdAuthUI;
import com.tencent.mm.sdk.platformtools.m2;
import jf4.e0;

/* loaded from: classes10.dex */
public class k extends n {

    /* renamed from: f */
    public boolean f17385f;

    public k(WalletFaceIdAuthUI walletFaceIdAuthUI) {
        super(walletFaceIdAuthUI);
        this.f17385f = true;
        i14.n.f266260a = 1;
    }

    @Override // bq2.n
    public void b() {
        m2.j("MicroMsg.WalletFaceIdAuthUI", "do prepare ", null);
        WalletFaceIdAuthUI walletFaceIdAuthUI = this.f17391d;
        walletFaceIdAuthUI.showProgress();
        this.f17389b.b(walletFaceIdAuthUI, new j(this), this.f17392e);
    }

    @Override // bq2.n
    public int c() {
        return 0;
    }

    @Override // bq2.n
    public boolean d() {
        return false;
    }

    @Override // bq2.n
    public void e() {
        m2.j("MicroMsg.WalletFaceIdAuthUI", "do verify face id", null);
        a();
    }

    @Override // bq2.n
    public void g() {
        j(false);
    }

    @Override // bq2.n
    public void h() {
        j(false);
    }

    @Override // bq2.n
    public boolean i(int i16, int i17, String str, n1 n1Var) {
        if (this.f17389b.onSceneEnd(i16, i17, str, n1Var)) {
            return true;
        }
        if (!(n1Var instanceof e0)) {
            return false;
        }
        WalletFaceIdAuthUI walletFaceIdAuthUI = this.f17391d;
        walletFaceIdAuthUI.hideProgress();
        j(true);
        if (this.f17385f) {
            co.a.makeText(walletFaceIdAuthUI, R.string.f_l, 0).show();
        }
        return true;
    }

    public final void j(boolean z16) {
        m2.j("MicroMsg.WalletFaceIdAuthUI", "do end process", null);
        Bundle bundle = new Bundle();
        if (z16) {
            bundle.putInt("key_process_result_code", -1);
        }
        com.tencent.mm.wallet_core.a.c(this.f17391d, bundle, 0);
    }
}
