package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class f4 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletLqtPlanAddUI f168154d;

    public f4(WalletLqtPlanAddUI walletLqtPlanAddUI) {
        this.f168154d = walletLqtPlanAddUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtPlanAddUI$9", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        WalletLqtPlanAddUI walletLqtPlanAddUI = this.f168154d;
        if (!((WalletBaseUI) walletLqtPlanAddUI).mWcKeyboard.isShown() || !((WalletBaseUI) walletLqtPlanAddUI).mWcKeyboard.q()) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtPlanAddUI$9", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
        walletLqtPlanAddUI.hideWcKb();
        ie0.a.i(true, this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtPlanAddUI$9", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return true;
    }
}
