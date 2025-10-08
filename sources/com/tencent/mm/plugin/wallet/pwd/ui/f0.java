package com.tencent.mm.plugin.wallet.pwd.ui;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.w9;

/* loaded from: classes7.dex */
public class f0 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ WalletForgotPwdUI f168981d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(WalletForgotPwdUI walletForgotPwdUI) {
        super(false);
        this.f168981d = walletForgotPwdUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        com.tencent.mm.wallet_core.ui.r1.Y(this.f168981d, "https://" + w9.a(R.string.fy2) + "/touch/scene_product.html?scene_id=kf3258", false);
    }
}
