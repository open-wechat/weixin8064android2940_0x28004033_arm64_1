package com.tencent.mm.plugin.wallet.bind.ui;

import android.view.View;
import com.tencent.mm.wallet_core.ui.r1;
import com.tencent.mm.wallet_core.ui.z1;

/* loaded from: classes10.dex */
public class s extends z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletBankcardManageUI f168624d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(WalletBankcardManageUI walletBankcardManageUI) {
        super(false);
        this.f168624d = walletBankcardManageUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        this.f168624d.L6(null);
        r1.s0(19, 1);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14422, 2);
    }
}
