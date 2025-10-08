package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;

/* loaded from: classes10.dex */
public class q5 extends com.tencent.mm.plugin.wallet_core.ui.b4 {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Bankcard f168321g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ s5 f168322h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q5(s5 s5Var, Context context, Bankcard bankcard) {
        super(context);
        this.f168322h = s5Var;
        this.f168321g = bankcard;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.b4, android.text.style.ClickableSpan
    public void onClick(View view) {
        String str = this.f168321g.field_forbid_url;
        Intent intent = new Intent();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSaveFetchUI", "go to url %s", str);
        intent.putExtra("rawUrl", str);
        intent.putExtra("geta8key_username", nt0.w1.s());
        intent.putExtra("pay_channel", 1);
        com.tencent.mm.wallet_core.ui.r1.W(this.f168322h.f168350e.getContext(), intent);
    }
}
