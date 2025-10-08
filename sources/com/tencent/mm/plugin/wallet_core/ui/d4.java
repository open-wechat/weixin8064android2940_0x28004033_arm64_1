package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class d4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletConfirmCardIDUI f170203d;

    public d4(WalletConfirmCardIDUI walletConfirmCardIDUI) {
        this.f170203d = walletConfirmCardIDUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletConfirmCardIDUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletConfirmCardIDUI walletConfirmCardIDUI = this.f170203d;
        if (!((WalletBaseUI) walletConfirmCardIDUI).mKBLayout.isShown() && !walletConfirmCardIDUI.f169968g) {
            View view2 = ((WalletBaseUI) walletConfirmCardIDUI).mKBLayout;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/wallet_core/ui/WalletConfirmCardIDUI$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/wallet_core/ui/WalletConfirmCardIDUI$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ((WalletBaseUI) walletConfirmCardIDUI).mKeyboard.setVisibility(0);
        }
        walletConfirmCardIDUI.f169968g = false;
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletConfirmCardIDUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
