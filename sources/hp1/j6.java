package hp1;

import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;
import wq4.ca4;

/* loaded from: classes6.dex */
public final class j6 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ca4 f263980d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletCollectQrCodeUI f263981e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f263982f;

    public j6(ca4 ca4Var, WalletCollectQrCodeUI walletCollectQrCodeUI, int i16) {
        this.f263980d = ca4Var;
        this.f263981e = walletCollectQrCodeUI;
        this.f263982f = i16;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        String str;
        String str2;
        kotlin.jvm.internal.o.g(it, "it");
        ca4 ca4Var = this.f263980d;
        String str3 = ca4Var != null ? ca4Var.f396280e : null;
        WalletCollectQrCodeUI walletCollectQrCodeUI = this.f263981e;
        if (kotlin.jvm.internal.o.b(str3, walletCollectQrCodeUI.getString(R.string.n8z))) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(25983, 23, Integer.valueOf(this.f263982f));
        }
        int i16 = ca4Var.f396279d;
        boolean z16 = false;
        if (i16 == 2) {
            com.tencent.mm.wallet_core.ui.r1.a0(walletCollectQrCodeUI, ca4Var.f396281f, false);
            return true;
        }
        if (i16 == 3) {
            if (!((ca4Var == null || (str2 = ca4Var.f396282g) == null || !wk5.n0.K(str2)) ? false : true)) {
                if (ca4Var != null && (str = ca4Var.f396283h) != null && wk5.n0.K(str)) {
                    z16 = true;
                }
                if (!z16) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeUIHelp", "MiniApp info - username: " + ca4Var.f396282g + ", path: " + ca4Var.f396283h, null);
                    j11.w0 w0Var = new j11.w0();
                    w0Var.f275950a = ca4Var != null ? ca4Var.f396282g : null;
                    w0Var.f275960f = ca4Var != null ? ca4Var.f396283h : null;
                    w0Var.f275967k = 1072;
                    com.tencent.mm.plugin.appbrand.service.b5 b5Var = (com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class);
                    if (b5Var != null) {
                        ((oc) b5Var).Ia(walletCollectQrCodeUI, w0Var);
                    }
                    return true;
                }
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletCollectQrCodeUIHelp", "waapp_username or waapp_path is null", null);
        }
        return true;
    }
}
