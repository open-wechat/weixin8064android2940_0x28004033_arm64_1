package com.tencent.mm.plugin.remittance.ui;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class g9 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f148424d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletMerchantPayUI f148425e;

    public g9(WalletMerchantPayUI walletMerchantPayUI, boolean z16) {
        this.f148425e = walletMerchantPayUI;
        this.f148424d = z16;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/remittance/ui/WalletMerchantPayUI$20", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        boolean z16 = this.f148424d;
        WalletMerchantPayUI walletMerchantPayUI = this.f148425e;
        if (z16) {
            walletMerchantPayUI.handleKeyboardTouchEvent(motionEvent);
        } else if (((WalletBaseUI) walletMerchantPayUI).mWcKeyboard != null && ((WalletBaseUI) walletMerchantPayUI).mWcKeyboard.isShown() && ((WalletBaseUI) walletMerchantPayUI).mWcKeyboard.q()) {
            ((WalletBaseUI) walletMerchantPayUI).mWcKeyboard.i();
        }
        walletMerchantPayUI.hideTenpayKB();
        walletMerchantPayUI.hideVKB();
        walletMerchantPayUI.f148288i.getContentEt().clearFocus();
        if (walletMerchantPayUI.f148295s) {
            walletMerchantPayUI.f148294r.clearFocus();
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/remittance/ui/WalletMerchantPayUI$20", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
