package bq2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.g6;
import com.tencent.mm.plugin.fingerprint.faceid.auth.WalletFaceIdAuthUI;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import jf4.e0;

/* loaded from: classes10.dex */
public class l implements fq2.b {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f17386d;

    public l(n nVar) {
        this.f17386d = nVar;
    }

    @Override // fq2.b
    public void e(int i16, String str) {
        n nVar = this.f17386d;
        if (i16 != 0) {
            nVar.f17391d.hideProgress();
            m2.e("MicroMsg.WalletFaceIdAuthUI", "open fingerprintpay failed", null);
            WalletFaceIdAuthUI walletFaceIdAuthUI = nVar.f17391d;
            walletFaceIdAuthUI.L6(walletFaceIdAuthUI.getString(R.string.c8v));
            g0.INSTANCE.y(g6.CTRL_INDEX, 2);
            return;
        }
        m2.j("MicroMsg.WalletFaceIdAuthUI", "open fingerprintpay success", null);
        nVar.f17391d.doSceneProgress(new e0(null, 19), false);
        g0 g0Var = g0.INSTANCE;
        Object[] objArr = new Object[1];
        objArr[0] = Integer.valueOf(nVar.c() == 1 ? 1 : 2);
        g0Var.c(15817, objArr);
        g0Var.y(g6.CTRL_INDEX, 1);
    }
}
