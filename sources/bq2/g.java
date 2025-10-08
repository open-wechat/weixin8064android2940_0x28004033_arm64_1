package bq2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.fingerprint.faceid.auth.WalletFaceIdAuthUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class g implements fq2.b {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f17381d;

    public g(i iVar) {
        this.f17381d = iVar;
    }

    @Override // fq2.b
    public void e(int i16, String str) {
        m2.j("MicroMsg.WalletFaceIdAuthUI", "prepared finish: %s, %s", Integer.valueOf(i16), str);
        i iVar = this.f17381d;
        iVar.f17391d.hideProgress();
        if (i16 == 0) {
            iVar.a();
        } else {
            WalletFaceIdAuthUI walletFaceIdAuthUI = iVar.f17391d;
            walletFaceIdAuthUI.L6(walletFaceIdAuthUI.getString(R.string.aiu));
        }
    }
}
