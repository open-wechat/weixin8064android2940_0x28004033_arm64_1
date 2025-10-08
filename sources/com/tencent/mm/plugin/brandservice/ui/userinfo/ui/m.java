package com.tencent.mm.plugin.brandservice.ui.userinfo.ui;

import android.view.MenuItem;

/* loaded from: classes4.dex */
public final class m implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ BrandServiceUserInfoManageUI f89206d;

    public m(BrandServiceUserInfoManageUI brandServiceUserInfoManageUI) {
        this.f89206d = brandServiceUserInfoManageUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f89206d.finish();
        return true;
    }
}
