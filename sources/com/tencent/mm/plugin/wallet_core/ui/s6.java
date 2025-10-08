package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import dl.jx;
import java.util.ArrayList;
import java.util.HashSet;

/* loaded from: classes10.dex */
public class s6 implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ v6 f170581d;

    public s6(v6 v6Var) {
        this.f170581d = v6Var;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletOrderInfoOldUI$OrderInfoAdapter$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        v6 v6Var = this.f170581d;
        Orders.Promotions promotions = (Orders.Promotions) ((ArrayList) v6Var.f170637d.f170035x.f170778d).get(i16);
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(promotions.f169746i);
        WalletOrderInfoOldUI walletOrderInfoOldUI = v6Var.f170637d;
        if (zK0) {
            String strU6 = walletOrderInfoOldUI.U6(promotions.f169749o);
            if ("-1".equals(strU6) || "3".equals(strU6)) {
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var.c(13472, walletOrderInfoOldUI.A, Integer.valueOf(promotions.f169750p), 1, Long.valueOf(promotions.f169749o), Long.valueOf(promotions.f169757w));
                g0Var.c(13033, 2, "", promotions.f169745h, promotions.f169743f, "");
                if (com.tencent.mm.sdk.platformtools.x8.K0(promotions.f169755u) || com.tencent.mm.sdk.platformtools.x8.K0(promotions.f169756v)) {
                    int i17 = promotions.f169750p;
                    if (i17 == 1) {
                        walletOrderInfoOldUI.getClass();
                        walletOrderInfoOldUI.doSceneForceProgress(new jf4.t(promotions, walletOrderInfoOldUI.getPayReqKey(), walletOrderInfoOldUI.f170034w, promotions.f169757w));
                    } else if (i17 != 2 || com.tencent.mm.sdk.platformtools.x8.K0(promotions.f169745h)) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletOrderInfoOldUI", "promotion's activityActionType != ACTION_TYPE_NORMAL and url is null,unknow option", null);
                    } else {
                        if (walletOrderInfoOldUI.C.containsKey(promotions.f169749o + "")) {
                            w6 w6Var = (w6) walletOrderInfoOldUI.C.get(promotions.f169749o + "");
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoOldUI", "go to new url %s", w6Var.f170730a);
                            walletOrderInfoOldUI.X6();
                            com.tencent.mm.wallet_core.ui.r1.Y(walletOrderInfoOldUI, w6Var.f170730a, false);
                            walletOrderInfoOldUI.D = false;
                        } else {
                            String str = promotions.f169745h;
                            walletOrderInfoOldUI.f170033v = str;
                            z6 z6Var = new z6(walletOrderInfoOldUI, promotions.f169749o + "", promotions.f169751q + "", promotions.f169752r + "", promotions.f169753s + "", walletOrderInfoOldUI.getPayReqKey(), walletOrderInfoOldUI.A, promotions.f169757w);
                            walletOrderInfoOldUI.X6();
                            walletOrderInfoOldUI.B = z6Var;
                            com.tencent.mm.wallet_core.ui.r1.Z(walletOrderInfoOldUI, str, false, 1);
                            walletOrderInfoOldUI.D = false;
                        }
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoOldUI", "promotion jump tiny app, username: %s, path: %s", promotions.f169755u, promotions.f169756v);
                    StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
                    String str2 = promotions.f169755u;
                    jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
                    jxVar.f213336a = str2;
                    String str3 = promotions.f169756v;
                    if (str3 == null) {
                        str3 = "";
                    }
                    jxVar.f213337b = str3;
                    jxVar.f213339d = w51.d.CTRL_INDEX;
                    jxVar.f213340e = walletOrderInfoOldUI.f170034w;
                    jxVar.f213338c = 0;
                    startAppBrandUIFromOuterEvent.e();
                    g0Var.c(14118, walletOrderInfoOldUI.f170034w, walletOrderInfoOldUI.getPayReqKey(), 2);
                    WalletOrderInfoOldUI walletOrderInfoOldUI2 = v6Var.f170637d;
                    walletOrderInfoOldUI2.B = new z6(walletOrderInfoOldUI2, promotions.f169749o + "", promotions.f169751q + "", promotions.f169752r + "", promotions.f169753s + "", walletOrderInfoOldUI.getPayReqKey(), walletOrderInfoOldUI.A, promotions.f169757w);
                    walletOrderInfoOldUI.D = true;
                }
            }
        } else {
            if (((HashSet) walletOrderInfoOldUI.f170029r).contains(promotions.f169746i)) {
                ((HashSet) walletOrderInfoOldUI.f170029r).remove(promotions.f169746i);
            } else {
                ((HashSet) walletOrderInfoOldUI.f170029r).add(promotions.f169746i);
            }
            walletOrderInfoOldUI.f170027p.notifyDataSetChanged();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletOrderInfoOldUI$OrderInfoAdapter$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
