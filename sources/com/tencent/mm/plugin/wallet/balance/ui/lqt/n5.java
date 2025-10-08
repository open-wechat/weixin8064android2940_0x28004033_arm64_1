package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import wq4.d34;

/* loaded from: classes10.dex */
public class n5 implements com.tencent.mm.plugin.wallet_core.ui.c7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d34 f168269a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WalletLqtSaveFetchUI f168270b;

    public n5(WalletLqtSaveFetchUI walletLqtSaveFetchUI, d34 d34Var) {
        this.f168270b = walletLqtSaveFetchUI;
        this.f168269a = d34Var;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.c7
    public void a(View view) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSaveFetchUI", "click balance limit wording", null);
        AppCompatActivity context = this.f168270b.getContext();
        d34 d34Var = this.f168269a;
        com.tencent.mm.wallet_core.ui.r1.Z(context, d34Var.f397043p.f399736f, true, 1);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(20216, 1, d34Var.f397043p.f399736f);
    }
}
