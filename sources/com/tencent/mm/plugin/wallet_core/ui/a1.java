package com.tencent.mm.plugin.wallet_core.ui;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;

/* loaded from: classes10.dex */
public class a1 extends b4 {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Bankcard f170100g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c1 f170101h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(c1 c1Var, Context context, Bankcard bankcard) {
        super(context);
        this.f170101h = c1Var;
        this.f170100g = bankcard;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.b4, android.text.style.ClickableSpan
    public void onClick(View view) {
        Intent intent = new Intent();
        String str = this.f170100g.field_forbid_url;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletBankcardBottomSheetHelper", "go to url %s", str);
        intent.putExtra("rawUrl", str);
        intent.putExtra("geta8key_username", nt0.w1.s());
        intent.putExtra("pay_channel", 1);
        com.tencent.mm.wallet_core.ui.r1.W(this.f170101h.f170132e, intent);
    }
}
