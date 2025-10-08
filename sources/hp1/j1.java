package hp1;

import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import com.tencent.mm.plugin.collect.ui.CollectMainUI;
import com.tencent.mm.sdk.platformtools.x8;
import dl.jx;
import wq4.ba4;
import wq4.od4;

/* loaded from: classes10.dex */
public class j1 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ k1 f263972d;

    public j1(k1 k1Var) {
        this.f263972d = k1Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        k1 k1Var = this.f263972d;
        if (itemId == 1) {
            if (bp1.f.ga().sa()) {
                CollectMainUI collectMainUI = k1Var.f263985e;
                collectMainUI.f90972l1 &= -32769;
                rg0.j1.i();
                rg0.j1.u().d().w(147457, Long.valueOf(collectMainUI.f90972l1));
                od4 od4Var = new od4();
                od4Var.f406493d = 2;
                ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(209, od4Var));
                bp1.f.ga().aa();
                co.a.makeText(k1Var.f263985e.getContext(), R.string.b_2, 1).show();
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13944, 8);
                return;
            }
            CollectMainUI collectMainUI2 = k1Var.f263985e;
            collectMainUI2.f90972l1 |= 32768;
            rg0.j1.i();
            rg0.j1.u().d().w(147457, Long.valueOf(collectMainUI2.f90972l1));
            od4 od4Var2 = new od4();
            od4Var2.f406493d = 1;
            ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(209, od4Var2));
            bp1.f.ga().da();
            co.a.makeText(k1Var.f263985e.getContext(), R.string.b_d, 1).show();
            com.tencent.mm.plugin.collect.model.voice.m.d().k(false);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13944, 7);
            return;
        }
        int itemId2 = (menuItem.getItemId() - 1) - 1;
        if (itemId2 < 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CollectMainUI", "illegal pos: %s", Integer.valueOf(itemId2));
            return;
        }
        ba4 ba4Var = (ba4) k1Var.f263984d.get(itemId2);
        int i17 = ba4Var.f395389d;
        if (i17 == 1) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CollectMainUI", "wrong native type: %s", ba4Var.f395391f);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14526, 2, 1, ba4Var.f395390e, "", "", "", 2);
            return;
        }
        if (i17 == 2) {
            if (x8.K0(ba4Var.f395391f)) {
                return;
            }
            com.tencent.mm.wallet_core.ui.r1.Y(k1Var.f263985e.getContext(), ba4Var.f395391f, false);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14526, 2, 2, ba4Var.f395390e, "", "", ba4Var.f395391f, 2);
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
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14526, 2, 3, ba4Var.f395390e, ba4Var.f395392g, ba4Var.f395393h, "", 2);
        }
    }
}
