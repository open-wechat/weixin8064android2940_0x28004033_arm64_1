package com.tencent.mm.plugin.aa.ui;

import android.content.Intent;
import android.view.View;

/* loaded from: classes10.dex */
public class v5 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PaylistAAUI f68634d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v5(PaylistAAUI paylistAAUI) {
        super(false);
        this.f68634d = paylistAAUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.PaylistAAUI", "click mInstantPayBtn ForCustomize", null);
        PaylistAAUI paylistAAUI = this.f68634d;
        Intent intent = paylistAAUI.getIntent();
        intent.putExtra("user_name", paylistAAUI.f68353J);
        intent.putExtra("user_real_name", paylistAAUI.K);
        intent.putExtra("user_group_solitatire_content", paylistAAUI.B);
        oq4.l.n(paylistAAUI, "aa", ".ui.AARemittanceUI", intent, 234);
    }
}
