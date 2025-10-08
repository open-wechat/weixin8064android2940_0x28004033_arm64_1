package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes9.dex */
public final class u4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingManageFindMoreDetailUI f152057d;

    public u4(SettingManageFindMoreDetailUI settingManageFindMoreDetailUI) {
        this.f152057d = settingManageFindMoreDetailUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f152057d.finish();
        return true;
    }
}
