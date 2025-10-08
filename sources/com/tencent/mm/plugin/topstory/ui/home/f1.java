package com.tencent.mm.plugin.topstory.ui.home;

import android.view.MenuItem;

/* loaded from: classes9.dex */
public class f1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ TopStorySettingUI f164987d;

    public f1(TopStorySettingUI topStorySettingUI) {
        this.f164987d = topStorySettingUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f164987d.finish();
        return true;
    }
}
