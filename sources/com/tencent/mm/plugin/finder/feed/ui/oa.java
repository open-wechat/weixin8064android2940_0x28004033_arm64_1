package com.tencent.mm.plugin.finder.feed.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class oa implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveMentionSettingUI f104588d;

    public oa(FinderLiveMentionSettingUI finderLiveMentionSettingUI) {
        this.f104588d = finderLiveMentionSettingUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        int i16 = FinderLiveMentionSettingUI.f103590e;
        FinderLiveMentionSettingUI finderLiveMentionSettingUI = this.f104588d;
        if (finderLiveMentionSettingUI.isFinishing()) {
            return true;
        }
        finderLiveMentionSettingUI.finish();
        return true;
    }
}
