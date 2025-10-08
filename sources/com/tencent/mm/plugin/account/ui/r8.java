package com.tencent.mm.plugin.account.ui;

import android.view.MenuItem;

/* loaded from: classes13.dex */
public class r8 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ MMFBLoginUI f69796d;

    public r8(MMFBLoginUI mMFBLoginUI) {
        this.f69796d = mMFBLoginUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        String[] strArr = MMFBLoginUI.f69159q;
        MMFBLoginUI mMFBLoginUI = this.f69796d;
        l01.a.e(mMFBLoginUI.f69165m);
        mMFBLoginUI.finish();
        return true;
    }
}
