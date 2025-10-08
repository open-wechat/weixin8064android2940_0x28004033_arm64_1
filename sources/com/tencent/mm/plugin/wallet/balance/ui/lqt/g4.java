package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import wq4.jw4;

/* loaded from: classes10.dex */
public class g4 implements com.tencent.mm.wallet_core.model.d {

    /* renamed from: a */
    public final /* synthetic */ WalletLqtPlanBeforeHomeUI f168166a;

    public g4(WalletLqtPlanBeforeHomeUI walletLqtPlanBeforeHomeUI) {
        this.f168166a = walletLqtPlanBeforeHomeUI;
    }

    @Override // com.tencent.mm.wallet_core.model.d
    public void a(Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanBeforeHomeUI", "on index cache callback", null);
    }

    @Override // com.tencent.mm.wallet_core.model.d
    public void b(Object obj, int i16, int i17) {
        jw4 jw4Var = (jw4) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanBeforeHomeUI", "on index response callback", null);
        WalletLqtPlanBeforeHomeUI walletLqtPlanBeforeHomeUI = this.f168166a;
        if (jw4Var != null) {
            int i18 = jw4Var.f402722d;
            if (i18 == 0) {
                LinkedList linkedList = jw4Var.f402724f;
                if (linkedList == null || linkedList.isEmpty()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanBeforeHomeUI", "go to WalletLqtPlanAddUI", null);
                    Intent intent = new Intent(walletLqtPlanBeforeHomeUI, (Class<?>) WalletLqtPlanHomeUI.class);
                    if (jw4Var.f402730o == 1) {
                        intent.putExtra("key_plan_go_scene_ui", 1);
                    } else {
                        intent.putExtra("key_plan_go_scene_ui", 2);
                    }
                    WalletLqtPlanBeforeHomeUI walletLqtPlanBeforeHomeUI2 = this.f168166a;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intent);
                    Collections.reverse(arrayList);
                    ie0.a.d(walletLqtPlanBeforeHomeUI2, arrayList.toArray(), "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtPlanBeforeHomeUI$1", "netCallback", "(Lcom/tencent/mm/protocal/protobuf/PlanIndexResp;II)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    walletLqtPlanBeforeHomeUI2.startActivity((Intent) arrayList.get(0));
                    ie0.a.f(walletLqtPlanBeforeHomeUI2, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtPlanBeforeHomeUI$1", "netCallback", "(Lcom/tencent/mm/protocal/protobuf/PlanIndexResp;II)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanBeforeHomeUI", "go to WalletLqtPlanHomeUI", null);
                    Intent intent2 = new Intent(walletLqtPlanBeforeHomeUI, (Class<?>) WalletLqtPlanHomeUI.class);
                    intent2.putExtra("key_plan_go_scene_ui", 3);
                    intent2.putExtra("key_plan_index_resp", com.tencent.mm.plugin.wallet.balance.model.lqt.r.p(jw4Var));
                    WalletLqtPlanBeforeHomeUI walletLqtPlanBeforeHomeUI3 = this.f168166a;
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(intent2);
                    Collections.reverse(arrayList2);
                    ie0.a.d(walletLqtPlanBeforeHomeUI3, arrayList2.toArray(), "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtPlanBeforeHomeUI$1", "netCallback", "(Lcom/tencent/mm/protocal/protobuf/PlanIndexResp;II)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    walletLqtPlanBeforeHomeUI3.startActivity((Intent) arrayList2.get(0));
                    ie0.a.f(walletLqtPlanBeforeHomeUI3, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtPlanBeforeHomeUI$1", "netCallback", "(Lcom/tencent/mm/protocal/protobuf/PlanIndexResp;II)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                }
            } else {
                rf4.j0.c(i18, jw4Var.f402723e).a(walletLqtPlanBeforeHomeUI, true);
            }
        } else {
            rf4.j0.b(-1, -1).a(walletLqtPlanBeforeHomeUI, true);
        }
        walletLqtPlanBeforeHomeUI.finish();
    }
}
