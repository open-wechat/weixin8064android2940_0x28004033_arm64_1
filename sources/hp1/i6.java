package hp1;

import android.view.MenuItem;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;

/* loaded from: classes6.dex */
public final class i6 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletCollectQrCodeUI f263967d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ep1.a3 f263968e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f263969f;

    public i6(WalletCollectQrCodeUI walletCollectQrCodeUI, ep1.a3 a3Var, int i16) {
        this.f263967d = walletCollectQrCodeUI;
        this.f263968e = a3Var;
        this.f263969f = i16;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) throws ClassNotFoundException {
        kotlin.jvm.internal.o.g(it, "it");
        WalletCollectQrCodeUI walletCollectQrCodeUI = this.f263967d;
        ep1.a3 a3Var = this.f263968e;
        int i16 = this.f263969f;
        walletCollectQrCodeUI.E7(a3Var, i16);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(25983, 23, Integer.valueOf(i16));
        return true;
    }
}
