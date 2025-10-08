package com.tencent.mm.plugin.wallet.pwd.ui;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.w9;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class o0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletForgotPwdVerifyIdUI f169026d;

    public o0(WalletForgotPwdVerifyIdUI walletForgotPwdVerifyIdUI) {
        this.f169026d = walletForgotPwdVerifyIdUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/pwd/ui/WalletForgotPwdVerifyIdUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.wallet_core.ui.r1.Y(this.f169026d, "https://" + w9.a(R.string.fy2) + "/touch/scene_product.html?scene_id=kf3258", false);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/pwd/ui/WalletForgotPwdVerifyIdUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
