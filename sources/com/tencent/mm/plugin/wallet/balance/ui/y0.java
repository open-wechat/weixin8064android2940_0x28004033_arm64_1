package com.tencent.mm.plugin.wallet.balance.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.ui.x2;

/* loaded from: classes10.dex */
public class y0 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletBalanceManagerUI f168513d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(WalletBalanceManagerUI walletBalanceManagerUI) {
        super(false);
        this.f168513d = walletBalanceManagerUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        Intent intent = new Intent();
        intent.putExtra("rawUrl", "https://payapp.weixin.qq.com/kfweb/helpcenter/dispatch?scene_code=CommIssueChange");
        intent.putExtra("showShare", false);
        intent.putExtra("geta8key_username", nt0.w1.s());
        intent.putExtra(x2.f199149r, true);
        com.tencent.mm.wallet_core.ui.r1.W(this.f168513d.getContext(), intent);
        com.tencent.mm.wallet_core.ui.r1.s0(17, 1);
    }
}
