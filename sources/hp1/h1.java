package hp1;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import com.tencent.mm.plugin.collect.ui.CollectBillUI;
import com.tencent.mm.plugin.collect.ui.CollectMainUI;
import com.tencent.mm.sdk.platformtools.x8;
import dl.jx;
import wq4.ba4;

/* loaded from: classes10.dex */
public class h1 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ba4 f263940d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CollectMainUI f263941e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(CollectMainUI collectMainUI, ba4 ba4Var) {
        super(false);
        this.f263941e = collectMainUI;
        this.f263940d = ba4Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) throws ClassNotFoundException {
        CollectMainUI collectMainUI;
        CollectMainUI collectMainUI2;
        ba4 ba4Var = this.f263940d;
        int i16 = ba4Var.f395389d;
        CollectMainUI collectMainUI3 = this.f263941e;
        if (i16 == 1) {
            if (ba4Var.f395391f.equals("wxpay://f2f/f2fdetail")) {
                Intent intent = new Intent(collectMainUI3.getContext(), (Class<?>) CollectBillUI.class);
                intent.putExtra("key_from_scene", 0);
                collectMainUI3.startActivityForResult(intent, 4097);
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var.c(13944, 1);
                g0Var.c(14526, 1, 1, ba4Var.f395390e, "", "", "", 2);
                if (ba4Var.f395395m == 1) {
                    collectMainUI2 = collectMainUI3;
                    g0Var.c(14526, 3, 1, ba4Var.f395390e, "", "", "", 2);
                } else {
                    collectMainUI2 = collectMainUI3;
                }
                collectMainUI = collectMainUI2;
            }
            collectMainUI = collectMainUI3;
        } else if (i16 == 2) {
            if (x8.K0(ba4Var.f395391f)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CollectMainUI", "empty bottom h5 url", null);
                return;
            }
            com.tencent.mm.wallet_core.ui.r1.Y(collectMainUI3.getContext(), ba4Var.f395391f, false);
            com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var2.c(14526, 1, 2, ba4Var.f395390e, "", "", ba4Var.f395391f, 2);
            if (ba4Var.f395395m == 1) {
                collectMainUI2 = collectMainUI3;
                g0Var2.c(14526, 3, 2, ba4Var.f395390e, "", "", ba4Var.f395391f, 2);
                collectMainUI = collectMainUI2;
            }
            collectMainUI = collectMainUI3;
        } else if (i16 == 3) {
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
            com.tencent.mm.plugin.report.service.g0 g0Var3 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            collectMainUI = collectMainUI3;
            g0Var3.c(14526, 1, 3, ba4Var.f395390e, ba4Var.f395392g, ba4Var.f395393h, "", 2);
            if (ba4Var.f395395m == 1) {
                g0Var3.c(14526, 3, 3, ba4Var.f395390e, ba4Var.f395392g, ba4Var.f395393h, "", 2);
            }
        } else {
            collectMainUI = collectMainUI3;
            Intent intent2 = new Intent(collectMainUI.getContext(), (Class<?>) CollectBillUI.class);
            intent2.putExtra("key_from_scene", 0);
            collectMainUI.startActivityForResult(intent2, 4097);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13944, 1);
        }
        collectMainUI.f90992w1.setVisibility(4);
        collectMainUI.f90995x1.setVisibility(8);
    }
}
