package com.tencent.mm.plugin.account.ui;

import android.content.Intent;
import android.view.MenuItem;

/* loaded from: classes11.dex */
public class n7 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ MMFBAuthUI f69715d;

    public n7(MMFBAuthUI mMFBAuthUI) {
        this.f69715d = mMFBAuthUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        MMFBAuthUI mMFBAuthUI = this.f69715d;
        Intent intent = mMFBAuthUI.getIntent();
        intent.putExtra("bind_facebook_succ", mMFBAuthUI.f69145m);
        mMFBAuthUI.setResult(-1, intent);
        mMFBAuthUI.finish();
        return true;
    }
}
