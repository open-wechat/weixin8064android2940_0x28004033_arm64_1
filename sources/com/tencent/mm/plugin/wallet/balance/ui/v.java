package com.tencent.mm.plugin.wallet.balance.ui;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.plugin.wallet_core.ui.b4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class v extends b4 {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Bankcard f168499g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ w f168500h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(w wVar, Context context, Bankcard bankcard) {
        super(context);
        this.f168500h = wVar;
        this.f168499g = bankcard;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.b4, android.text.style.ClickableSpan
    public void onClick(View view) {
        Intent intent = new Intent();
        String str = this.f168499g.field_forbid_url;
        m2.j("MicroMsg.WalletBalanceFetchUI", "go to url %s", str);
        intent.putExtra("rawUrl", str);
        intent.putExtra("geta8key_username", nt0.w1.s());
        intent.putExtra("pay_channel", 1);
        com.tencent.mm.wallet_core.ui.r1.W(this.f168500h.f168505f.getContext(), intent);
    }
}
