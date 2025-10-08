package com.tencent.mm.plugin.wallet_ecard.ui;

import android.view.View;
import com.tencent.mm.plugin.wallet_core.ui.c7;
import com.tencent.mm.wallet_core.ui.r1;
import wq4.ya6;

/* loaded from: classes2.dex */
public class n implements c7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ya6 f171016a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WalletECardLogoutUI f171017b;

    public n(WalletECardLogoutUI walletECardLogoutUI, ya6 ya6Var) {
        this.f171017b = walletECardLogoutUI;
        this.f171016a = ya6Var;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.c7
    public void a(View view) {
        r1.Y(this.f171017b.getContext(), this.f171016a.f415069e, false);
    }
}
