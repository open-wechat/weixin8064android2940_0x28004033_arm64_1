package bq2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.fingerprint.faceid.auth.WalletFaceIdAuthUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class j implements fq2.b {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f17384d;

    public j(k kVar) {
        this.f17384d = kVar;
    }

    @Override // fq2.b
    public void e(int i16, String str) {
        m2.j("MicroMsg.WalletFaceIdAuthUI", "prepared finish: %s, %s", Integer.valueOf(i16), str);
        k kVar = this.f17384d;
        kVar.f17391d.hideProgress();
        if (i16 == 0) {
            kVar.f17391d.f128785e.setEnabled(true);
        } else {
            WalletFaceIdAuthUI walletFaceIdAuthUI = kVar.f17391d;
            walletFaceIdAuthUI.L6(walletFaceIdAuthUI.getString(R.string.aiu));
        }
    }
}
