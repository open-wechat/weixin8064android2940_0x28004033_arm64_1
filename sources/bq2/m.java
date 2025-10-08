package bq2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.fingerprint.faceid.auth.WalletFaceIdAuthUI;

/* loaded from: classes10.dex */
public class m implements a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f17387a;

    public m(n nVar) {
        this.f17387a = nVar;
    }

    @Override // bq2.a
    public void onAuthCancel() {
        this.f17387a.h();
    }

    @Override // bq2.a
    public void onAuthFail(int i16) {
        WalletFaceIdAuthUI walletFaceIdAuthUI = this.f17387a.f17391d;
        walletFaceIdAuthUI.L6(walletFaceIdAuthUI.getString(R.string.c8v));
    }

    @Override // bq2.a
    public void onAuthSuccess(int i16, int i17) {
        n nVar = this.f17387a;
        WalletFaceIdAuthUI walletFaceIdAuthUI = nVar.f17391d;
        walletFaceIdAuthUI.f128789i = "cgiFail";
        walletFaceIdAuthUI.showProgress();
        nVar.f17389b.c(new l(nVar), String.valueOf(i16), nVar.c() == 1 ? 2 : 1);
    }
}
