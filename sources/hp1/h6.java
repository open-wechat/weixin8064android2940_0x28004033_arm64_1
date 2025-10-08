package hp1;

import android.view.MenuItem;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;
import dl.jx;
import wq4.ba4;
import wq4.ft3;

/* loaded from: classes6.dex */
public final class h6 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletCollectQrCodeUI f263950d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ep1.a3 f263951e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f263952f;

    public h6(WalletCollectQrCodeUI walletCollectQrCodeUI, ep1.a3 a3Var, int i16) {
        this.f263950d = walletCollectQrCodeUI;
        this.f263951e = a3Var;
        this.f263952f = i16;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws ClassNotFoundException {
        ep1.a3 a3Var = this.f263951e;
        int i17 = this.f263952f;
        if (i16 == 0) {
            this.f263950d.E7(a3Var, i17);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(25983, 23, Integer.valueOf(i17));
            return;
        }
        if (i16 != 1) {
            return;
        }
        ft3 ft3VarA = l6.f264005a.a(a3Var);
        if (ft3VarA == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletCollectQrCodeUIHelp", "getCurrentJumpInfo returned null", null);
            return;
        }
        ba4 ba4Var = ft3VarA.f399363e;
        StringBuilder sb6 = new StringBuilder("navigateToAddReceiveOptionsPage - username: ");
        sb6.append(ba4Var != null ? ba4Var.f395392g : null);
        sb6.append(", path: ");
        sb6.append(ba4Var != null ? ba4Var.f395393h : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeUIHelp", sb6.toString(), null);
        if ((ba4Var != null ? ba4Var.f395393h : null) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletCollectQrCodeUIHelp", "navigateToAddReceiveOptionsPage: waapp_path is null", null);
        } else {
            StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
            String str = ba4Var.f395392g;
            jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
            jxVar.f213336a = str;
            jxVar.f213337b = ba4Var.f395393h;
            startAppBrandUIFromOuterEvent.e();
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(25983, 24, Integer.valueOf(i17));
    }
}
