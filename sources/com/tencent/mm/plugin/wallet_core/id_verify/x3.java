package com.tencent.mm.plugin.wallet_core.id_verify;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class x3 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WcPayRealnameVerifySuccessUI f169508d;

    public x3(WcPayRealnameVerifySuccessUI wcPayRealnameVerifySuccessUI) {
        this.f169508d = wcPayRealnameVerifySuccessUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        WcPayRealnameVerifySuccessUI wcPayRealnameVerifySuccessUI = this.f169508d;
        com.tencent.mm.wallet_core.a.c(wcPayRealnameVerifySuccessUI.getContext(), wcPayRealnameVerifySuccessUI.getInput(), 0);
        return false;
    }
}
