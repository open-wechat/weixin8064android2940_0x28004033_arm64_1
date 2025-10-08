package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.app.Dialog;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import wq4.i45;

/* loaded from: classes8.dex */
public class j4 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Dialog f168206a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WalletLqtPlanDetailUI f168207b;

    public j4(WalletLqtPlanDetailUI walletLqtPlanDetailUI, Dialog dialog) {
        this.f168207b = walletLqtPlanDetailUI;
        this.f168206a = dialog;
    }

    @Override // a65.a
    public Object call(Object obj) {
        i45 i45Var = (i45) obj;
        String str = i45Var.f401327f;
        WalletLqtPlanDetailUI walletLqtPlanDetailUI = this.f168207b;
        walletLqtPlanDetailUI.f167982g = str;
        LinkedList linkedList = i45Var.f401328g;
        if (linkedList.size() != 0) {
            List list = walletLqtPlanDetailUI.f167983h;
            ((ArrayList) list).addAll(linkedList);
            walletLqtPlanDetailUI.C = false;
            String str2 = walletLqtPlanDetailUI.f167982g;
            if (str2 != null) {
                walletLqtPlanDetailUI.f167990r.setText(str2);
            }
            if (list != null) {
                ArrayList arrayList = (ArrayList) list;
                if (!arrayList.isEmpty()) {
                    walletLqtPlanDetailUI.B += arrayList.size();
                    walletLqtPlanDetailUI.f167985m.notifyDataSetChanged();
                }
            }
        } else {
            walletLqtPlanDetailUI.C = true;
        }
        if (walletLqtPlanDetailUI.D && linkedList.size() == 0) {
            walletLqtPlanDetailUI.f167991s.setText(walletLqtPlanDetailUI.getString(R.string.kq8));
            walletLqtPlanDetailUI.f167991s.setVisibility(0);
            walletLqtPlanDetailUI.f167993u.setVisibility(8);
            View view = walletLqtPlanDetailUI.f167997y;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtPlanDetailUI$3", "call", "(Lcom/tencent/mm/protocal/protobuf/QryAutoPlanOrderListResp;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtPlanDetailUI$3", "call", "(Lcom/tencent/mm/protocal/protobuf/QryAutoPlanOrderListResp;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            walletLqtPlanDetailUI.D = false;
        } else {
            walletLqtPlanDetailUI.f167992t.setVisibility(0);
            walletLqtPlanDetailUI.f167993u.setVisibility(0);
            View view2 = walletLqtPlanDetailUI.f167997y;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtPlanDetailUI$3", "call", "(Lcom/tencent/mm/protocal/protobuf/QryAutoPlanOrderListResp;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtPlanDetailUI$3", "call", "(Lcom/tencent/mm/protocal/protobuf/QryAutoPlanOrderListResp;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            walletLqtPlanDetailUI.f167991s.setVisibility(8);
            walletLqtPlanDetailUI.D = false;
        }
        this.f168206a.dismiss();
        return null;
    }
}
