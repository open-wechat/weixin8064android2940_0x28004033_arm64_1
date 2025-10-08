package com.tencent.mm.plugin.finder.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class jg implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderSettingPersonalizedUI f121728d;

    public jg(FinderSettingPersonalizedUI finderSettingPersonalizedUI) {
        this.f121728d = finderSettingPersonalizedUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f121728d.finish();
        return true;
    }
}
