package com.tencent.mm.plugin.wallet_core.id_verify;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class n1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WcPayRealnameVerifyBindcardEntranceUI f169426d;

    public n1(WcPayRealnameVerifyBindcardEntranceUI wcPayRealnameVerifyBindcardEntranceUI) {
        this.f169426d = wcPayRealnameVerifyBindcardEntranceUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        WcPayRealnameVerifyBindcardEntranceUI wcPayRealnameVerifyBindcardEntranceUI = this.f169426d;
        com.tencent.mm.wallet_core.h process = wcPayRealnameVerifyBindcardEntranceUI.getProcess();
        if (process != null) {
            process.c(wcPayRealnameVerifyBindcardEntranceUI.getContext(), 0);
        } else {
            wcPayRealnameVerifyBindcardEntranceUI.finish();
        }
        return false;
    }
}
