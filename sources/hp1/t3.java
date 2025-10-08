package hp1;

import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;
import com.tencent.mm.sdk.platformtools.x8;
import dl.jx;
import wq4.ba4;
import wq4.od4;

/* loaded from: classes10.dex */
public class t3 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ u3 f264089d;

    public t3(u3 u3Var) {
        this.f264089d = u3Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        u3 u3Var = this.f264089d;
        if (itemId != 1) {
            int itemId2 = (menuItem.getItemId() - 1) - 1;
            if (itemId2 < 0) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WalletCollectQrCodeUI", "illegal pos: %s", Integer.valueOf(itemId2));
                return;
            }
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.c(25983, 10, Integer.valueOf(u3Var.f264102a));
            ba4 ba4Var = (ba4) u3Var.f264103b.get(itemId2);
            int i17 = ba4Var.f395389d;
            if (i17 == 1) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WalletCollectQrCodeUI", "wrong native type: %s", ba4Var.f395391f);
                g0Var.c(14526, 2, 1, ba4Var.f395390e, "", "", "", 2);
                return;
            }
            if (i17 == 2) {
                if (x8.K0(ba4Var.f395391f)) {
                    return;
                }
                com.tencent.mm.wallet_core.ui.r1.Y(u3Var.f264104c.getContext(), ba4Var.f395391f, false);
                g0Var.c(14526, 2, 2, ba4Var.f395390e, "", "", ba4Var.f395391f, 2);
                return;
            }
            if (i17 == 3) {
                StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
                String str = ba4Var.f395392g;
                jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
                jxVar.f213336a = str;
                String str2 = ba4Var.f395393h;
                boolean z16 = x8.f182599a;
                if (str2 == null) {
                    str2 = "";
                }
                jxVar.f213337b = str2;
                jxVar.f213339d = 1072;
                jxVar.f213338c = 0;
                startAppBrandUIFromOuterEvent.e();
                g0Var.c(14526, 2, 3, ba4Var.f395390e, ba4Var.f395392g, ba4Var.f395393h, "", 2);
                return;
            }
            return;
        }
        if (WalletCollectQrCodeUI.N6(u3Var.f264104c, u3Var.f264102a)) {
            WalletCollectQrCodeUI walletCollectQrCodeUI = u3Var.f264104c;
            int i18 = u3Var.f264102a;
            if (i18 == 0) {
                i18 = walletCollectQrCodeUI.f91018e;
            }
            if (i18 != 1) {
                walletCollectQrCodeUI.getClass();
                if (i18 != 2) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeUI", "unknown type", null);
                } else {
                    rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_F2F_RING_TONE_MCH_STRING, "in.caf");
                    ep1.a3 a3Var = walletCollectQrCodeUI.f91020g;
                    ma5.g gVarJ = new ep1.q(3, a3Var.S ? a3Var.T : 0L).j();
                    gVarJ.m(walletCollectQrCodeUI);
                    gVarJ.s(new x3(walletCollectQrCodeUI));
                }
            } else {
                walletCollectQrCodeUI.E &= -32769;
                rg0.j1.i();
                rg0.j1.u().d().w(147457, Long.valueOf(walletCollectQrCodeUI.E));
                od4 od4Var = new od4();
                od4Var.f406493d = 2;
                ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(209, od4Var));
                bp1.f.ga().aa();
            }
            co.a.makeText(u3Var.f264104c.getContext(), R.string.b_2, 1).show();
            com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var2.c(13944, 8);
            g0Var2.c(25983, 9, Integer.valueOf(u3Var.f264102a));
            return;
        }
        WalletCollectQrCodeUI walletCollectQrCodeUI2 = u3Var.f264104c;
        int i19 = u3Var.f264102a;
        if (i19 == 0) {
            i19 = walletCollectQrCodeUI2.f91018e;
        }
        if (i19 != 1) {
            walletCollectQrCodeUI2.getClass();
            if (i19 != 2) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeUI", "unknown type", null);
            } else {
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_F2F_RING_TONE_MCH_STRING, "cash.caf");
                ep1.a3 a3Var2 = walletCollectQrCodeUI2.f91020g;
                ma5.g gVarJ2 = new ep1.q(2, a3Var2.S ? a3Var2.T : 0L).j();
                gVarJ2.m(walletCollectQrCodeUI2);
                gVarJ2.s(new w3(walletCollectQrCodeUI2));
            }
        } else {
            walletCollectQrCodeUI2.E |= 32768;
            rg0.j1.i();
            rg0.j1.u().d().w(147457, Long.valueOf(walletCollectQrCodeUI2.E));
            od4 od4Var2 = new od4();
            od4Var2.f406493d = 1;
            ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(209, od4Var2));
            bp1.f.ga().da();
        }
        co.a.makeText(u3Var.f264104c.getContext(), R.string.b_d, 1).show();
        com.tencent.mm.plugin.collect.model.voice.m.d().k(false);
        com.tencent.mm.plugin.report.service.g0 g0Var3 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var3.c(13944, 7);
        g0Var3.c(25983, 8, Integer.valueOf(u3Var.f264102a));
    }
}
