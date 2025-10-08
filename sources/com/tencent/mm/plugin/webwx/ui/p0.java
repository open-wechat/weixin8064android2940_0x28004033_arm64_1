package com.tencent.mm.plugin.webwx.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public class p0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WebWeiXinIntroductionUI f177865d;

    public p0(WebWeiXinIntroductionUI webWeiXinIntroductionUI) {
        this.f177865d = webWeiXinIntroductionUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f177865d.finish();
        return true;
    }
}
