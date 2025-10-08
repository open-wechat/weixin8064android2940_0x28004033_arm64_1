package xf4;

import android.view.View;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import com.tencent.mm.plugin.wallet_core.ui.view.WalletSuccPageAwardWidget;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.jx;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class h2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletSuccPageAwardWidget f423067d;

    public h2(WalletSuccPageAwardWidget walletSuccPageAwardWidget) {
        this.f423067d = walletSuccPageAwardWidget;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        fl5.a aVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/view/WalletSuccPageAwardWidget$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletSuccPageAwardWidget walletSuccPageAwardWidget = this.f423067d;
        fl5.c cVar = walletSuccPageAwardWidget.f170707p;
        if (cVar != null && (aVar = cVar.f231573h) != null) {
            walletSuccPageAwardWidget.f170716y = aVar;
            m2.j("MicroMsg.WalletSuccPageAwardWidget", "click btn, type: %s", Integer.valueOf(aVar.f231558f));
            fl5.a aVar2 = walletSuccPageAwardWidget.f170716y;
            int i16 = aVar2.f231558f;
            if (i16 == 1) {
                m2.j("MicroMsg.WalletSuccPageAwardWidget", "click btn_info, type: %s, url: %s", Integer.valueOf(i16), walletSuccPageAwardWidget.f170716y.f231559g);
                com.tencent.mm.wallet_core.ui.r1.Y(walletSuccPageAwardWidget.f170710s, walletSuccPageAwardWidget.f170716y.f231559g, false);
                walletSuccPageAwardWidget.f170712u = true;
                walletSuccPageAwardWidget.f170715x = true;
                walletSuccPageAwardWidget.A = false;
                walletSuccPageAwardWidget.f170717z.postDelayed(new f2(this), 3000L);
            } else if (i16 == 2) {
                fl5.g gVar = aVar2.f231560h;
                if (gVar != null) {
                    m2.j("MicroMsg.WalletSuccPageAwardWidget", "click btn, jump tiny app, userName: %s, path: %s, version: %s", gVar.f231607d, gVar.f231608e, Integer.valueOf(gVar.f231609f));
                    StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
                    String str = gVar.f231607d;
                    jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
                    jxVar.f213336a = str;
                    String str2 = gVar.f231608e;
                    boolean z16 = x8.f182599a;
                    if (str2 == null) {
                        str2 = "";
                    }
                    jxVar.f213337b = str2;
                    jxVar.f213339d = w51.d.CTRL_INDEX;
                    jxVar.f213340e = walletSuccPageAwardWidget.f170709r;
                    jxVar.f213338c = 0;
                    int i17 = gVar.f231609f;
                    if (i17 > 0) {
                        jxVar.f213344i = i17;
                    }
                    jxVar.f213341f = walletSuccPageAwardWidget.f170710s;
                    startAppBrandUIFromOuterEvent.e();
                    walletSuccPageAwardWidget.f170712u = true;
                    walletSuccPageAwardWidget.A = false;
                    walletSuccPageAwardWidget.f170717z.postDelayed(new g2(this), 3000L);
                }
                walletSuccPageAwardWidget.f170715x = true;
            } else if (i16 == 3) {
                m2.j("MicroMsg.WalletSuccPageAwardWidget", "click btn, do get lottery", null);
                WalletSuccPageAwardWidget.a(walletSuccPageAwardWidget);
                walletSuccPageAwardWidget.f170715x = true;
            } else if (i16 == 5) {
                m2.j("MicroMsg.WalletSuccPageAwardWidget", "click btn, do nothing", null);
            } else if (i16 == 6) {
                m2.j("MicroMsg.WalletSuccPageAwardWidget", "click btn, show layer", null);
                walletSuccPageAwardWidget.f170715x = true;
            } else if (i16 == 7) {
                m2.j("MicroMsg.WalletSuccPageAwardWidget", "click btn, draw lottery", null);
                WalletSuccPageAwardWidget.b(walletSuccPageAwardWidget, 3, true);
                walletSuccPageAwardWidget.f170715x = true;
            } else if (i16 == 8) {
                WalletSuccPageAwardWidget.a(walletSuccPageAwardWidget);
                m2.j("MicroMsg.WalletSuccPageAwardWidget", "click btn_info, type: %s, url: %s", Integer.valueOf(walletSuccPageAwardWidget.f170716y.f231558f), walletSuccPageAwardWidget.f170716y.f231559g);
                walletSuccPageAwardWidget.f170715x = true;
            } else if (i16 == 9) {
                WalletSuccPageAwardWidget.a(walletSuccPageAwardWidget);
                walletSuccPageAwardWidget.f170715x = true;
            }
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr = new Object[2];
            objArr[0] = 2;
            objArr[1] = Integer.valueOf(walletSuccPageAwardWidget.f170712u ? 2 : 1);
            g0Var.c(15225, objArr);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/view/WalletSuccPageAwardWidget$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
