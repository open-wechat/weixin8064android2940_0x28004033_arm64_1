package com.tencent.mm.plugin.wallet.pwd.ui;

import android.view.View;
import com.tencent.mm.plugin.wallet_core.ui.c7;
import wq4.pe6;

/* loaded from: classes8.dex */
public class e3 implements c7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ pe6 f168978a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WalletUniversalPayOrderUI f168979b;

    public e3(WalletUniversalPayOrderUI walletUniversalPayOrderUI, pe6 pe6Var) {
        this.f168979b = walletUniversalPayOrderUI;
        this.f168978a = pe6Var;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.c7
    public void a(View view) {
        com.tencent.mm.wallet_core.ui.r1.Y(this.f168979b.getContext(), this.f168978a.f407320h.f407719e, true);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16343, 11);
    }
}
