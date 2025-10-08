package com.tencent.mm.plugin.finder.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class wf implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSettingInteractiveInfoUI f122221d;

    public wf(FinderSettingInteractiveInfoUI finderSettingInteractiveInfoUI) {
        this.f122221d = finderSettingInteractiveInfoUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f122221d.finish();
        return true;
    }
}
