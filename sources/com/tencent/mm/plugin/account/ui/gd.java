package com.tencent.mm.plugin.account.ui;

import android.view.MenuItem;

/* loaded from: classes13.dex */
public class gd implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MobileVerifyUI f69561d;

    public gd(MobileVerifyUI mobileVerifyUI) {
        this.f69561d = mobileVerifyUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = MobileVerifyUI.C;
        MobileVerifyUI mobileVerifyUI = this.f69561d;
        l01.a.e(mobileVerifyUI.f69231t);
        if (mobileVerifyUI.f69233v.a(id.GoBack)) {
            return true;
        }
        mobileVerifyUI.finish();
        return true;
    }
}
