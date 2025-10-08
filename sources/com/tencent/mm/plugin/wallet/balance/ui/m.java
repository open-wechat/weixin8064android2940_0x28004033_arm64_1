package com.tencent.mm.plugin.wallet.balance.ui;

import android.view.View;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.plugin.wallet_core.ui.c7;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class m implements c7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bankcard f168458a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WalletBalanceFetchUI f168459b;

    public m(WalletBalanceFetchUI walletBalanceFetchUI, Bankcard bankcard) {
        this.f168459b = walletBalanceFetchUI;
        this.f168458a = bankcard;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.c7
    public void a(View view) {
        Bankcard bankcard = this.f168458a;
        if (x8.K0(bankcard.field_prompt_info_jump_url)) {
            return;
        }
        com.tencent.mm.wallet_core.ui.r1.Y(this.f168459b.getContext(), bankcard.field_prompt_info_jump_url, true);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(20216, 4, bankcard.field_prompt_info_jump_url);
    }
}
