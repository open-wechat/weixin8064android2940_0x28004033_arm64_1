package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class j3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletLqtPlanAddUI f168205d;

    public j3(WalletLqtPlanAddUI walletLqtPlanAddUI) {
        this.f168205d = walletLqtPlanAddUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        WalletLqtPlanAddUI walletLqtPlanAddUI = this.f168205d;
        View view = walletLqtPlanAddUI.A;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtPlanAddUI$23", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtPlanAddUI$23", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        WalletLqtPlanAddUI walletLqtPlanAddUI2 = this.f168205d;
        com.tencent.mm.ui.tools.s6.a(walletLqtPlanAddUI2, walletLqtPlanAddUI2.f167959f, walletLqtPlanAddUI2.findViewById(R.id.f42599kp4), walletLqtPlanAddUI.f167977y, walletLqtPlanAddUI.A, 24);
    }
}
