package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class g6 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletLqtSaveFetchUI f168168d;

    public g6(WalletLqtSaveFetchUI walletLqtSaveFetchUI) {
        this.f168168d = walletLqtSaveFetchUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtSaveFetchUI$25", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        WalletLqtSaveFetchUI walletLqtSaveFetchUI = this.f168168d;
        if (walletLqtSaveFetchUI.B1) {
            walletLqtSaveFetchUI.B1 = false;
            walletLqtSaveFetchUI.showNormalStWcKb();
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtSaveFetchUI$25", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
