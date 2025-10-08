package com.tencent.mm.plugin.account.ui;

import android.view.MenuItem;

/* loaded from: classes6.dex */
public final class y8 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ MMLoginVerifyPwdUI f69973d;

    public y8(MMLoginVerifyPwdUI mMLoginVerifyPwdUI) {
        this.f69973d = mMLoginVerifyPwdUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        MMLoginVerifyPwdUI mMLoginVerifyPwdUI = this.f69973d;
        mMLoginVerifyPwdUI.hideVKB();
        mMLoginVerifyPwdUI.finish();
        return true;
    }
}
